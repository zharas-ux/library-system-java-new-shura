package model;

public class Reader {
    private int id;
    private String name;
    private String phone;
    private int bookCount;

    public Reader(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.bookCount = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public int getBookCount() { return bookCount; }

    public void incrementBookCount() {
        this.bookCount++;
    }

    public void decrementBookCount() {
        if (this.bookCount > 0) this.bookCount--;
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %s | Тел: %s | Книг на руках: %d",
                id, name, phone, bookCount);
    }
}
