package service;

import model.Book;
import model.BorrowRecord;
import model.Reader;

import java.time.LocalDate;
import java.util.*;

public class LibraryService {

    private static final int MAX_BOOKS_PER_READER = 3;

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Reader> readers = new ArrayList<>();
    private ArrayList<BorrowRecord> records = new ArrayList<>();
    private HashMap<Integer, Book> bookMap = new HashMap<>();
    private HashMap<Integer, Reader> readerMap = new HashMap<>();

    public void addBook(Book book) {
        if (bookMap.containsKey(book.getId())) {
            System.out.println("Книга с ID " + book.getId() + " уже существует.");
            return;
        }
        books.add(book);
        bookMap.put(book.getId(), book);
        System.out.println("Книга добавлена: " + book.getTitle());
    }

    public void addReader(Reader reader) {
        if (readerMap.containsKey(reader.getId())) {
            System.out.println("Читатель с ID " + reader.getId() + " уже существует.");
            return;
        }
        readers.add(reader);
        readerMap.put(reader.getId(), reader);
        System.out.println("Читатель добавлен: " + reader.getName());
    }

    public void borrowBook(int readerId, int bookId) {
        if (!bookMap.containsKey(bookId)) {
            System.out.println("Книга с ID " + bookId + " не найдена.");
            return;
        }
        if (!readerMap.containsKey(readerId)) {
            System.out.println("Читатель с ID " + readerId + " не найден.");
            return;
        }

        Book book = bookMap.get(bookId);
        Reader reader = readerMap.get(readerId);

        if (!book.isAvailable()) {
            System.out.println("Книга уже выдана другому читателю.");
            return;
        }
        if (reader.getBookCount() >= MAX_BOOKS_PER_READER) {
            System.out.println("У читателя максимальное количество книг (" + MAX_BOOKS_PER_READER + ").");
            return;
        }

        book.setAvailable(false);
        reader.incrementBookCount();
        records.add(new BorrowRecord(bookId, readerId, LocalDate.now().toString()));
        System.out.println("Книга \"" + book.getTitle() + "\" выдана читателю "
                + reader.getName() + " — " + LocalDate.now());
    }

    public void returnBook(int readerId, int bookId) {
        if (!bookMap.containsKey(bookId)) {
            System.out.println("Книга с ID " + bookId + " не найдена.");
            return;
        }
        if (!readerMap.containsKey(readerId)) {
            System.out.println("Читатель с ID " + readerId + " не найден.");
            return;
        }

        for (BorrowRecord record : records) {
            if (record.getBookId() == bookId
                    && record.getReaderId() == readerId
                    && record.isActive()) {
                record.setReturnDate(LocalDate.now().toString());
                bookMap.get(bookId).setAvailable(true);
                readerMap.get(readerId).decrementBookCount();
                System.out.println("Книга \"" + bookMap.get(bookId).getTitle()
                        + "\" возвращена — " + LocalDate.now());
                return;
            }
        }
        System.out.println("Запись о выдаче не найдена.");
    }

    public void getReaderBooks(int readerId) {
        if (!readerMap.containsKey(readerId)) {
            System.out.println("Читатель не найден.");
            return;
        }
        Reader reader = readerMap.get(readerId);
        System.out.println("Книги у читателя " + reader.getName() + ":");
        boolean found = false;
        for (BorrowRecord record : records) {
            if (record.getReaderId() == readerId && record.isActive()) {
                System.out.println("  " + bookMap.get(record.getBookId()));
                found = true;
            }
        }
        if (!found) System.out.println("  Нет книг на руках.");
    }

    public void searchBook(String query) {
        if (query == null || query.isEmpty()) {
            System.out.println("Введите поисковый запрос.");
            return;
        }
        System.out.println("Результаты поиска по запросу \"" + query + "\":");
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                    book.getAuthor().toLowerCase().contains(query.toLowerCase())) {
                System.out.println("  " + book);
                found = true;
            }
        }
        if (!found) System.out.println("  Ничего не найдено.");
    }

    public void getAvailableBooks() {
        System.out.println("Свободные книги:");
        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println("  " + book);
                found = true;
            }
        }
        if (!found) System.out.println("  Все книги выданы.");
    }

    public void getTopReaders() {
        if (records.isEmpty()) {
            System.out.println("Нет данных о выдачах.");
            return;
        }
        HashMap<Integer, Integer> counts = new HashMap<>();
        for (BorrowRecord record : records) {
            counts.put(record.getReaderId(),
                    counts.getOrDefault(record.getReaderId(), 0) + 1);
        }
        System.out.println("Топ-3 читателя по количеству взятых книг:");
        int[] place = {1};
        counts.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(3)
                .forEach(e -> {
                    Reader r = readerMap.get(e.getKey());
                    System.out.println("  " + place[0]++ + ". " + r.getName()
                            + " — " + e.getValue() + " книг(и)");
                });
    }

    public void getReadersWithBooks() {
        System.out.println("Читатели с книгами на руках:");
        Set<Integer> ids = new HashSet<>();
        for (BorrowRecord record : records) {
            if (record.isActive()) ids.add(record.getReaderId());
        }
        if (ids.isEmpty()) {
            System.out.println("  Нет читателей с книгами.");
            return;
        }
        for (int id : ids) System.out.println("  " + readerMap.get(id));
    }

    public void getAllHistory() {
        if (records.isEmpty()) {
            System.out.println("История выдач пуста.");
            return;
        }
        System.out.println("История всех выдач:");
        for (BorrowRecord record : records) {
            Book book = bookMap.get(record.getBookId());
            Reader reader = readerMap.get(record.getReaderId());
            System.out.println("  " + reader.getName() + " — \""
                    + book.getTitle() + "\" | Выдана: " + record.getBorrowDate()
                    + " | Возврат: " + (record.getReturnDate() != null
                    ? record.getReturnDate() : "не возвращена"));
        }
    }

    public void getAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Список книг пуст.");
            return;
        }
        System.out.println("Все книги в библиотеке (" + books.size() + "):");
        for (Book book : books) {
            System.out.println("  " + book);
        }
    }

    public void getAllReaders() {
        if (readers.isEmpty()) {
            System.out.println("Список читателей пуст.");
            return;
        }
        System.out.println("Все читатели (" + readers.size() + "):");
        for (Reader reader : readers) {
            System.out.println("  " + reader);
        }
    }
}
