# Library Management System - Test Cases

This document provides comprehensive test cases for validating the Library Management System functionality.

## Test Environment Setup

1. **Prerequisites**
   - Java JDK 8 or higher installed
   - Command line/terminal access
   - Write permissions in the project directory

2. **Preparation**
   - Compile: `javac Library.java`
   - Start fresh by deleting any existing `LibraryStore.txt` file
   - Run application: `java Library`

---

## Test Category 1: Input Validation

### Test Case 1.1: Empty Input Handling
**Objective**: Verify system rejects empty inputs for all fields
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `1`
3. At "Enter the title:" prompt, press Enter without typing
4. **Expected Result**: System shows "❌ Input cannot be empty. Please try again."

**Status**: PASS/FAIL

### Test Case 1.2: ISBN Validation - Valid 13-digit
**Objective**: Verify acceptance of valid 13-digit ISBN
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `1`
3. Enter title: `The Great Gatsby`
4. At ISBN prompt, enter: `9780743273565`
5. **Expected Result**: ISBN accepted, continues to author prompt

**Status**: PASS/FAIL

### Test Case 1.3: ISBN Validation - Valid 10-digit
**Objective**: Verify acceptance of valid 10-digit ISBN
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `1`
3. Enter title: `Pride and Prejudice`
4. At ISBN prompt, enter: `0451524934`
5. **Expected Result**: ISBN accepted

**Status**: PASS/FAIL

### Test Case 1.4: ISBN Validation - Invalid Format
**Objective**: Verify rejection of invalid ISBN formats
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `1`
3. Enter title: `Test Book`
4. At ISBN prompt, enter: `ABC1234567890`
5. **Expected Result**: System shows "❌ Invalid ISBN format. ISBN should be 10 or 13 digits."

**Status**: PASS/FAIL

### Test Case 1.5: Duplicate ISBN Prevention
**Objective**: Verify system prevents duplicate ISBN entries
**Steps**:
1. Add a book with ISBN: `9780743273565`
2. Try adding another book with ISBN: `9780743273565`
3. **Expected Result**: System shows "❌ This ISBN already exists in the database."

**Status**: PASS/FAIL

### Test Case 1.6: Title Length Validation
**Objective**: Verify system requires minimum title length
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `1`
3. At title prompt, enter: `A`
4. **Expected Result**: System shows "❌ Title must be at least 2 characters long."

**Status**: PASS/FAIL

### Test Case 1.7: Invalid Menu Choice
**Objective**: Verify system rejects invalid menu options
**Steps**:
1. At main menu, enter: `10`
2. **Expected Result**: System shows "❌ Choice must be between 1 and 7."

**Status**: PASS/FAIL

### Test Case 1.8: Non-numeric Days Input
**Objective**: Verify system rejects non-numeric days
**Steps**:
1. Select option "4" (Add Books) and add one book
2. Select option "1" (Issue Book) and find the book
3. Enter borrower name: `John Doe`
4. At days prompt, enter: `abc`
5. **Expected Result**: System shows "❌ Invalid input. Please enter a number:"

**Status**: PASS/FAIL

### Test Case 1.9: Days Range Validation
**Objective**: Verify system validates day range (1-365)
**Steps**:
1. Attempt to issue a book with 0 days
2. **Expected Result**: System shows error: "Days should be between 1 and 365"
3. Attempt with 366 days
4. **Expected Result**: Same error message

**Status**: PASS/FAIL

---

## Test Category 2: Add Books Functionality

### Test Case 2.1: Single Book Addition
**Objective**: Verify adding a single book
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `1`
3. Enter title: `The Hobbit`
4. Enter ISBN: `9780547928227`
5. Enter author: `J.R.R. Tolkien`
6. Enter genre: `Fantasy`
7. **Expected Result**: Message "✓ The books have been added to the database"

**Status**: PASS/FAIL

### Test Case 2.2: Multiple Books Addition
**Objective**: Verify adding multiple books
**Steps**:
1. Select option "4" (Add Books)
2. Enter number of books: `3`
3. Add book 1: The Hobbit / 9780547928227 / J.R.R. Tolkien / Fantasy
4. Add book 2: Dune / 9780441172719 / Frank Herbert / Science Fiction
5. Add book 3: Neuromancer / 9780441569595 / William Gibson / Cyberpunk
6. **Expected Result**: All three books added successfully

**Status**: PASS/FAIL

### Test Case 2.3: View Added Books
**Objective**: Verify added books appear in database
**Steps**:
1. Add a book as per Test Case 2.1
2. Select option "6" (View All Books)
3. **Expected Result**: Shows the added book in table format with all 7 fields

**Status**: PASS/FAIL

