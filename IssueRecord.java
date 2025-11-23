import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IssueRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    private int bookId;
    private String bookTitle;
    private int memberId;
    private String memberName;
    private LocalDateTime issuedAt;
    private LocalDateTime returnedAt;

    public IssueRecord(int bookId, String bookTitle, int memberId, String memberName) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.memberId = memberId;
        this.memberName = memberName;
        this.issuedAt = LocalDateTime.now();
        this.returnedAt = null;
    }

    public int getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public int getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public LocalDateTime getReturnedAt() { return returnedAt; }

    public void setReturnedNow() { this.returnedAt = LocalDateTime.now(); }

    public String issuedAtStr() {
        return issuedAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public String returnedAtStr() {
        return returnedAt == null ? "-" : returnedAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
