import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Library {

    String arr[][];
    int cols = 7, found = 0;
    Scanner sc = new Scanner(System.in);
    String file = "LibraryStore.txt";

    // Input Validation Methods
    private String getValidInput(String prompt, String type) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("❌ Input cannot be empty. Please try again.");
                continue;
            }
            
            if (type.equals("isbn")) {
                if (!isValidISBN(input)) {
                    System.out.println("❌ Invalid ISBN format. ISBN should be 10 or 13 digits.");
                    continue;
                }
                if (isISBNExists(input)) {
                    System.out.println("❌ This ISBN already exists in the database.");
                    continue;
                }
            } else if (type.equals("title")) {
                if (input.length() < 2) {
                    System.out.println("❌ Title must be at least 2 characters long.");
                    continue;
                }
            } else if (type.equals("author") || type.equals("genre")) {
                if (input.length() < 2) {
                    System.out.println("❌ " + type.substring(0, 1).toUpperCase() + type.substring(1) + " must be at least 2 characters long.");
                    continue;
                }
            }
            return input;
        }
    }

    private boolean isValidISBN(String isbn) {
        String cleanISBN = isbn.replaceAll("-", "");
        return cleanISBN.matches("\\d{10}|\\d{13}");
    }

    private boolean isISBNExists(String isbn) {
        if (arr == null) return false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i][1].equalsIgnoreCase(isbn)) {
                return true;
            }
        }
        return false;
    }

    private int getValidChoice(int minChoice, int maxChoice) {
        while (true) {
            try {
                if (!sc.hasNextInt()) {
                    sc.nextLine();
                    System.out.print("❌ Invalid input. Please enter a number between " + minChoice + " and " + maxChoice + ": ");
                    continue;
                }
                int choice = sc.nextInt();
                if (choice >= minChoice && choice <= maxChoice) {
                    return choice;
                } else {
                    System.out.print("❌ Choice must be between " + minChoice + " and " + maxChoice + ". Try again: ");
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("❌ Invalid input. Please enter a number: ");
            }
        }
    }

    void fileToArray() throws IOException {
        Scanner fr = new Scanner(new FileReader(file));
        int count = 0;
        while (fr.hasNextLine()) {
            count++;
            fr.nextLine();
        }
        arr = new String[count][cols];
        fr.close();
        count = 0;
        Scanner fr2 = new Scanner(new FileReader(file));
        while (fr2.hasNextLine()) {
            StringTokenizer str = new StringTokenizer(fr2.nextLine(), ",");
            for (int i = 0; i < cols; i++) {
                if (str.hasMoreTokens())
                    arr[count][i] = str.nextToken().trim();
                else
                    arr[count][i] = "None";
            }
            count++;
        }
        fr2.close();
    }

    void arrayToFile(String[][] temparr, FileWriter fw) throws IOException {
        BufferedWriter bw = new BufferedWriter(fw);
        PrintWriter pw = new PrintWriter(bw);
        for (int i = 0; i < temparr.length; i++) {
            for (int j = 0; j < cols; j++) {
                if (temparr[i][j] != null && !temparr[i][j].isEmpty())
                    pw.print(temparr[i][j] + ",");
                else
                    pw.print("None,");
            }
            pw.println("");
        }
        pw.close();
        bw.close();
        fw.close();
        System.out.println("✓ Data synchronized with the database!!");
        fileToArray();
    }

    void addBooks() throws IOException {
        System.out.println("\n========== ADD BOOKS ==========");
        System.out.print("Enter the number of books to be added: ");
        
        int nob = 0;
        while (true) {
            try {
                if (!sc.hasNextInt()) {
                    sc.nextLine();
                    System.out.print("❌ Invalid input. Please enter a valid number: ");
                    continue;
                }
                nob = sc.nextInt();
                if (nob > 0) {
                    break;
                } else {
                    System.out.print("❌ Number of books must be greater than 0. Try again: ");
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("❌ Invalid input. Please enter a number: ");
            }
        }
        
        sc.nextLine(); // Consume newline
        String[][] temparr = new String[nob][cols];
        
        for (int i = 0; i < nob; i++) {
            System.out.println("\n--- Book " + (i + 1) + " ---");
            temparr[i][0] = getValidInput("Enter the title: ", "title");
            temparr[i][1] = getValidInput("Enter the ISBN (10 or 13 digits): ", "isbn");
            temparr[i][2] = getValidInput("Enter the author: ", "author");
            temparr[i][3] = getValidInput("Enter the genre: ", "genre");
            temparr[i][4] = "None";
            temparr[i][5] = "None";
            temparr[i][6] = "None";
        }
        
        try {
            FileWriter fw = new FileWriter(file, true);
            arrayToFile(temparr, fw);
            System.out.println("✓ The books have been added to the database");
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
        
        System.out.print("Enter any digit to return to the home screen: ");
        try {
            sc.nextInt();
        } catch (InputMismatchException e) {
            sc.nextLine();
        }
    }

    void searchBooks() {
        if (arr == null || arr.length == 0) {
            System.out.println("❌ Database is empty. No books to search.");
            System.out.print("Enter any digit to return to home screen: ");
            try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
            return;
        }

        System.out.println("\n========== SEARCH BOOKS ==========");
        System.out.println("Search by: 1 - Title | 2 - ISBN | 3 - Author | 4 - Genre");
        System.out.print("Enter your choice (1-4): ");
        int searchfilter = getValidChoice(1, 4);
        
        sc.nextLine(); // Consume newline
        System.out.print("Enter the search term: ");
        String searchparameter = sc.nextLine().trim();
        
        if (searchparameter.isEmpty()) {
            System.out.println("❌ Search term cannot be empty.");
            System.out.print("Enter any digit to return to home screen: ");
            try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
            return;
        }
        
        int searchcol = searchfilter - 1;
        List<Integer> matchingBooks = new ArrayList<>();
        
        // Search with partial matching
        for (int i = 0; i < arr.length; i++) {
            if (arr[i][searchcol].toLowerCase().contains(searchparameter.toLowerCase())) {
                matchingBooks.add(i);
            }
        }
        
        if (matchingBooks.isEmpty()) {
            System.out.println("❌ No books found matching your search.");
        } else {
            System.out.println("\n✓ Found " + matchingBooks.size() + " book(s):\n");
            printBookHeader();
            for (Integer idx : matchingBooks) {
                printBookRow(idx + 1, idx);
            }
        }
        
        System.out.print("Enter any digit to return to home screen: ");
        try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
    }

    void removeBooks() throws IOException {
        if (arr == null || arr.length == 0) {
            System.out.println("❌ Database is empty. No books to remove.");
            System.out.print("Enter any digit to return to home screen: ");
            try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
            return;
        }

        System.out.println("\n========== REMOVE BOOKS ==========");
        sc.nextLine(); // Consume newline
        String bookName = getValidInput("Enter the title of the book to remove: ", "title");
        
        int foundIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i][0].equalsIgnoreCase(bookName)) {
                foundIndex = i;
                break;
            }
        }
        
        if (foundIndex == -1) {
            System.out.println("❌ Book not found in the database.");
        } else {
            System.out.println("\n--- Book found ---");
            printBookHeader();
            printBookRow(foundIndex + 1, foundIndex);
            
            System.out.print("\nAre you sure you want to delete this book? (1 - Yes, 2 - No): ");
            int choice = getValidChoice(1, 2);
            
            if (choice == 1) {
                // Create new array without the removed book
                String[][] newArr = new String[arr.length - 1][cols];
                int newIdx = 0;
                for (int i = 0; i < arr.length; i++) {
                    if (i != foundIndex) {
                        newArr[newIdx] = arr[i];
                        newIdx++;
                    }
                }
                
                try {
                    FileWriter fw = new FileWriter(file);
                    arrayToFile(newArr, fw);
                    System.out.println("✓ Book has been removed from the database.");
                } catch (IOException e) {
                    System.out.println("❌ Error writing to file: " + e.getMessage());
                }
            } else {
                System.out.println("❌ Deletion cancelled.");
            }
        }
        
        System.out.print("Enter any digit to return to home screen: ");
        try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
    }

    private void printBookHeader() {
        System.out.printf("%-6s %-30s %-15s %-20s %-10s %-15s %-10s %-10s\n",
                "No", "Title", "ISBN", "Author", "Genre", "Issued to", "Issued on", "Return by");
        System.out.println("===============================================================================================================================================================");
    }

    private void printBookRow(int slNo, int arrIdx) {
        System.out.printf("%-6d %-30s %-15s %-20s %-10s %-15s %-10s %-10s\n",
                slNo, truncate(arr[arrIdx][0], 28), truncate(arr[arrIdx][1], 13),
                truncate(arr[arrIdx][2], 18), truncate(arr[arrIdx][3], 8),
                truncate(arr[arrIdx][4], 13), arr[arrIdx][5], arr[arrIdx][6]);
    }

    private String truncate(String str, int length) {
        return str.length() > length ? str.substring(0, length - 2) + ".." : str;
    }

    int specialSearch(String task) {
        sc.nextLine(); // Consume newline
        String name = getValidInput("Enter the title of the book to " + task + ": ", "title");
        found = 0;
        int i = 0;
        
        for (; i < arr.length; i++) {
            if (arr[i][0].equalsIgnoreCase(name)) {
                System.out.println("\n--- Book Found ---");
                System.out.println("Title: " + arr[i][0]);
                System.out.println("Author: " + arr[i][2]);
                System.out.println("ISBN: " + arr[i][1]);
                System.out.println("Genre: " + arr[i][3]);
                
                if (task.equals("return")) {
                    System.out.println("Borrowed by: " + arr[i][4]);
                }
                
                System.out.print("Enter 1 to " + task + " this book, any other digit to continue searching: ");
                int choice = getValidChoice(1, Integer.MAX_VALUE);
                if (choice == 1) {
                    ++found;
                    break;
                }
            }
        }
        return i;
    }

    private int getValidDays() {
        while (true) {
            try {
                if (!sc.hasNextInt()) {
                    sc.nextLine();
                    System.out.print("❌ Invalid input. Please enter a valid number of days: ");
                    continue;
                }
                int days = sc.nextInt();
                if (days > 0 && days <= 365) {
                    return days;
                } else {
                    System.out.print("❌ Days should be between 1 and 365. Try again: ");
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("❌ Invalid input. Please enter a number: ");
            }
        }
    }

    void issueBooks() throws IOException {
        if (arr == null || arr.length == 0) {
            System.out.println("❌ Database is empty. No books to issue.");
            System.out.print("Enter any digit to return to home screen: ");
            try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
            return;
        }

        System.out.println("\n========== ISSUE BOOKS ==========");
        int i = specialSearch("issue");
        
        if (found != 0) {
            if (arr[i][4].equalsIgnoreCase("None")) {
                System.out.print("Enter the person to issue the book to: ");
                String borrower = getValidInput("", "author");
                arr[i][4] = borrower;
                
                Date today = Calendar.getInstance().getTime();
                arr[i][5] = new SimpleDateFormat("dd/MM/yyyy").format(today);
                
                Calendar c = Calendar.getInstance();
                c.setTime(today);
                System.out.print("Enter the number of days for which the book is borrowed: ");
                int days = getValidDays();
                c.add(Calendar.DATE, days);
                arr[i][6] = new SimpleDateFormat("dd/MM/yyyy").format(c.getTime());
                
                try {
                    FileWriter fw = new FileWriter(file);
                    arrayToFile(arr, fw);
                    System.out.println("✓ Book has been issued successfully!");
                } catch (IOException e) {
                    System.out.println("❌ Error writing to file: " + e.getMessage());
                }
            } else {
                System.out.println("❌ The book has already been issued to " + arr[i][4]);
            }
            found = 0;
        } else {
            System.out.println("❌ The book is not present in the database!!");
        }
        
        System.out.print("Enter any digit to return to home screen: ");
        try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
    }

    void returnBooks() throws ParseException, IOException {
        if (arr == null || arr.length == 0) {
            System.out.println("❌ Database is empty. No books to return.");
            System.out.print("Enter any digit to return to home screen: ");
            try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
            return;
        }

        System.out.println("\n========== RETURN BOOKS ==========");
        int i = specialSearch("return");
        
        if (found != 0) {
            if (!arr[i][4].equalsIgnoreCase("None")) {
                Date today = Calendar.getInstance().getTime();
                try {
                    Date returnd = new SimpleDateFormat("dd/MM/yyyy").parse(arr[i][6]);
                    long difference_In_Time = today.getTime() - returnd.getTime();
                    long difference_In_Days = (difference_In_Time / (1000 * 60 * 60 * 24)) % 365;
                    
                    if (difference_In_Days > 0) {
                        System.out.println("⚠ The book has been returned " + difference_In_Days + " days late");
                        System.out.print("Enter the fine to be paid per day: ");
                        
                        int finePerDay = 0;
                        while (true) {
                            try {
                                if (!sc.hasNextInt()) {
                                    sc.nextLine();
                                    System.out.print("❌ Invalid input. Please enter a valid number: ");
                                    continue;
                                }
                                finePerDay = sc.nextInt();
                                if (finePerDay >= 0) {
                                    break;
                                } else {
                                    System.out.print("❌ Fine cannot be negative. Try again: ");
                                }
                            } catch (InputMismatchException e) {
                                sc.nextLine();
                                System.out.print("❌ Invalid input. Please enter a number: ");
                            }
                        }
                        
                        int totalFine = finePerDay * (int) difference_In_Days;
                        System.out.println("✓ Total fine to be paid: " + totalFine);
                    } else {
                        System.out.println("✓ The book has been returned on time");
                    }
                } catch (ParseException e) {
                    System.out.println("❌ Error parsing date: " + e.getMessage());
                }
                
                System.out.print("Enter 1 to confirm return, any other digit to cancel: ");
                int choice = getValidChoice(1, Integer.MAX_VALUE);
                if (choice == 1) {
                    arr[i][4] = "None";
                    arr[i][5] = "None";
                    arr[i][6] = "None";
                    
                    try {
                        FileWriter fw = new FileWriter(file);
                        arrayToFile(arr, fw);
                        System.out.println("✓ Book has been returned successfully!");
                    } catch (IOException e) {
                        System.out.println("❌ Error writing to file: " + e.getMessage());
                    }
                }
            } else {
                System.out.println("❌ The book has not been issued yet.");
            }
        } else {
            System.out.println("❌ The book is not present in the database!");
        }
        
        System.out.print("Enter any digit to return to home screen: ");
        try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
    }

    void homeScreen() throws IOException, ParseException {
        File f = new File(file);
        if (!f.exists()) {
            System.out.println("📚 Welcome to Library Management System!");
            System.out.println("The database is empty. Begin by adding books.\n");
            addBooks();
            if (!f.exists()) return; // Exit if still no file
        }
        
        if (f.length() == 0) {
            System.out.println("📚 Welcome to Library Management System!");
            System.out.println("The database is empty. Begin by adding books.\n");
            addBooks();
        }
        
        fileToArray();
        
        boolean running = true;
        while (running) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║   LIBRARY MANAGEMENT SYSTEM - MAIN MENU   ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1. Issue a book");
            System.out.println("2. Return a book");
            System.out.println("3. Search for a book");
            System.out.println("4. Add books to database");
            System.out.println("5. Remove a book");
            System.out.println("6. View all books");
            System.out.println("7. Exit program");
            System.out.print("Enter your choice (1-7): ");
            
            int choice = getValidChoice(1, 7);
            
            try {
                switch (choice) {
                    case 1:
                        issueBooks();
                        break;
                    case 2:
                        returnBooks();
                        break;
                    case 3:
                        searchBooks();
                        break;
                    case 4:
                        addBooks();
                        break;
                    case 5:
                        removeBooks();
                        break;
                    case 6:
                        viewAllBooks();
                        break;
                    case 7:
                        System.out.println("\n✓ Thank you for using Library Management System. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("❌ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("❌ An error occurred: " + e.getMessage());
            }
        }
    }

    private void viewAllBooks() {
        if (arr == null || arr.length == 0) {
            System.out.println("\n❌ Database is empty. No books to display.");
        } else {
            System.out.println("\n========== ALL BOOKS IN DATABASE ==========");
            System.out.println("Total books: " + arr.length + "\n");
            printBookHeader();
            for (int i = 0; i < arr.length; i++) {
                printBookRow(i + 1, i);
            }
        }
        System.out.print("Enter any digit to return to home screen: ");
        try { sc.nextInt(); } catch (InputMismatchException e) { sc.nextLine(); }
    }

    public static void main(String[] args) {
        Library obj = new Library();
        try {
            obj.homeScreen();
        } catch (Exception e) {
            System.out.println("Error Code : " + e);
        }
    }
}