### Test Case 2.4: Case-Insensitive Search After Adding
**Objective**: Verify added books can be found with various cases
**Steps**:
1. Add book: "The Great Gatsby"
2. Select option "3" (Search)
3. Search for: "the great gatsby" (lowercase)
4. **Expected Result**: Book is found

**Status**: PASS/FAIL

---

## Test Category 3: Search Functionality

### Test Case 3.1: Search by Title - Exact Match
**Objective**: Verify exact title search
**Steps**:
1. Add book: "To Kill a Mockingbird"
2. Select option "3" (Search)
3. Choose filter: `1` (Title)
4. Enter: `To Kill a Mockingbird`
5. **Expected Result**: Book found and displayed

**Status**: PASS/FAIL

### Test Case 3.2: Search by Title - Partial Match
**Objective**: Verify partial title search
**Steps**:
1. Add book: "The Catcher in the Rye"
2. Select option "3" (Search)
3. Choose filter: `1` (Title)
4. Enter: `Catcher`
5. **Expected Result**: Book found (partial matching works)

**Status**: PASS/FAIL

### Test Case 3.3: Search by ISBN
**Objective**: Verify ISBN search
**Steps**:
1. Add book with ISBN: `9780061120084`
2. Select option "3" (Search)
3. Choose filter: `2` (ISBN)
4. Enter: `9780061120084`
5. **Expected Result**: Book found

**Status**: PASS/FAIL

### Test Case 3.4: Search by Author
**Objective**: Verify author search
**Steps**:
1. Add book by author: "Harper Lee"
2. Select option "3" (Search)
3. Choose filter: `3` (Author)
4. Enter: `Harper Lee`
5. **Expected Result**: Book found

**Status**: PASS/FAIL

### Test Case 3.5: Search by Genre
**Objective**: Verify genre search
**Steps**:
1. Add book with genre: "Mystery"
2. Select option "3" (Search)
3. Choose filter: `4` (Genre)
4. Enter: `Mystery`
5. **Expected Result**: Book found

**Status**: PASS/FAIL

### Test Case 3.6: Search - No Results
**Objective**: Verify handling of no search results
**Steps**:
1. Select option "3" (Search)
2. Choose filter: `1` (Title)
3. Enter: `NonExistentBook`
4. **Expected Result**: Shows "❌ No books found matching your search."

**Status**: PASS/FAIL

### Test Case 3.7: Search - Case Insensitive
**Objective**: Verify case-insensitive search
**Steps**:
1. Add book: "The Great Gatsby"
2. Select option "3" (Search)
3. Choose filter: `1` (Title)
4. Enter: `THE GREAT GATSBY`
5. **Expected Result**: Book found (case-insensitive)

**Status**: PASS/FAIL

### Test Case 3.8: Search Empty Database
**Objective**: Verify search on empty database
**Steps**:
1. Start with empty database
2. Select option "3" (Search)
3. **Expected Result**: Shows "❌ Database is empty. No books to search."

**Status**: PASS/FAIL

---

## Test Category 4: Issue Books Functionality

### Test Case 4.1: Issue Book - Success
**Objective**: Verify successful book issuance
**Steps**:
1. Add book: "1984" / ISBN: 9780451524935 / George Orwell / Dystopian
2. Select option "1" (Issue Book)
3. Enter title: `1984`
4. Confirm book selection: `1`
5. Enter borrower: `John Smith`
6. Enter days: `14`
7. **Expected Result**: Message "✓ Book has been issued successfully!"

**Status**: PASS/FAIL

### Test Case 4.2: Issue Book - Already Issued
**Objective**: Verify system prevents re-issuing issued book
**Steps**:
1. Issue a book (per Test Case 4.1)
2. Select option "1" (Issue Book)
3. Enter same title: `1984`
4. Confirm: `1`
5. **Expected Result**: Shows "❌ The book has already been issued to John Smith"

**Status**: PASS/FAIL

### Test Case 4.3: Issue Non-existent Book
**Objective**: Verify handling of issuing non-existent book
**Steps**:
1. Select option "1" (Issue Book)
2. Enter title: `NonExistentBook`
3. **Expected Result**: Shows "❌ The book is not present in the database!!"

**Status**: PASS/FAIL

### Test Case 4.4: Verify Issue Date Recording
**Objective**: Verify system records current date on issuance
**Steps**:
1. Issue a book with 14-day borrowing period
2. Note the current date
3. Select option "6" (View All Books)
4. **Expected Result**: Issued date shows today's date in DD/MM/YYYY format

**Status**: PASS/FAIL

### Test Case 4.5: Verify Return Date Calculation
**Objective**: Verify system calculates correct return date
**Steps**:
1. Issue a book on 23/03/2026 with 7 days
2. Select option "6" (View All Books)
3. **Expected Result**: Return date shows 30/03/2026

