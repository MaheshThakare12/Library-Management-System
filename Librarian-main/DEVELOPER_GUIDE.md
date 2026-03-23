# Library Management System - Developer Guide

## Overview

This document provides detailed technical information about the Library Management System codebase, including architecture, design patterns, and implementation details.

## Table of Contents

1. [Project Architecture](#architecture)
2. [Class Structure](#class-structure)
3. [Method Documentation](#method-documentation)
4. [Data Structures](#data-structures)
5. [File Format](#file-format)
6. [Design Decisions](#design-decisions)
7. [Code Quality](#code-quality)
8. [Future Improvements](#future-improvements)

---

## Architecture

### High-Level Architecture

```
┌─────────────────────────────────────┐
│    User Interface (CLI)  │
│    (Scanner-based Menu)  │
├─────────────────────────────────────┤
│    Business Logic Layer             │
│  - Add Books                         │
│  - Remove Books                      │
│  - Issue/Return Books               │
│  - Search Operations                │
└─────────────────────────────────────┘
          │
          ▼
┌─────────────────────────────────────┐
│    Data Persistence Layer           │
│    - CSV File I/O                   │
│    - Array-based Storage            │
└─────────────────────────────────────┘
          │
          ▼
┌─────────────────────────────────────┐
│    Storage                          │
│    (LibraryStore.txt)               │
└─────────────────────────────────────┘
```

### Design Pattern: Model-View-Controller (MVC)

- **Model**: 2D String array (`arr[][]`) representing books
- **View**: Console output via System.out.println()
- **Controller**: Library class methods managing flow

---

## Class Structure

### Class: Library

**Scope**: Public singleton class  
**Attributes**:

```java
String arr[][];           // 2D array to store book records
int cols = 7;            // Number of columns per book
int found = 0;           // Flag for search status
Scanner sc = new Scanner(System.in);  // Input scanner
String file = "LibraryStore.txt";     // Database filename
```

**Relationships**:
- Direct file I/O with file system
- Direct console I/O with user
- No external dependencies

---

## Method Documentation

### Validation Methods

#### `String getValidInput(String prompt, String type)`

**Purpose**: Validates and retrieves user input based on type

**Parameters**:
- `prompt` (String): Display message for user
- `type` (String): Type of input - "title", "isbn", "author", "genre"

**Returns**: String - Valid user input

**Logic**:
```
WHILE true:
    Display prompt
    Get input from user
    Trim whitespace
    
    IF input is empty:
        Show error, continue
    ELSE IF type is "isbn":
        Validate ISBN format
        Check for duplicate ISBN
        IF invalid, show error, continue
    ELSE IF type is "title", "author", "genre":
        Check minimum length (2 characters)
        IF too short, show error, continue
    
    RETURN valid input
```

**Validation Rules**:

| Type | Rules |
|------|-------|
| isbn | 10 or 13 digits, unique in database |
| title | Min 2 characters, non-empty |
| author | Min 2 characters, non-empty |
| genre | Min 2 characters, non-empty |

#### `boolean isValidISBN(String isbn)`

**Purpose**: Validates ISBN format

**Regex Pattern**: `\\d{10}|\\d{13}`

**Handles**:
- Removes hyphens and spaces
- Accepts 10-digit or 13-digit numbers

**Returns**: true if valid format, false otherwise

#### `boolean isISBNExists(String isbn)`

**Purpose**: Checks for duplicate ISBN

**Algorithm**: Linear search through array

**Time Complexity**: O(n) where n = number of books

**Returns**: true if exists, false otherwise

#### `int getValidChoice(int minChoice, int maxChoice)`

**Purpose**: Validates menu choice input

**Error Handling**:
- Catches InputMismatchException
- Checks range validity
- Loops until valid input

**Returns**: Valid integer choice

#### `int getValidDays()`

**Purpose**: Validates borrowing days (1-365)

**Constraints**:
- Must be numeric
- Range: 1 to 365 days
- Non-negative integer

**Returns**: Valid days as integer

---

### File I/O Methods

#### `void fileToArray() throws IOException`

**Purpose**: Loads CSV data from file into 2D array

**Algorithm**:
```
STEP 1: Count lines in file
    Scanner scan LibraryStore.txt
    Count non-empty lines
    
STEP 2: Initialize array
    arr = new String[lineCount][7]
    
STEP 3: Parse CSV data
    For each line:
        Split by comma delimiter
        Store 7 fields per row
```

**Time Complexity**: O(n*7) = O(n)

**Exception Handling**: Throws IOException if file not found

**Data Format Assumed**:
```
Title,ISBN,Author,Genre,IssuedTo,IssueDate,ReturnDate
```

#### `void arrayToFile(String[][] temparr, FileWriter fw) throws IOException`

**Purpose**: Writes array data to CSV file

**Algorithm**:
```
STEP 1: Create buffered writer
    BufferedWriter bw = new BufferedWriter(fw)
    PrintWriter pw = new PrintWriter(bw)
    
STEP 2: Write CSV format
    For each row:
        For each column:
            IF column is null or empty:
                Write "None,"
            ELSE:
                Write value + ","
        Write newline
    
STEP 3: Flush and close
    pw.close()
    bw.close()
    fw.close()
    
STEP 4: Reload data
    fileToArray()
```

**CSV Format Output**:
```
The Hobbit,9780547928227,J.R.R. Tolkien,Fantasy,None,None,None
```

---

### Book Management Methods

#### `void addBooks() throws IOException`

**Purpose**: Add new books to database

**Workflow**:
1. Get number of books from user
2. For each book, collect:
   - Title (validated)
   - ISBN (validated, unique check)
   - Author (validated)
   - Genre (validated)
   - Set status fields to "None"
3. Append to database file
4. Reload array from file

**Input Validation**: 
- Number must be positive integer
- All fields validated through `getValidInput()`
- Duplicate ISBN prevented

**Error Handling**:
- Try-catch for IOException
- User-friendly error messages

#### `void removeBooks() throws IOException`

**Purpose**: Remove book from database

**Workflow**:
1. Check database not empty
2. Get book title
3. Search for exact match
4. Display book details
5. Request confirmation
6. Create new array without book
7. Write to file
8. Reload array

**Algorithm for Removal**:
```
Create newArr with length = arr.length - 1
newIdx = 0
FOR i = 0 TO arr.length:
    IF i != foundIndex:
        newArr[newIdx] = arr[i]
        newIdx++
Overwrite file with newArr
```

**Time Complexity**: O(n)

#### `void searchBooks()`

**Purpose**: Search books with multiple criteria

**Search Options**:
1. **By Title** (column 0)
2. **By ISBN** (column 1)
3. **By Author** (column 2)
4. **By Genre** (column 3)

**Search Algorithm**: Partial matching
```
FOR each book in array:
    IF searchColumn contains searchTerm (case-insensitive):
        Add to results list
Display all matching books
```

**Features**:
- Case-insensitive comparison
- Partial substring matching
- Multiple results support

#### `void issueBooks() throws IOException`

**Purpose**: Issue book to borrower

**Workflow**:
1. Verify database not empty
2. Search for book title
3. Check if already issued
4. Get borrower name
5. Record current date
6. Get borrowing period (1-365 days)
7. Calculate return date
8. Update file

**Return Date Calculation**:
```
issueDate = TODAY
calendarObj.add(Calendar.DATE, daysEntered)
returnDate = calendarObj.getTime()
Format as DD/MM/YYYY
```

**Fields Updated**:
- Column 4: Borrower name
- Column 5: Issue date (DD/MM/YYYY)
- Column 6: Return date (DD/MM/YYYY)

#### `void returnBooks() throws ParseException, IOException`

**Purpose**: Process book return with late fee calculation

**Workflow**:
1. Verify database not empty
2. Search for book title
3. Check if book is issued
4. Calculate if late
5. If late, prompt for daily fine
6. Calculate total fine
7. Request confirmation
8. Reset issue fields to "None"
9. Update file

**Late Fee Calculation**:
```
IF return is AFTER due date:
    days_late = (today - dueDate) / (1000*60*60*24)
    days_late = days_late % 365  // Max 365 days
    total_fine = finePerDay * days_late
ELSE:
    days_late = 0
    Notify "Returned on time"
```

**Date Parsing**: `SimpleDateFormat("dd/MM/yyyy")`

---

### Display Methods

#### `void homeScreen() throws IOException, ParseException`

**Purpose**: Main application loop and menu

**Features**:
- Persistent menu loop
- Exception handling for all operations
- Menu options 1-7
- Clean error recovery
- Data persistence across operations

**Menu Structure**:
```
1. Issue a book
2. Return a book  
3. Search for a book
4. Add books to database
5. Remove a book
6. View all books
7. Exit program
```

#### `void viewAllBooks()`

**Purpose**: Display all books in table format

**Format**:
```
✓ Found X book(s):

No   Title                     ISBN           Author               Genre      Issued to       Issued on Return by
==================================================================================================
1    The Hobbit               9780547928227  J.R.R. Tolkien       Fantasy    None            None      None
2    1984                     9780451524935  George Orwell        Dystopian  John Doe       23/03/2026 30/03/2026
```

**Formatting**:
- Fixed-width columns
- Truncates long strings (>28 chars)
- Right-padded with spaces
- Line separator for clarity

#### `void printBookHeader()`

**Purpose**: Print table header

**Format String**: `%-6s %-30s %-15s %-20s %-10s %-15s %-10s %-10s`

**Columns**: 
1. No (6 chars)
2. Title (30 chars)
3. ISBN (15 chars)
4. Author (20 chars)
5. Genre (10 chars)
6. Issued to (15 chars)
7. Issued on (10 chars)
8. Return by (10 chars)

#### `void printBookRow(int slNo, int arrIdx)`

**Purpose**: Print formatted book row

**Truncation**: Strings > length truncated with ".."

**Example Formatting**:
```java
System.out.printf("%-6d %-30s ...", slNo, truncate(arr[arrIdx][0], 28));
```

#### `String truncate(String str, int length)`

**Purpose**: Truncate string with ellipsis if too long

**Logic**:
```
IF str.length() > length:
    RETURN str.substring(0, length-2) + ".."
ELSE:
    RETURN str unchanged
```

#### `int specialSearch(String task)`

**Purpose**: Search for specific book for issue/return

**Parameters**: task - "issue" or "return"

**Behavior**:
- Loop through matches
- Display each match
- Allow user to select correct book
- Return array index of selection

**Returns**: Index in array where book found

---

### Helper Methods

#### `void fileToArray()`

Loads file into memory array

**Fields Populated**:
- `arr[][]` - 2D string array
- Global state updated

#### `void homeScreen()`

Main event loop managing user interactions

---

## Data Structures

### Primary Data Structure: 2D Array

**Declaration**:
```java
String arr[][];  // rows = books, cols = 7 fields
```

**Dimensions**:
- **Rows**: Dynamic (grows when books added)
- **Columns**: Fixed at 7

**Column Mapping**:
```
Index | Field      | Example
------|------------|-------------------
  0   | Title      | "The Hobbit"
  1   | ISBN       | "9780547928227"
  2   | Author     | "J.R.R. Tolkien"
  3   | Genre      | "Fantasy"
  4   | IssuedTo   | "John Doe" or "None"
  5   | IssueDate  | "23/03/2026" or "None"
  6   | ReturnDate | "30/03/2026" or "None"
```

**Why 2D Array**:
- Simple implementation
- Fast access O(1)
- Suitable for educational purposes
- Easy file mapping to CSV

**Limitations**:
- Fixed 7 columns (extensibility issue)
- Manual memory management
- Inefficient for large datasets
- No built-in search indexing

---

## File Format

### Storage Format: CSV (Comma-Separated Values)

**File Name**: `LibraryStore.txt`

**Format Structure**:
```
Title,ISBN,Author,Genre,BorrowedBy,IssueDate,ReturnDate
```

**Example File Content**:
```
The Hobbit,9780547928227,J.R.R. Tolkien,Fantasy,None,None,None
1984,9780451524935,George Orwell,Dystopian,John Doe,23/03/2026,30/03/2026
Pride and Prejudice,9780451524934,Jane Austen,Romance,None,None,None
```

**File Specifications**:
- **Delimiter**: Comma (`,`)
- **Text Quote**: None
- **Line Terminator**: Newline character
- **Encoding**: Default system encoding
- **Location**: Project root directory

**Data Types in File**:
- All stored as strings
- Dates in DD/MM/YYYY format
- "None" represents NULL/empty values

### File Parsing Example

**Input**: `"The Hobbit,9780547928227,J.R.R. Tolkien,Fantasy,None,None,None"`

**After StringTokenizer Split**:
```
arr[0] = {"The Hobbit", "9780547928227", "J.R.R. Tolkien", "Fantasy", "None", "None", "None"}
```

---

## Design Decisions

### 1. **2D Array vs Database**

**Decision**: Use 2D String array

**Rationale**:
- Educational project - keep simple
- No external dependencies
- Fast prototyping
- Suitable for small-medium datasets (< 10,000 books)

**Trade-offs**:
```
Pros:
  + Simple to understand
  + No database setup
  + Fast access patterns
  + Easy to debug

Cons:
  - Loads all data to memory
  - No query optimization
  - Scaling challenges
  - Limited integrity constraints
```

### 2. **CSV vs XML/JSON**

**Decision**: Use CSV format

**Rationale**:
- Simple parsing with StringTokenizer
- Human-readable format
- Compatible with spreadsheet software
- Easy backup/export

**Parsing Method**: StringTokenizer with comma delimiter

### 3. **Input Validation Strategy**

**Decision**: Validate at input point (not storage)

**Benefits**:
- Prevents invalid data entry
- Immediate user feedback
- Reduces error handling complexity
- Maintains data integrity

**Implementation**: Individual validation methods per field type

### 4. **Date Format: DD/MM/YYYY**

**Decision**: Use DD/MM/YYYY format

**Rationale**:
- International standard
- Consistent with SimpleDateFormat
- Human-readable
- Easy to store as string

**Implementation**:
```java
new SimpleDateFormat("dd/MM/yyyy").format(date)
```

### 5. **Search Algorithm: Linear Scan**

**Decision**: Linear search through all records

**Complexity**: O(n) where n = number of books

**Rationale**:
- Suitable for small datasets
- Simple implementation
- Supports partial matching
- No indexing overhead

**Alternative**: Could use HashMap index for O(1) lookup

### 6. **Menu-Driven CLI**

**Decision**: Text-based menu interface

**Advantages**:
- Universal compatibility
- No GUI dependencies
- Easy for batch testing
- Clear user workflow

**Navigation**: Loop-based with user input parsing

---

## Code Quality

### Style Guidelines

**Naming Conventions**:
- Classes: PascalCase (`Library`)
- Methods: camelCase (`addBooks()`, `getValidInput()`)
- Variables: camelCase (`borrowerName`, `issuedDate`)
- Constants: UPPER_CASE (if any)

**Code Organization**:
1. Instance variables
2. Validation methods
3. File I/O methods
4. Book management methods
5. Display methods
6. Main method

**Documentation**:
- Method headers with purpose
- Inline comments for complex logic
- Clear variable names
- Error message clarity

### Exception Handling

**Handled Exceptions**:
- `IOException`: File operations
- `ParseException`: Date parsing
- `InputMismatchException`: Scanner input

**Strategy**:
- Catch specific exceptions
- Provide user-friendly messages
- Log errors with context
- Allow recovery/retry

### Testing Approach

**Manual Testing**:
- Menu navigation
- Input validation
- Data persistence
- Error scenarios

**See**: `TEST_CASES.md` for comprehensive test suite

---

## Performance Characteristics

### Time Complexity Analysis

| Operation | Complexity | Notes |
|-----------|-----------|-------|
| Add book | O(1) | Append operation |
| Remove book | O(n) | Requires array reconstruction |
| Search book | O(n) | Linear scan through array |
| Issue book | O(n) | Search + update |
| Return book | O(n) | Search + calculate + update |
| View all | O(n*7) | Display all records |
| Load file | O(n*7) | Parse all lines |
| Save file | O(n*7) | Write all records |

### Space Complexity

```
Array Storage: O(n*7) where n = number of books
Estimated: ~100 bytes per book record
Example: 1000 books ≈ 100 KB
```

### Scaling Limits

**Practical Limits**:
- Efficient up to ~10,000 books
- Memory constraint: Typical heap size 512MB
- At 100 bytes/book: ~5 million books possible
- Performance degradation beyond 100,000 books

---

## Future Improvements

### Short-term Enhancements

1. **Better Data Structure**
   - Replace array with ArrayList<Book>
   - Create Book class for type safety
   - Enable dynamic column addition

2. **Search Optimization**
   - HashMap index for title/ISBN
   - TreeMap for sorted queries
   - Keyword search integration

3. **Input/Output**
   - GUI using Swing
   - Export to PDF/Excel
   - Batch import functionality

### Medium-term Features

1. **Database Integration**
   - SQLite for local database
   - JDBC connection pooling
   - SQL query support

2. **Advanced Features**
   - Member management
   - Book reservations
   - Overdue notifications
   - Usage statistics

3. **Architecture**
   - MVC pattern implementation
   - Service layer separation
   - Repository pattern for data access

### Long-term Vision

1. **Web Application**
   - Spring Boot REST API
   - Angular/React frontend
   - Real-time updates

2. **Enterprise Features**
   - Multi-branch support
   - Role-based access control
   - Audit trails
   - Email notifications

3. **Mobile App**
   - Native iOS/Android app
   - QR code scanning
   - Mobile search/reserve

---

## Security Considerations

### Current Implementation

**Data Security**:
- Plain text storage (no encryption)
- No access control
- No audit logging
- Single-user application

### Security Recommendations

**For Production**:
1. Implement database encryption
2. Add user authentication
3. Enable audit trails
4. Validate file permissions
5. Regular backup procedures
6. SQL injection prevention (if using SQL)

### Data Validation

**Current Approach**:
- Input validation before storage
- Format validation for dates
- ISBN format checking
- Duplicate prevention

**Could Improve**:
- Sanitize string inputs
- Add ACID properties
- Implement transactions
- Add data integrity constraints

---

## Troubleshooting Guide

### Common Issues

**Issue**: File not found exception
- **Cause**: LibraryStore.txt missing
- **Solution**: Add first book (creates file)
- **Prevention**: Check write permissions

**Issue**: Scanner not reading input
- **Cause**: InputMismatchException
- **Solution**: Clear input buffer with sc.nextLine()
- **Implementation**: Done in validation methods

**Issue**: Date parsing error
- **Cause**: Invalid date format in file
- **Solution**: Verify DD/MM/YYYY format
- **Prevention**: Use SimpleDateFormat consistently

**Issue**: Duplicate ISBN not prevented
- **Cause**: isISBNExists() not called
- **Solution**: Always validate in getValidInput()
- **Prevention**: Review validation logic

---

## Code Metrics

**Source Lines of Code (SLOC)**: ~570 lines

**Method Count**: 17 public/private methods

**Cyclomatic Complexity**: Low (mostly simple if-else)

**Test Coverage**: 51 test cases in TEST_CASES.md

---

## References & Resources

- Java Scanner Documentation
- SimpleDateFormat API
- StringTokenizer Documentation  
- Java File I/O Best Practices
- CSV Format Specification (RFC 4180)

---

**Document Version**: 1.0  
**Last Updated**: March 23, 2026  
**Audience**: Developers, Students, Code Reviewers
