# Quick Start Guide - Library Management System

## 5-Minute Setup

### Step 1: Compile the Program
```bash
javac Library.java
```

### Step 2: Run the Application
```bash
java Library
```

### Step 3: Add Your First Book
When prompted, select option `4`:
```
Enter number of books: 1
Enter the title: The Great Gatsby
Enter the ISBN (10 or 13 digits): 9780743273565
Enter the author: F. Scott Fitzgerald
Enter the genre: Fiction
```

### Step 4: View Your Library
Select option `6` to see your book in the database.

---

## Common Tasks

### 🔍 Search for a Book

1. From main menu, select `3`
2. Choose search type:
   - `1` = Search by Title
   - `2` = Search by ISBN
   - `3` = Search by Author
   - `4` = Search by Genre
3. Enter your search term
4. View results

**Example**:
```
Search by: 1 - Title | 2 - ISBN | 3 - Author | 4 - Genre
Enter your choice (1-4): 3
Enter the search term: Fitzgerald
```

### 📤 Issue a Book (Lend it to Someone)

1. From main menu, select `1`
2. Enter book title: `The Great Gatsby`
3. Enter borrower name: `John Smith`
4. Enter days to borrow: `14`
5. System records current date and calculates return date

**Example Return Date**: 
- Issue: 23/03/2026
- Days: 14
- Return by: 06/04/2026

### 📥 Return a Book

1. From main menu, select `2`
2. Enter book title
3. System shows:
   - If on time: "✓ The book has been returned on time"
   - If late: "⚠ The book has been returned X days late"
4. If late, enter daily fine amount
5. Confirm return

**Late Fee Example**:
- Daily fine: $5
- Days late: 3
- Total fine: $15

### 🗑️ Remove a Book

1. From main menu, select `5`
2. Enter book title
3. Review book details
4. Confirm deletion: `1` to delete, `2` to cancel

### ➕ Add Multiple Books

1. From main menu, select `4`
2. Enter number of books: `3` (or more)
3. Fill in details for each book
4. All books added to database

---

## Understanding the Menu

```
╔════════════════════════════════════════╗
║   LIBRARY MANAGEMENT SYSTEM - MAIN MENU   ║
╚════════════════════════════════════════╝
1. Issue a book         → Lend to someone
2. Return a book        → Someone returns it
3. Search for a book    → Find books
4. Add books            → Add new books
5. Remove a book        → Delete a book
6. View all books       → See library
7. Exit program         → Close app
```

---

## Quick Reference: Input Rules

| Field | Rules | Example |
|-------|-------|---------|
| **Title** | 2+ characters | "The Hobbit" |
| **ISBN** | 10 or 13 digits | "9780547928227" |
| **Author** | 2+ characters | "J.R.R. Tolkien" |
| **Genre** | 2+ characters | "Fantasy" |
| **Days** | 1-365 | "14" |
| **Menu** | 1-7 | "1" |

---

## Troubleshooting Quick Tips

**Problem**: `The database is empty`
- **Solution**: Select option `4` to add your first book

**Problem**: `Invalid ISBN format`
- **Solution**: Enter exactly 10 or 13 digits, no hyphens
- **Example**: ✓ `9780743273565` ✗ `978-0-7432-7356-5`

**Problem**: `This ISBN already exists`
- **Solution**: Each book must have unique ISBN

**Problem**: `Book not found`
- **Solution**: Check exact spelling (case doesn't matter)

**Problem**: `Can't return unissued book`
- **Solution**: First issue book (option 1) before returning

---

## Sample Library Records

Here are some real ISBNs you can use for testing:

```
The Hobbit
ISBN: 9780547928227
Author: J.R.R. Tolkien
Genre: Fantasy

1984
ISBN: 9780451524935
Author: George Orwell
Genre: Dystopian

Pride and Prejudice  
ISBN: 9780451524934
Author: Jane Austen
Genre: Romance

To Kill a Mockingbird
ISBN: 9780061120084
Author: Harper Lee
Genre: Fiction

The Great Gatsby
ISBN: 9780743273565
Author: F. Scott Fitzgerald
Genre: Fiction
```

---

## Tips for Best Use

✅ **Do's**:
- Use unique ISBNs for each book
- Use consistent author names (e.g., "Stephen King" not "SK")
- Add books in reasonable quantities at once
- View all books periodically to verify data
- Keep borrowing period realistic (≤ 30 days typical)

❌ **Don'ts**:
- Don't use same ISBN twice
- Don't leave borrower name as "None" when issuing
- Don't enter dates manually (system auto-calculates)
- Don't remove books that are currently issued

---

## File Locations

**Database File**: `LibraryStore.txt` (created in project directory)

**Program File**: `Library.java` (in project directory)

**On Windows**: Also use `windows/LibraryManager.bat`

---

## Getting Help

1. **Validation Error?** → Read the error message (e.g., "❌ Invalid ISBN format")
2. **Operation Failed?** → Check database isn't empty (option 6)
3. **Lost Data?** → Check `LibraryStore.txt` exists
4. **Need Details?** → See `README_ENHANCED.md` for complete documentation
5. **Understanding Code?** → See `DEVELOPER_GUIDE.md`
6. **Want to Test?** → See `TEST_CASES.md` for test scenarios

---

## Keyboard Shortcuts

| Key | Action |
|-----|--------|
| 1-7 | Select menu option |
| Enter| Confirm input |
| Ctrl+C | Force quit (not graceful) |

---

## Example Session

```
Welcome to Library Management System!
The database is empty. Begin by adding books.

========== ADD BOOKS ==========
Enter the number of books to be added: 2

--- Book 1 ---
Enter the title: The Hobbit
Enter the ISBN (10 or 13 digits): 9780547928227
Enter the author: J.R.R. Tolkien
Enter the genre: Fantasy

--- Book 2 ---
Enter the title: 1984
Enter the ISBN (10 or 13 digits): 9780451524935
Enter the author: George Orwell
Enter the genre: Dystopian

✓ Data synchronized with the database!!
✓ The books have been added to the database
Enter any digit to return to the home screen: 1

Main Menu:
1. Issue a book
2. Return a book
3. Search for a book
4. Add books to database
5. Remove a book
6. View all books
7. Exit program
Enter your choice (1-7): 6

========== ALL BOOKS IN DATABASE ==========
Total books: 2

No   Title                     ISBN           Author               Genre      
════════════════════════════════════════════════════════════════════════════════
1    The Hobbit               9780547928227  J.R.R. Tolkien       Fantasy    
2    1984                     9780451524935  George Orwell        Dystopian  

Enter any digit to return to home screen: 1
```

---

## Next Steps

1. ✅ Compile and run the program
2. ✅ Add 3-5 test books
3. ✅ Try searching for books
4. ✅ Issue a book to someone
5. ✅ Return the book
6. ✅ Remove a book
7. ✅ Exit and restart to verify data persists

---

## Need More Information?

- **Full Feature Guide**: Read `README_ENHANCED.md`
- **Code Architecture**: Read `DEVELOPER_GUIDE.md`
- **Testing Guide**: Read `TEST_CASES.md`
- **Error Messages**: Check error output when validation fails

---

**Quick Start Version**: 1.0  
**Created**: March 23, 2026
