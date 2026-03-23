# Library Management System

A comprehensive command-line interface (CLI) for managing books in a library written in Java.

## Features

✅ **Add Books** - Add new books to the library database with full validation
✅ **Remove Books** - Delete books from the library with confirmation
✅ **Search Books** - Search by title, ISBN, author, or genre with partial matching
✅ **Issue Books** - Lend books to patrons with automatic date tracking
✅ **Return Books** - Process book returns with late fee calculation
✅ **View All Books** - Display complete library catalog
✅ **Input Validation** - Comprehensive validation for all user inputs
✅ **Error Handling** - Robust error handling throughout the application
✅ **File Storage** - Persistent storage using CSV format

## System Requirements

- Java JDK 8 or higher
- Minimum 50MB free disk space for database file
- Any modern operating system (Windows, macOS, Linux)

## Installation & Setup

### For Linux/macOS/Unix Systems

1. Clone or download the project
2. Navigate to the project directory
3. Compile the Java file:
   ```bash
   javac Library.java
   ```
4. Run the application:
   ```bash
   java Library
   ```

The data will be stored in `LibraryStore.txt` in the project directory.

### For Windows Systems

1. Navigate to the `windows` folder
2. Double-click `LibraryManager.bat` to start the application

Alternative method:
```bash
javac Library.java
java Library
```

The data will be stored in `LibraryStore.txt` in the current directory.

## Usage Guide

### Main Menu Options

```
╔════════════════════════════════════════╗
║   LIBRARY MANAGEMENT SYSTEM - MAIN MENU   ║
╚════════════════════════════════════════╝
1. Issue a book
2. Return a book
3. Search for a book
4. Add books to database
5. Remove a book
6. View all books
7. Exit program
```

### Detailed Operations

#### 1. **Issue a Book**
- Select option 1 from the main menu
- Enter the exact title of the book
- Enter the name of the person borrowing the book
- Enter the number of days for borrowing (1-365 days)
- The system automatically records the issue and return dates

#### 2. **Return a Book**
- Select option 2 from the main menu
- Enter the book title
- The system calculates if the book is returned late
- If late, enter the fine amount per day
- Confirm the return to update the database

#### 3. **Search for a Book**
- Select option 3 from the main menu
- Choose search parameter:
  - 1: Search by Title
  - 2: Search by ISBN
  - 3: Search by Author
  - 4: Search by Genre
- Enter partial or complete search term
- View all matching results

#### 4. **Add Books**
- Select option 4 from the main menu
- Enter the number of books to add
- For each book, provide:
  - **Title**: Book name (minimum 2 characters)
  - **ISBN**: International Standard Book Number (10 or 13 digits)
  - **Author**: Author name (minimum 2 characters)
  - **Genre**: Book category/type (minimum 2 characters)
- Books are automatically added to the database

**Note**: The system prevents duplicate ISBN entries.

#### 5. **Remove a Book**
- Select option 5 from the main menu
- Enter the exact title of the book to remove
- Review the book details
- Confirm deletion when prompted
- The book is removed from the database

#### 6. **View All Books**
- Select option 6 from the main menu
- See a formatted table of all books in the database
- Display includes:
  - Serial Number
  - Title (truncated if too long)
  - ISBN
  - Author
  - Genre
  - Borrower Name (if issued)
  - Issue Date
  - Return Date

#### 7. **Exit Program**
- Select option 7 to gracefully exit the application
- All data is automatically saved before exiting

## Input Validation

The system includes comprehensive validation:

| Field | Validation |
|-------|-----------|
| **Title** | Minimum 2 characters, cannot be empty |
| **ISBN** | 10 or 13 digits only, must be unique |
| **Author** | Minimum 2 characters, cannot be empty |
| **Genre** | Minimum 2 characters, cannot be empty |
| **Borrower Name** | Minimum 2 characters, cannot be empty |
| **Number of Days** | 1-365 days, must be a number |
| **Fine Amount** | Non-negative number, must be numeric |
| **Menu Choice** | Valid option number (1-7) |

## Error Handling

The system handles multiple types of errors gracefully:

- **❌ Empty Input**: Prompts user to enter non-empty values
- **❌ Invalid Format**: Validates ISBN format and other patterns
- **❌ Duplicate ISBN**: Prevents adding books with existing ISBN
- **❌ Book Not Found**: Handles search for non-existent books
- **❌ File Operations**: Manages file read/write errors gracefully
- **❌ Invalid Date Format**: Handles date parsing errors
- **❌ Non-numeric Input**: Validates numeric inputs with proper error messages
- **✓ Success Messages**: Clear confirmation of successful operations
- **⚠ Warning Messages**: Alerts about late returns and other important information

## Data Storage Format

Books are stored in `LibraryStore.txt` with comma-separated values (CSV):

```
Title,ISBN,Author,Genre,BorrowedBy,IssueDate,ReturnDate
The Great Gatsby,9780743273565,F. Scott Fitzgerald,Fiction,John Doe,23/03/2026,30/03/2026
To Kill a Mockingbird,9780061120084,Harper Lee,Fiction,None,None,None
1984,9780451524935,George Orwell,Dystopian,None,None,None
```

- **None** indicates the book is not currently issued

## Book Record Structure

Each book record contains 7 fields:
1. **Title** - Name of the book
2. **ISBN** - International Standard Book Number
3. **Author** - Author's name
4. **Genre** - Book category
5. **Issue to** - Current borrower (None if not issued)
6. **Issue Date** - Date book was borrowed (None if not issued, format: DD/MM/YYYY)
7. **Return Date** - Due return date (None if not issued, format: DD/MM/YYYY)

## Troubleshooting

