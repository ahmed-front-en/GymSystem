import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("     GYM MANAGEMENT SYSTEM");
        System.out.println("============================================\n");
        
        // Initialize the gym management system
        GymManagement gym = new GymManagement();
        
        // PROBLEM 1: Managing Multiple Members with their information
        System.out.println("PROBLEM 1: Tracking Member Data");
        System.out.println("   - Need to store: name, phone, membership type, status, end date");
        System.out.println("   - Must identify active vs expired memberships\n");
        
        System.out.println("SOLUTION: Create Member objects with proper data structure");
        
        Member member1 = new Member(1, "Ahmed Mohamed", "01012345678", "Monthly", "Active", LocalDate.now().plusMonths(1));
        Member member2 = new Member(2, "Fatima Ali", "01087654321", "Yearly", "Active", LocalDate.now().plusMonths(11));
        Member member3 = new Member(3, "Sara Khalid", "01011223344", "Monthly", "Expired", LocalDate.now().minusDays(5));
        
        gym.addMember(member1);
        gym.addMember(member2);
        gym.addMember(member3);
        
        System.out.println("   Added 3 members with all their information stored properly");
        System.out.println("   Member1 Status: " + member1.getMembershipStatus());
        System.out.println("   Member3 Status: " + member3.getMembershipStatus() + "\n");
        
        // PROBLEM 2: Managing Trainers and assigning them to classes
        System.out.println("PROBLEM 2: Organize Trainers and Their Schedules");
        System.out.println("   - Must track trainer specialties");
        System.out.println("   - Need to know which trainer is assigned to which class\n");
        
        System.out.println("SOLUTION: Create Trainer objects and assign them to classes");
        
        Trainer trainer1 = new Trainer(101, "Ahmed Athlete", "Strength Training");
        Trainer trainer2 = new Trainer(102, "Layla Fitness", "Yoga & Flexibility");
        
        gym.addTrainer(trainer1);
        gym.addTrainer(trainer2);
        
        System.out.println("   Trainer1: " + trainer1.getName() + " - Specialty: " + trainer1.getSpecialty());
        System.out.println("   Trainer2: " + trainer2.getName() + " - Specialty: " + trainer2.getSpecialty() + "\n");
        
        // PROBLEM 3: Managing Gym Classes with capacity control
        System.out.println("PROBLEM 3: Manage Classes with Capacity Limits");
        System.out.println("   - Classes can get overcrowded");
        System.out.println("   - Need to track available slots and prevent overflow\n");
        
        System.out.println("SOLUTION: Create GymClass with maxCapacity and addMember validation");
        
        GymClass class1 = new GymClass(201, "Weight Lifting", trainer1, LocalDateTime.now().plusDays(1), 20);
        GymClass class2 = new GymClass(202, "Morning Yoga", trainer2, LocalDateTime.now().plusDays(2), 15);
        
        gym.addClass(class1);
        gym.addClass(class2);
        
        // Add members to classes
        class1.addMember(member1);
        class1.addMember(member2);
        class2.addMember(member3);
        
        trainer1.assignClass(class1);
        trainer2.assignClass(class2);
        
        System.out.println("   Class1: " + class1.getName() + " - Current: " + class1.getCurrentCapacity() + "/" + class1.getMaxCapacity() + " members");
        System.out.println("   Class2: " + class2.getName() + " - Current: " + class2.getCurrentCapacity() + "/" + class2.getMaxCapacity() + " members\n");
        
        // PROBLEM 4: Managing Equipment and their maintenance status
        System.out.println("PROBLEM 4: Track Equipment Status and Maintenance");
        System.out.println("   - Equipment needs maintenance");
        System.out.println("   - Must track which equipment is available and which is under maintenance\n");
        
        System.out.println("SOLUTION: Create Equipment with status management methods");
        
        Equipment eq1 = new Equipment(301, "Treadmill");
        Equipment eq2 = new Equipment(302, "Dumbbells Set");
        Equipment eq3 = new Equipment(303, "Yoga Mats");
        
        gym.addEquipment(eq1);
        gym.addEquipment(eq2);
        gym.addEquipment(eq3);
        
        eq1.assignToClass(class1);
        eq3.assignToClass(class2);
        eq2.markAsUnderMaintenance();
        
        System.out.println("   Equipment1 Status: " + eq1.getStatus() + " - Assigned to: " + eq1.getAssignedClass().getName());
        System.out.println("   Equipment2 Status: " + eq2.getStatus());
        System.out.println("   Equipment3 Status: " + eq3.getStatus() + " - Assigned to: " + eq3.getAssignedClass().getName() + "\n");
        
        // PROBLEM 5: Managing Payments and tracking overdue payments
        System.out.println("PROBLEM 5: Track Payments and Identify Overdue Bills");
        System.out.println("   - Need to know who paid and who hasn't");
        System.out.println("   - Must identify overdue payments\n");
        
        System.out.println("SOLUTION: Create Payment objects with isOverdue() and markAsPaid() methods");
        
        Payment payment1 = new Payment(401, member1, 100.0, LocalDate.now().minusDays(5));
        Payment payment2 = new Payment(402, member2, 150.0, LocalDate.now().plusDays(10));
        Payment payment3 = new Payment(403, member3, 100.0, LocalDate.now().minusDays(15));
        
        gym.addPayment(payment1);
        gym.addPayment(payment2);
        gym.addPayment(payment3);
        
        payment1.markAsPaid();
        
        System.out.println("   Payment1 - Member: " + payment1.getMember().getName() + " - Status: " + (payment1.isPaid() ? "PAID" : "PENDING"));
        System.out.println("   Payment2 - Member: " + payment2.getMember().getName() + " - Overdue: " + payment2.isOverdue());
        System.out.println("   Payment3 - Member: " + payment3.getMember().getName() + " - Overdue: " + payment3.isOverdue() + "\n");
        
        // PROBLEM 6: Renewing expired memberships
        System.out.println("PROBLEM 6: Renew Expired Memberships Automatically");
        System.out.println("   - Identify members with expired memberships");
        System.out.println("   - Easily renew them with updated dates\n");
        
        System.out.println("SOLUTION: Use isMembershipActive() and renewMembership() methods");
        
        System.out.println("   Before Renewal:");
        System.out.println("   Member3 Status: " + member3.getMembershipStatus() + " - Active: " + member3.isMembershipActive());
        
        if (!member3.isMembershipActive()) {
            member3.renewMembership(LocalDate.now().plusMonths(1));
        }
        
        System.out.println("   After Renewal:");
        System.out.println("   Member3 Status: " + member3.getMembershipStatus() + " - Active: " + member3.isMembershipActive() + "\n");
        
        // Generate comprehensive report showing all data organized
        System.out.println("\n============================================");
        System.out.println("     COMPREHENSIVE GYM REPORT");
        System.out.println("============================================\n");
        gym.generateReport();
    }
}
