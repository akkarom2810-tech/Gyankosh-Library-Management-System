import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Library implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String DATA_FILE = "library.dat";

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<IssueRecord> history = new ArrayList<>();
    private int nextBookId = 1001;
    private int nextMemberId = 5001;

    private static Library instance;

    private Library() {}

    public static Library load() {
        if (instance != null) return instance;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            instance = (Library) ois.readObject();
        } catch (Exception e) {
            instance = new Library();
        }
        return instance;
    }

    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Book ops
    public Book addBook(String title, String author) {
        Book b = new Book(nextBookId++, title, author);
        books.add(b);
        return b;
    }

    public boolean updateBook(int id, String title, String author) {
        Book b = findBook(id);
        if (b == null) return false;
        b.setTitle(title);
        b.setAuthor(author);
        return true;
    }

    public boolean deleteBook(int id) {
        Book b = findBook(id);
        if (b == null) return false;
        if (b.isIssued()) return false;
        return books.remove(b);
    }

    public Book findBook(int id) {
        return books.stream().filter(x -> x.getBookId() == id).findFirst().orElse(null);
    }

    public List<Book> searchBooks(String q) {
        String t = q == null ? "" : q.trim().toLowerCase();
        return books.stream()
                .filter(b -> String.valueOf(b.getBookId()).contains(t) || b.getTitle().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }

    public List<Book> allBooks() { return new ArrayList<>(books); }

    // Member ops
    public Member addMember(String name, String contact) {
        Member m = new Member(nextMemberId++, name, contact);
        members.add(m);
        return m;
    }

    public boolean updateMember(int id, String name, String contact) {
        Member m = findMember(id);
        if (m == null) return false;
        m.setName(name);
        m.setContact(contact);
        return true;
    }

    public boolean deleteMember(int id) {
        Member m = findMember(id);
        if (m == null) return false;
        boolean hasIssued = history.stream().anyMatch(r -> r.getMemberId() == id && r.getReturnedAt() == null);
        if (hasIssued) return false;
        return members.remove(m);
    }

    public Member findMember(int id) {
        return members.stream().filter(x -> x.getMemberId() == id).findFirst().orElse(null);
    }

    public List<Member> allMembers() { return new ArrayList<>(members); }

    // Issue / Return
    public String issueBook(int bookId, int memberId) {
        Book b = findBook(bookId);
        if (b == null) return "Book not found";
        if (b.isIssued()) return "Book already issued";
        Member m = findMember(memberId);
        if (m == null) return "Member not found";

        b.setIssued(true);
        IssueRecord r = new IssueRecord(bookId, b.getTitle(), memberId, m.getName());
        history.add(r);
        return "Issued to " + m.getName();
    }

    public String returnBook(int bookId) {
        Book b = findBook(bookId);
        if (b == null) return "Book not found";
        if (!b.isIssued()) return "Book is not issued";

        b.setIssued(false);
        for (int i = history.size()-1; i >= 0; i--) {
            IssueRecord r = history.get(i);
            if (r.getBookId() == bookId && r.getReturnedAt() == null) {
                r.setReturnedNow();
                return "Returned (was with " + r.getMemberName() + ")";
            }
        }
        return "Returned (no matching issue record)";
    }

    public List<IssueRecord> getHistory() { return new ArrayList<>(history); }
}
