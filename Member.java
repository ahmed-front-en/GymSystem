import java.time.LocalDate;

public class Member {
    // Fields
    private int id;
    private String name;
    private String phone;
    private String membershipType;
    private String membershipStatus;
    private LocalDate membershipEndDate;

    // Constructor
    public Member(int id, String name, String phone, String membershipType,
                 String membershipStatus, LocalDate membershipEndDate) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.membershipType = membershipType;
        this.membershipStatus = membershipStatus;
        this.membershipEndDate = membershipEndDate;
    }

    // Methods
    public void renewMembership(LocalDate newEndDate) {
        this.membershipEndDate = newEndDate;
        if (this.membershipStatus.equalsIgnoreCase("expired")) {
            this.membershipStatus = "active";
        }
        System.out.println("Membership renewed for " + this.name + ". New end date: " + newEndDate);
    }

    public void updateDetails(String name, String phone, String membershipType) {
        this.name = name;
        this.phone = phone;
        this.membershipType = membershipType;
        System.out.println("Member details updated for ID: " + this.id);
    }

    public boolean isMembershipActive() {
        if (this.membershipStatus.equalsIgnoreCase("active")) {
            return true;
        }
        return false;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public String getMembershipStatus() {
        return membershipStatus;
    }

    public void setMembershipStatus(String membershipStatus) {
        this.membershipStatus = membershipStatus;
    }

    public LocalDate getMembershipEndDate() {
        return membershipEndDate;
    }

    public void setMembershipEndDate(LocalDate membershipEndDate) {
        this.membershipEndDate = membershipEndDate;
    }

    // toString method for easy printing of member details
    @Override
    public String toString() {
        return "Member [id=" + id + ", name=" + name + ", phone=" + phone +
               ", membershipType=" + membershipType + ", membershipStatus=" +
               membershipStatus + ", membershipEndDate=" + membershipEndDate + "]";
    }
}