### Database File Not Found
- The system automatically creates `LibraryStore.txt` when you add the first book
- Ensure write permissions in the project directory
- If errors persist, try running from a directory with write permissions

### Books Not Appearing After Adding
- Click any key to return to home screen
- The system automatically saves to the database file
- Use "View all books" to confirm the books were added

### ISBN Format Errors
- ISBN should be numeric only (no hyphens or spaces in input)
- Valid formats: 10 digits or 13 digits
- Examples:
  - Valid: `9780743273565` (13 digits)
  - Valid: `0743273563` (10 digits)
  - Invalid: `978-0-7432-7356-5` (contains hyphens)

### Date Format Issues
- Dates are automatically formatted as DD/MM/YYYY
- Manual date entry is not required
- System uses your local system time

### Compilation Errors
- Ensure you have Java JDK installed (not just JRE)
- Check Java version: `java -version` (should be 8 or higher)
- Try compiling without warnings: `javac Library.java`

## Advanced Features

### Partial Search Matching
The search feature supports partial matching:
- Search for "Harry" finds "Harry Potter and the Philosopher's Stone"
- Search for "Science" finds all Science Fiction books
- Case-insensitive searching ("tolkien" = "Tolkien" = "TOLKIEN")

### Late Fee Calculation
- Automatically calculates days overdue
- Confirms fee calculation with user before recording return
- Deducts exactly 365 days if overdue by more than a year
- Calculates total fine based on user-specified daily rate

### Duplicate Prevention
- System prevents adding books with duplicate ISBN
- Validates ISBN uniqueness before allowing book addition
- Provides clear feedback if ISBN already exists
- Prevents data inconsistency in the database

### Smart Text Truncation
- Long titles are automatically truncated in table view
- Full information is accessible through search function
- Original data preserved in database file

## Example Workflow

```
1. Start the program
2. Select option "4" to add books
3. Enter number of books: 1
4. Add your first book:
   - Title: The Hobbit
   - ISBN: 9780547928227
   - Author: J.R.R. Tolkien
   - Genre: Fantasy
5. Return to home screen
6. Select option "6" to view all books
7. Select option "3" and search for "Tolkien"
8. Select option "1" to issue the book
   - Borrower name: John Doe
   - Number of days: 14
9. Book is now marked as issued with return date
10. Select option "2" when ready to return after 20 days
    - System calculates 6 days late
11. Pay the applicable late fees
12. Confirm return
```

## File Structure

```
Librarian-main/
├── Library.java              (Main application - enhanced version)
├── LibraryStore.txt          (Database file - auto-created)
├── README.md                 (Original README)
├── README_ENHANCED.md        (This enhanced guide)
└── windows/
    ├── FileCreate.bat
    ├── Library.java
    ├── LibraryFunction.bat
    └── LibraryManager.bat
```

## Code Structure

### Main Classes and Methods

**Library Class** - Main application class containing:

**Validation Methods:**
- `getValidInput(String prompt, String type)` - Validates user input based on type
- `isValidISBN(String isbn)` - Validates ISBN format
- `isISBNExists(String isbn)` - Checks for duplicate ISBNs
- `getValidChoice(int min, int max)` - Validates menu choices
- `getValidDays()` - Validates day input (1-365)

**File Operations:**
- `fileToArray()` - Loads CSV data into memory
- `arrayToFile(String[][] temparr, FileWriter fw)` - Saves data to CSV file

**Book Management:**
- `addBooks()` - Add new books to the database
- `removeBooks()` - Remove books from the database
- `searchBooks()` - Search for books by various criteria
- `issueBooks()` - Issue books to borrowers
- `returnBooks()` - Process book returns with fee calculation

**Display Methods:**
- `homeScreen()` - Main menu and application loop
- `viewAllBooks()` - Display all books in table format
- `printBookHeader()` - Print table header
- `printBookRow(int slNo, int arrIdx)` - Print individual book row
- `truncate(String str, int length)` - Truncate long strings

## Notes

- All data is case-insensitive during searches
- The system uses local system time for date calculations
- Maximum of 1 year tracking period for overdue calculations
- String fields are trimmed of leading/trailing whitespace
- The application maintains data persistence across sessions
- CSV format ensures compatibility with spreadsheet applications

## Performance Characteristics

- **Startup Time**: < 1 second
- **Search Performance**: O(n) where n = number of books
- **Add Books**: O(1) per book (append operation)
- **Remove Books**: O(n) where n = number of books
- **Database Size**: ~100-150 bytes per book record

## Security Considerations

- Stored as plain text CSV (suitable for educational purposes)
- For production use with sensitive data, consider:
  - Database systems (MySQL, PostgreSQL)
  - Encryption for file storage
  - Access control mechanisms
  - Audit logging

## Future Enhancements

Potential features for future versions:
- Member/patron management system
- Book reservations and waitlists
- Fine payment tracking and reports
- Email notifications for overdue books
- Database export to CSV/PDF formats
- Web interface (Spring Boot)
- Multi-user authentication and authorization
- Database backend (SQL)
- Book ratings and reviews
- Renewal of book borrowing period
- Export library report statistics

## Limitations

- Single-user application (no access control)
- No network capability
- Limited to books that fit in memory
- No backup/restore functionality
- Maximum ISBN length limited by parsing

## Known Issues

- None at this time. All features tested and working.

## License

This project is open source and available for educational purposes.

## Support & Feedback

For issues, questions, or suggestions about the Library Management System:
1. Check the troubleshooting section above
2. Review the code comments for detailed explanations
3. Check the error messages for guidance
4. Ensure all inputs follow the validation rules

---

**Version**: 2.0 (Enhanced)  
**Last Updated**: March 23, 2026  
**Status**: Production Ready  
**Compatibility**: Java 8+  
**Platform Support**: Windows, macOS, Linux
