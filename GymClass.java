
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GymClass {
    // Fields
    private int id;
    private String name;
    private Trainer trainer;
    private List<Member> members;
    private LocalDateTime scheduleDate;
    private int maxCapacity;

    // Constructor
    public GymClass(int id, String name, Trainer trainer, LocalDateTime scheduleDate, int maxCapacity) {
        this.id = id;
        this.name = name;
        this.trainer = trainer;
        this.members = new ArrayList<>();
        this.scheduleDate = scheduleDate;
        this.maxCapacity = maxCapacity;
    }

    // Methods
    public boolean addMember(Member member) {
        if (isFull()) {
            System.out.println("Cannot add member. Class is already full.");
            return false;
        }

        // Check if member is already registered
        if (members.contains(member)) {
            System.out.println("Member is already registered for this class.");
            return false;
        }

        members.add(member);
        System.out.println("Member " + member.getName() + " added to class " + name);
        return true;
    }

    public boolean removeMember(Member member) {
        if (members.remove(member)) {
            System.out.println("Member " + member.getName() + " removed from class " + name);
            return true;
        }
        System.out.println("Member not found in this class.");
        return false;
    }

    public boolean isFull() {
        return members.size() >= maxCapacity;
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

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members); // Return a copy to maintain encapsulation
    }

    public void setMembers(List<Member> members) {
        this.members = new ArrayList<>(members); // Create a copy to maintain encapsulation
    }

    public LocalDateTime getScheduleDate() {
        return scheduleDate;
    }

    public void setScheduleDate(LocalDateTime scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    // Additional method to get current capacity
    public int getCurrentCapacity() {
        return members.size();
    }

    // toString method for easy printing of gym class details
    @Override
    public String toString() {
        return "GymClass [id=" + id + ", name=" + name + ", trainer=" + (trainer != null ? trainer.getName() : "None") + 
               ", scheduleDate=" + scheduleDate + ", maxCapacity=" + maxCapacity + 
               ", currentCapacity=" + members.size() + "]";
    }
}
