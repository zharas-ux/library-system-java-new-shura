package model;

public class BorrowRecord {
    private int bookId;
    private int readerId;
    private String borrowDate;
    private String returnDate;

    public BorrowRecord(int bookId, int readerId, String borrowDate) {
        this.bookId = bookId;
        this.readerId = readerId;
        this.borrowDate = borrowDate;
        this.returnDate = null;
    }

    public int getBookId() { return bookId; }
    public int getReaderId() { return readerId; }
    public String getBorrowDate() { return borrowDate; }
    public String getReturnDate() { return returnDate; }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    @Override
    public String toString() {
        return String.format(
                "Книга ID: %d | Читатель ID: %d | Выдана: %s | Возврат: %s",
                bookId, readerId, borrowDate,
                returnDate != null ? returnDate : "не возвращена"
        );
    }
}