**Status**: PASS/FAIL

---

## Test Category 5: Return Books Functionality

### Test Case 5.1: Return Book On Time
**Objective**: Verify returning book on time
**Steps**:
1. Issue a book with 14 days
2. Next day, select option "2" (Return Book)
3. Enter title of issued book
4. Confirm: `1`
5. **Expected Result**: Shows "✓ The book has been returned on time"

**Status**: PASS/FAIL

### Test Case 5.2: Return Book Late
**Objective**: Verify returning book late and calculating fine
**Steps**:
1. Issue book with 1 day expiry
2. Wait/simulate 5 days later
3. Select option "2" (Return Book)
4. Enter title
5. Confirm: `1`
6. See "⚠ The book has been returned X days late"
7. Enter fine per day: `50`
8. **Expected Result**: Shows calculated total fine (fine per day * days late)

**Status**: PASS/FAIL

### Test Case 5.3: Return Book Not Issued
**Objective**: Verify system prevents returning non-issued book
**Steps**:
1. Add book but don't issue it
2. Select option "2" (Return Book)
3. Enter book title
4. **Expected Result**: Shows "❌ The book has not been issued yet."

**Status**: PASS/FAIL

### Test Case 5.4: Return Non-existent Book
**Objective**: Verify handling of returning non-existent book
**Steps**:
1. Select option "2" (Return Book)
2. Enter title: `NonExistentBook`
3. **Expected Result**: Shows "❌ The book is not present in the database!"

**Status**: PASS/FAIL

### Test Case 5.5: Verify Book Status After Return
**Objective**: Verify book status resets after return
**Steps**:
1. Issue a book
2. Return the book
3. Select option "6" (View All Books)
4. **Expected Result**: Book shows "None" for Issued to, Issue Date, and Return Date

**Status**: PASS/FAIL

### Test Case 5.6: Reissue Returned Book
**Objective**: Verify returned book can be reissued
**Steps**:
1. Issue book to John
2. Return book
3. Issue same book to Mary
4. **Expected Result**: Book successfully issued to Mary with new dates

**Status**: PASS/FAIL

---

## Test Category 6: Remove Books Functionality

### Test Case 6.1: Remove Book - Success
**Objective**: Verify successful book removal
**Steps**:
1. Add book: "The Alchemist"
2. Select option "5" (Remove Book)
3. Enter title: `The Alchemist`
4. Confirm display: book found
5. Confirm delete: `1`
6. **Expected Result**: Message "✓ Book has been removed from the database."

**Status**: PASS/FAIL

### Test Case 6.2: Remove Non-existent Book
**Objective**: Verify handling of removing non-existent book
**Steps**:
1. Select option "5" (Remove Book)
2. Enter title: `NonExistentBook`
3. **Expected Result**: Shows "❌ Book not found in the database."

**Status**: PASS/FAIL

### Test Case 6.3: Remove Book with Confirmation
**Objective**: Verify deletion requires confirmation
**Steps**:
1. Add book: "A Brief History of Time"
2. Select option "5" (Remove Book)
3. Enter title: `A Brief History of Time`
4. At confirmation, enter: `2` (No)
5. **Expected Result**: Shows "❌ Deletion cancelled."

**Status**: PASS/FAIL

### Test Case 6.4: Verify Removal From Database
**Objective**: Verify removed book no longer exists
**Steps**:
1. Add and then remove a book
2. Select option "6" (View All Books)
3. **Expected Result**: Removed book doesn't appear in list

**Status**: PASS/FAIL

### Test Case 6.5: Remove Issued Book
**Objective**: Verify system allows removal of issued books
**Steps**:
1. Add book and issue it
2. Select option "5" (Remove Book)
3. Enter title of issued book
4. Confirm removal
5. **Expected Result**: Book is removed
6. Select option "6" to verify not in database

**Status**: PASS/FAIL

---

## Test Category 7: View All Books

### Test Case 7.1: View Books - Table Format
**Objective**: Verify correct table formatting
**Steps**:
1. Add 2-3 books
2. Select option "6" (View All Books)
3. **Expected Result**: 
   - Books displayed in formatted table
   - Headers: No, Title, ISBN, Author, Genre, Issued to, Issued on, Return by
   - Correct total book count shown
   - All book data visible

**Status**: PASS/FAIL

### Test Case 7.2: View Empty Database
**Objective**: Verify handling when viewing empty database
**Steps**:
1. Start with empty database
2. Select option "6" (View All Books)
3. **Expected Result**: Shows "❌ Database is empty. No books to display."

**Status**: PASS/FAIL

