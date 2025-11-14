
import java.util.ArrayList;
import java.util.List;

public class GymManagement {
    // Fields
    private List<Member> members;
    private List<Trainer> trainers;
    private List<GymClass> classes;
    private List<Payment> payments;
    private List<Equipment> equipments;

    // Constructor
    public GymManagement() {
        this.members = new ArrayList<>();
        this.trainers = new ArrayList<>();
        this.classes = new ArrayList<>();
        this.payments = new ArrayList<>();
        this.equipments = new ArrayList<>();
    }

    // Methods
    public boolean addMember(Member member) {
        if (members.contains(member)) {
            System.out.println("Member with ID " + member.getId() + " already exists.");
            return false;
        }
        members.add(member);
        System.out.println("Member " + (member != null ? member.getName() : "Unknown") + " added successfully.");
        return true;
    }

    public boolean removeMember(Member member) {
        if (members.remove(member)) {
            // Remove any payments associated with this member
            payments.removeIf(p -> p.getMember().equals(member));
            System.out.println("Member " + (member != null ? member.getName() : "Unknown") + " removed successfully.");
            return true;
        }
        System.out.println("Member not found.");
        return false;
    }

    public boolean addTrainer(Trainer trainer) {
        if (trainers.contains(trainer)) {
            System.out.println("Trainer with ID " + trainer.getId() + " already exists.");
            return false;
        }
        trainers.add(trainer);
        System.out.println("Trainer " + (trainer != null ? trainer.getName() : "Unknown") + " added successfully.");
        return true;
    }

    public boolean addClass(GymClass gymClass) {
        if (classes.contains(gymClass)) {
            System.out.println("Class with ID " + gymClass.getId() + " already exists.");
            return false;
        }
        classes.add(gymClass);
        System.out.println("Class " + (gymClass != null ? gymClass.getName() : "Unknown") + " added successfully.");
        return true;
    }

    public boolean addPayment(Payment payment) {
        if (payments.contains(payment)) {
            System.out.println("Payment with ID " + payment.getId() + " already exists.");
            return false;
        }
        payments.add(payment);
        System.out.println("Payment of " + payment.getAmount() + " for member " + 
                          (payment.getMember() != null ? payment.getMember().getName() : "Unknown Member") + " added successfully.");
        return true;
    }

    public boolean addEquipment(Equipment equipment) {
        if (equipments.contains(equipment)) {
            System.out.println("Equipment with ID " + equipment.getId() + " already exists.");
            return false;
        }
        equipments.add(equipment);
        System.out.println("Equipment " + equipment.getName() + " added successfully.");
        return true;
    }

    public void generateReport() {
        System.out.println("===== GYM MANAGEMENT REPORT =====");

        // Members report
        System.out.println("--- MEMBERS (" + members.size() + ") ---");
        for (Member member : members) {
            System.out.println("ID: " + member.getId() + ", Name: " + member.getName() + 
                             ", Membership: " + member.getMembershipType() + 
                             ", Status: " + member.getMembershipStatus());
        }

        // Trainers report
        System.out.println("--- TRAINERS (" + trainers.size() + ") ---");
        for (Trainer trainer : trainers) {
            System.out.println("ID: " + trainer.getId() + ", Name: " + trainer.getName() + 
                             ", Specialty: " + trainer.getSpecialty() + 
                             ", Classes: " + trainer.getAssignedClasses().size());
        }

        // Classes report
        System.out.println("--- CLASSES (" + classes.size() + ") ---");
        for (GymClass gymClass : classes) {
            System.out.println("ID: " + gymClass.getId() + ", Name: " + gymClass.getName() + 
                             ", Trainer: " + gymClass.getTrainer().getName() + 
                             ", Capacity: " + gymClass.getCurrentCapacity() + "/" + gymClass.getMaxCapacity());
        }

        // Payments report
        System.out.println("--- PAYMENTS (" + payments.size() + ") ---");
        int totalPaid = 0;
        int totalPending = 0;
        double totalAmount = 0;

        for (Payment payment : payments) {
            totalAmount += payment.getAmount();
            if (payment.isPaid()) {
                totalPaid++;
            } else {
                totalPending++;
            }
        }

        System.out.println("Total Payments: " + payments.size());
        System.out.println("Paid: " + totalPaid);
        System.out.println("Pending: " + totalPending);
        System.out.println("Total Amount: " + totalAmount);

        // Equipment report
        System.out.println("--- EQUIPMENT (" + equipments.size() + ") ---");
        int available = 0;
        int maintenance = 0;

        for (Equipment equipment : equipments) {
            if (equipment.getStatus().equals("Available")) {
                available++;
            } else if (equipment.getStatus().equals("Under Maintenance")) {
                maintenance++;
            }
            System.out.println("ID: " + equipment.getId() + ", Name: " + equipment.getName() + 
                             ", Status: " + equipment.getStatus());
        }

        System.out.println("Available: " + available);
        System.out.println("Under Maintenance: " + maintenance);

        System.out.println("===== END REPORT =====");
    }

    // Getters
    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public List<Trainer> getTrainers() {
        return new ArrayList<>(trainers);
    }

    public List<GymClass> getClasses() {
        return new ArrayList<>(classes);
    }

    public List<Payment> getPayments() {
        return new ArrayList<>(payments);
    }

    public List<Equipment> getEquipments() {
        return new ArrayList<>(equipments);
    }
}
