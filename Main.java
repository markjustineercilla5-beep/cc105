
import java.io.*;
import java.util.*;

class Books implements Serializable {

    public ArrayList<String> title = new ArrayList<>();
    public ArrayList<Double> price = new ArrayList<>();
    public ArrayList<Integer> quantity = new ArrayList<>();
    public ArrayList<String> aTitle = new ArrayList<>();
    public ArrayList<Double> aPrice = new ArrayList<>();
    public ArrayList<Integer> aQuantity = new ArrayList<>();
}

class Messages {

    public void mainMenu() {
        System.out.println("+------------------------------+");
        System.out.println("| Book Store Management System |");
        System.out.println("+------------------------------+");
        System.out.println("| 1) View Book List            |");
        System.out.println("| 2) Add Book                  |");
        System.out.println("| 3) Update Book Info          |");
        System.out.println("| 4) Remove Book               |");
        System.out.println("| 5) View Archive              |");
        System.out.println("| 6) Exit                      |");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void viewBookListMenu() {
        System.out.println("+------------------------------+");
        System.out.println("|          Book List!          |");
        System.out.println("+------------------------------+");
    }

    public void addBookMenu() {
        System.out.println("+------------------------------+");
        System.out.println("|           Add Book           |");
        System.out.println("+------------------------------+");
    }

    public void updateBookInfoMenu() {
        System.out.println("+------------------------------+");
        System.out.println("|       Update Book Info       |");
        System.out.println("+------------------------------+");
        System.out.println("| Enter book number            |");
        System.out.println("| Enter 0 to Exit              |");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void updateBookInfoMenuChoices(Books book, int i) {
        System.out.println("+------------------------------+");
        System.out.println("  Update Book Info of " + book.title.get(i));
        System.out.println("+------------------------------+");
        System.out.println("| 1) Update Title              |");
        System.out.println("| 2) Update quantity           |");
        System.out.println("| 3) Update price              |");
        System.out.println("| 4) Exit                      |");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void removeBookMenu() {
        System.out.println("+------------------------------+");
        System.out.println("|         Remove Book!         |");
        System.out.println("+------------------------------+");
        System.out.println("| Enter book number            |");
        System.out.println("| Enter 0 to Exit              |");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void removeBookMenuChoices(Books book, int i) {
        System.out.println("+------------------------------+");
        System.out.println("  Are you sure you want to delete " + book.title.get(i));
        System.out.println("+------------------------------+");
        System.out.println("| Enter YES to proceed         |+");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void viewArchiveMenu(Books book) {
        System.out.println("+------------------------------+");
        System.out.println("|           Archives           |");
        System.out.println("+------------------------------+");
        if (book.aTitle.size() > 0) {
            for (int i = 0; i < book.aTitle.size(); i++) {
                System.out.println("  " + (i + 1) + ") " + "title (" + book.aTitle.get(i) + ") | " + "quantity (" + book.aQuantity.get(i) + ") | price (P" + book.aPrice.get(i) + ")");
            }
        } else {
            System.out.println("|      Archives is empty!      |");
        }
        System.out.println("+------------------------------+");
        System.out.println("| 1) Restore                   |");
        System.out.println("| 2) Empty Archives            |");
        System.out.println("| 3) Back                      |");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void invalidInput() {
        System.out.println("+------------------------------+");
        System.out.println("|        Invalid Input!        |");
        System.out.println("+------------------------------+");
    }

    public void confirmationPrompt() {
        System.out.println("+------------------------------+");
        System.out.println("| Enter YES to proceed         |");
        System.out.println("+------------------------------+");
        System.out.print("  Enter: ");
    }

    public void operationFailed() {
        System.out.println("+------------------------------+");
        System.out.println("|       Operation Failed       |");
        System.out.println("+------------------------------+");
    }

    public void closing() {
        System.out.println("+------------------------------+");
        System.out.println("|     Closing Programm....     |");
        System.out.println("+------------------------------+");
    }
}

class FileManage {
    public Books loadBooks() {
        Books book = new Books();

        try {
            File file = new File("C:\\Users\\ASUS\\OneDrive\\Documents\\Portfolio\\BookData.txt");
            if (file.exists() && file.length() > 0) {
                FileInputStream fileIn = new FileInputStream(file);
                ObjectInputStream ObjectIn = new ObjectInputStream(fileIn);
                book = (Books) ObjectIn.readObject();
                ObjectIn.close();
                fileIn.close();
            }
        } catch (Exception e) {
            System.out.println("+------------------------------+");
            System.out.println("|     Error loading books!     |");
            System.out.println("+------------------------------+");
        }
        return book;
    }

    public void saveBooks(Books book) {
        try {
            FileOutputStream fileOut = new FileOutputStream("C:\\Users\\ASUS\\OneDrive\\Documents\\Portfolio\\BookData.txt");
            ObjectOutputStream ObjectOut = new ObjectOutputStream(fileOut);
            ObjectOut.writeObject(book);
            ObjectOut.close();
            fileOut.close();
            System.out.println("+------------------------------+");
            System.out.println("|     Data has been saved!     |");
            System.out.println("+------------------------------+");
        } catch (IOException e) {
            System.out.println("+------------------------------+");
            System.out.println("|      Error saving book!      |");
            System.out.println("+------------------------------+");
            e.printStackTrace();
        }
    }
}

public class Main {
    public static void main(String[] Args) {

        int bookLoc;
        int userInput, tempQuantity;
        String userInputTitle, confirmation, tempTitle;
        Double userInputPrice, tempPrice;

        FileManage file = new FileManage();
        Messages prompt = new Messages();
        Scanner input = new Scanner(System.in);
        Books book;

        do {
            prompt.mainMenu();
            userInput = input.nextInt();
            input.nextLine();

            switch (userInput) {
                case 1:
                    prompt.viewBookListMenu();
                    book = file.loadBooks();

                    if (book.title.size() > 0) {
                        for (int i = 0; i < book.title.size(); i++) {
                            System.out.println("  " + (i + 1) + ") title (" + book.title.get(i) + ") | " + "quantity (" + book.quantity.get(i) + ") | price (P" + book.price.get(i) + ")");
                        }
                    } else {
                        System.out.println("+------------------------------+");
                        System.out.println("|     There's no data yet!     |");
                        System.out.println("+------------------------------+");
                    }
                    break;
                case 2:
                    book = file.loadBooks();
                    prompt.addBookMenu();
                    System.out.print("    Enter Title    : ");
                    userInputTitle = input.nextLine();
                    do {
                        System.out.print("    Enter Quantity : ");
                        userInput = input.nextInt();
                        input.nextLine();
                        if (userInput <= 0) {
                            prompt.invalidInput();
                        }
                    } while (userInput <= 0);
                    do {
                        System.out.print("    Enter Price    : ");
                        userInputPrice = input.nextDouble();
                        if (userInputPrice <= 0) {
                            prompt.invalidInput();
                        }
                    } while (userInputPrice <= 0);

                    input.nextLine();
                    System.out.println("+------------------------------+");
                    book.title.add(userInputTitle);
                    book.quantity.add(userInput);
                    book.price.add(userInputPrice);
                    prompt.addBookMenu();
                    file.saveBooks(book);
                    break;
                case 3:
                    book = file.loadBooks();
                    prompt.updateBookInfoMenu();
                    userInput = input.nextInt();
                    input.nextLine();
                    bookLoc = userInput - 1;
                    if (userInput >= 1 && userInput <= book.title.size()) {
                        prompt.updateBookInfoMenuChoices(book, userInput - 1);
                        userInput = input.nextInt();
                        input.nextLine();
                        switch (userInput) {
                            case 1:
                                System.out.println("+------------------------------+");
                                System.out.print("  Enter new Name     : ");
                                userInputTitle = input.nextLine();
                                book.title.set(bookLoc, userInputTitle);
                                System.out.println("+------------------------------+");
                                break;
                            case 2:
                                do {
                                    System.out.println("+------------------------------+");
                                    System.out.print("  Enter new Quantity : ");
                                    userInput = input.nextInt();
                                    input.nextLine();
                                    System.out.println("+------------------------------+");
                                    if (userInput < 0) {
                                        prompt.invalidInput();
                                    }
                                } while (userInput < 0);//pwede na po 0 pag naubos na yung book

                                book.quantity.set(bookLoc, userInput);
                                break;
                            case 3:
                                do {
                                    System.out.println("+------------------------------+");
                                    System.out.print("  Enter new Price    : ");
                                    userInputPrice = input.nextDouble();
                                    System.out.println("+------------------------------+");
                                    if (userInputPrice <= 0) {
                                        prompt.invalidInput();
                                    }
                                } while (userInputPrice <= 0);

                                book.price.set(bookLoc, userInputPrice);
                                break;
                            case 4:
                                //Exit napo to
                                break;
                            default:
                                prompt.invalidInput();
                        }
                    } else if (userInput == 0) {
                        //Exit napo to
                        break;
                    } else {
                        prompt.invalidInput();
                    }
                    file.saveBooks(book);
                    break;
                case 4:
                    book = file.loadBooks();
                    prompt.removeBookMenu();
                    userInput = input.nextInt();
                    input.nextLine();
                    if (userInput >= 1 && userInput <= book.title.size()) {
                        prompt.removeBookMenuChoices(book, userInput - 1);
                        confirmation = input.nextLine();
                        if (confirmation.equals("YES")) {
                            tempTitle = book.title.get(userInput - 1);
                            tempPrice = book.price.get(userInput - 1);
                            tempQuantity = book.quantity.get(userInput - 1);
                            book.aTitle.add(tempTitle);
                            book.aPrice.add(tempPrice);
                            book.aQuantity.add(tempQuantity);
                            book.title.remove(userInput - 1);
                            book.price.remove(userInput - 1);
                            book.quantity.remove(userInput - 1);
                            file.saveBooks(book);
                        } else {
                            prompt.operationFailed();
                        }
                    } else if (userInput == 0) {
                        //Exit napo to
                        break;
                    } else {
                        prompt.invalidInput();
                    }
                    break;
                case 5:
                    do {
                        book = file.loadBooks();
                        prompt.viewArchiveMenu(book);
                        userInput = input.nextInt();
                        input.nextLine();
                        switch (userInput) {
                            case 1:
                                if (book.aTitle.size() > 0) {
                                    System.out.print("  Enter the book number: ");
                                    userInput = input.nextInt();
                                    input.nextLine();
                                    if (userInput >= 1 && userInput <= book.aTitle.size()) {
                                        prompt.confirmationPrompt();
                                        confirmation = input.nextLine();
                                        if (confirmation.equals("YES")) {
                                            tempTitle = book.aTitle.get(userInput - 1);
                                            tempPrice = book.aPrice.get(userInput - 1);
                                            tempQuantity = book.aQuantity.get(userInput - 1);
                                            book.title.add(tempTitle);
                                            book.price.add(tempPrice);
                                            book.quantity.add(tempQuantity);
                                            book.aTitle.remove(userInput - 1);
                                            book.aPrice.remove(userInput - 1);
                                            book.aQuantity.remove(userInput - 1);
                                            file.saveBooks(book);
                                        } else if (userInput == 0) {
                                            //Exit napo to
                                            break;
                                        } else {
                                            prompt.operationFailed();
                                        }
                                    } else {
                                        prompt.invalidInput();
                                    }
                                } else {
                                    prompt.operationFailed();
                                }
                                break;
                            case 2:
                                if (book.aTitle.size() > 0) {
                                    prompt.confirmationPrompt();
                                    confirmation = input.nextLine();
                                    if (confirmation.equals("YES")) {
                                        book.aTitle.clear();
                                        book.aPrice.clear();
                                        book.aQuantity.clear();
                                        file.saveBooks(book);
                                    } else {
                                        prompt.operationFailed();
                                    }
                                } else {
                                    prompt.operationFailed();
                                }
                                break;
                            case 3:
                                //Exit napo to
                                break;
                            default:
                                prompt.invalidInput();
                        }
                    } while (userInput != 3);
                    break;
                case 6:
                    prompt.closing();
                    System.exit(0);
                    break;
                default:
                    prompt.invalidInput();
            }
        } while (true);
    }
}