### Test Case 7.3: View Books - Long Titles
**Objective**: Verify long titles are truncated correctly
**Steps**:
1. Add book with very long title
2. Select option "6" (View All Books)
3. **Expected Result**: Long titles truncated with ".." and remain readable

**Status**: PASS/FAIL

---

## Test Category 8: Data Persistence

### Test Case 8.1: Data Survives Program Restart
**Objective**: Verify data persists between sessions
**Steps**:
1. Add 3 books
2. Exit program (option "7")
3. Run program again: `java Library`
4. Select option "6" (View All Books)
5. **Expected Result**: All 3 books still present

**Status**: PASS/FAIL

### Test Case 8.2: Issue Status Persists
**Objective**: Verify issue status survives restart
**Steps**:
1. Add book and issue it
2. Note the issue details
3. Exit program
4. Run program again
5. Select option "6" (View All Books)
6. **Expected Result**: Book still shows as issued with same details

**Status**: PASS/FAIL

### Test Case 8.3: File Creation
**Objective**: Verify LibraryStore.txt is created
**Steps**:
1. Start with empty directory (delete LibraryStore.txt)
2. Run program and add a book
3. Exit program
4. Check directory
5. **Expected Result**: `LibraryStore.txt` file created in project directory

**Status**: PASS/FAIL

---

## Test Category 9: Error Recovery

### Test Case 9.1: Invalid Input Recovery
**Objective**: Verify system recovers from invalid input
**Steps**:
1. At menu, enter invalid choice: `abc`
2. Then enter valid choice: `6`
3. **Expected Result**: System recovers and processes valid choice

**Status**: PASS/FAIL

### Test Case 9.2: Continue After Error
**Objective**: Verify user can continue after error
**Steps**:
1. Trigger an error (e.g., empty input)
2. System prompts for retry
3. Provide valid input
4. **Expected Result**: Operation completes successfully

**Status**: PASS/FAIL

---

## Test Category 10: Edge Cases

### Test Case 10.1: Maximum Days Boundary
**Objective**: Verify boundary validation for days
**Steps**:
1. Issue book with exactly 365 days
2. **Expected Result**: Accepted
3. Try with 366 days
4. **Expected Result**: Rejected

**Status**: PASS/FAIL

### Test Case 10.2: Special Characters in Input
**Objective**: Verify system handles special characters
**Steps**:
1. Add book with title: `Harry Potter & the Philosopher's Stone`
2. Search for it
3. **Expected Result**: Found with special characters intact

**Status**: PASS/FAIL

### Test Case 10.3: Very Long Borrower Name
**Objective**: Verify system handles long names
**Steps**:
1. Issue book to: `Dr. Alexander Christopher Montgomery III`
2. View all books
3. **Expected Result**: Name stored correctly

**Status**: PASS/FAIL

### Test Case 10.4: Multiple Books Same Author
**Objective**: Verify searching author with multiple books
**Steps**:
1. Add 3 books by "Agatha Christie"
2. Search by author: `Agatha Christie`
3. **Expected Result**: All 3 books found

**Status**: PASS/FAIL

---

## Test Category 11: Menu Navigation

### Test Case 11.1: Sequential Menu Usage
**Objective**: Verify menu works through multiple operations
**Steps**:
1. Add book
2. Issue book
3. Search book
4. View all books
5. Return to menu each time
6. **Expected Result**: All operations complete, navigation works

**Status**: PASS/FAIL

### Test Case 11.2: Exit Program
**Objective**: Verify clean exit
**Steps**:
1. Select option "7"
2. **Expected Result**: Message "✓ Thank you for using Library Management System. Goodbye!"
3. Program terminates

**Status**: PASS/FAIL

---

## Summary Test Cases

| Test Category | Total Tests | Pass | Fail | Notes |
|---|---|---|---|---|
| Input Validation | 9 | | | |
| Add Books | 4 | | | |
| Search Functionality | 8 | | | |
| Issue Books | 5 | | | |
| Return Books | 6 | | | |
| Remove Books | 5 | | | |
| View All Books | 3 | | | |
| Data Persistence | 3 | | | |
| Error Recovery | 2 | | | |
| Edge Cases | 4 | | | |
| Menu Navigation | 2 | | | |
| **TOTAL** | **51** | | | |

---

## Testing Best Practices

1. **Test in Sequence**: Complete tests in category order
2. **Document Results**: Mark PASS/FAIL for verification
3. **Use Fresh Database**: Delete LibraryStore.txt between test sets
4. **Verify All Fields**: Check all 7 book fields are present
5. **Test Boundaries**: Always test min/max values
6. **Check Error Messages**: Verify user-friendly error outputs
7. **Validate Data**: Confirm data appears correctly in file

---

**Document Version**: 1.0  
**Last Updated**: March 23, 2026
