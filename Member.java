import java.io.Serializable;

public class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    private int memberId;
    private String name;
    private String contact;

    public Member(int memberId, String name, String contact) {
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getContact() { return contact; }

    public void setName(String name) { this.name = name; }
    public void setContact(String contact) { this.contact = contact; }

    @Override
    public String toString() {
        return memberId + " - " + name;
    }
}
