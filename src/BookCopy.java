public class BookCopy {
    private String title;
    private boolean borrowed;

    public BookCopy(String title) {
        this.title = title;
        this.borrowed = false;
    }

    public boolean borrow() {
        if (borrowed) {
            return false;
        }

        borrowed = true;
        return true;
    }

    public boolean returnBook() {
        if (!borrowed) {
            return false;
        }
        borrowed = false;
        return true;
    }

    public boolean isBorrowed() {
        return borrowed;
    }
}
