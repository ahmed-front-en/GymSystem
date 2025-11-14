
import java.time.LocalDate;

public class Payment {
    // Fields
    private int id;
    private Member member;
    private double amount;
    private LocalDate paymentDate;
    private boolean isPaid;

    // Constructor
    public Payment(int id, Member member, double amount, LocalDate paymentDate) {
        this.id = id;
        this.member = member;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.isPaid = false; // Default value when creating a payment
    }

    // Methods
    public void markAsPaid() {
        this.isPaid = true;
        System.out.println("Payment ID " + id + " marked as paid.");
    }

    public boolean isOverdue() {
        LocalDate today = LocalDate.now();
        // A payment is overdue if the payment date has passed and it's not marked as paid
        return paymentDate.isBefore(today) && !isPaid;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    // toString method for easy printing of payment details
    @Override
    public String toString() {
        return "Payment [id=" + id + ", member=" + (member != null ? member.getName() : "Unknown Member") + ", amount=" + amount + 
               ", paymentDate=" + paymentDate + ", isPaid=" + isPaid + 
               (isOverdue() ? ", Status: OVERDUE" : ", Status: " + (isPaid ? "PAID" : "PENDING")) + "]";
    }
}
