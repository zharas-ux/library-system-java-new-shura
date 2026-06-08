package main;

import model.Book;
import model.Reader;
import service.LibraryService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": addBook(service, scanner); break;
                case "2": addReader(service, scanner); break;
                case "3": borrowBook(service, scanner); break;
                case "4": returnBook(service, scanner); break;
                case "5": getReaderBooks(service, scanner); break;
                case "6":
                    System.out.print("Введите название или автора: ");
                    service.searchBook(scanner.nextLine().trim());
                    break;
                case "7": service.getAvailableBooks(); break;
                case "8": service.getTopReaders(); break;
                case "9": service.getReadersWithBooks(); break;
                case "10": service.getAllHistory(); break;
                case "11": service.getAllBooks(); break;
                case "12": service.getAllReaders(); break;
                case "0":
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный пункт меню.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n========== БИБЛИОТЕКА ==========");
        System.out.println("1.  Добавить книгу");
        System.out.println("2.  Добавить читателя");
        System.out.println("3.  Выдать книгу");
        System.out.println("4.  Принять возврат");
        System.out.println("5.  Книги у читателя");
        System.out.println("6.  Найти книгу");
        System.out.println("7.  Все свободные книги");
        System.out.println("8.  Топ-3 читателя");
        System.out.println("9.  Читатели с книгами");
        System.out.println("10. История выдач");
        System.out.println("11. Все книги");
        System.out.println("12. Все читатели");
        System.out.println("0.  Выход");
        System.out.print("Выберите пункт: ");
    }

    private static void addBook(LibraryService service, Scanner scanner) {
        try {
            System.out.print("ID книги: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Название: ");
            String title = scanner.nextLine().trim();
            System.out.print("Автор: ");
            String author = scanner.nextLine().trim();
            System.out.print("Год: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            if (title.isEmpty() || author.isEmpty()) {
                System.out.println("Название и автор не могут быть пустыми.");
                return;
            }
            service.addBook(new Book(id, title, author, year));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID и год должны быть числами.");
        }
    }

    private static void addReader(LibraryService service, Scanner scanner) {
        try {
            System.out.print("ID читателя: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Имя: ");
            String name = scanner.nextLine().trim();
            System.out.print("Телефон: ");
            String phone = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Имя не может быть пустым.");
                return;
            }
            service.addReader(new Reader(id, name, phone));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private static void borrowBook(LibraryService service, Scanner scanner) {
        try {
            System.out.print("ID читателя: ");
            int rId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("ID книги: ");
            int bId = Integer.parseInt(scanner.nextLine().trim());
            service.borrowBook(rId, bId);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите числовые значения.");
        }
    }

    private static void returnBook(LibraryService service, Scanner scanner) {
        try {
            System.out.print("ID читателя: ");
            int rId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("ID книги: ");
            int bId = Integer.parseInt(scanner.nextLine().trim());
            service.returnBook(rId, bId);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите числовые значения.");
        }
    }

    private static void getReaderBooks(LibraryService service, Scanner scanner) {
        try {
            System.out.print("ID читателя: ");
            int rId = Integer.parseInt(scanner.nextLine().trim());
            service.getReaderBooks(rId);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите числовое значение.");
        }
    }
}