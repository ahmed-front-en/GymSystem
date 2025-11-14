import java.util.ArrayList;
import java.util.List;

public class Trainer {
    // Fields
    private int id;
    private String name;
    private String specialty;
    private List<GymClass> assignedClasses;

    // Constructor
    public Trainer(int id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.assignedClasses = new ArrayList<>();
    }

    // Methods
    public boolean assignClass(GymClass gymClass) {
        if (assignedClasses.contains(gymClass)) {
            System.out.println("Trainer is already assigned to this class.");
            return false;
        }

        assignedClasses.add(gymClass);
        System.out.println("Trainer " + name + " assigned to class: " + (gymClass != null ? gymClass.getName() : "Unknown Class"));
        return true;
    }

    public boolean removeClass(GymClass gymClass) {
        if (assignedClasses.remove(gymClass)) {
            System.out.println("Trainer " + name + " removed from class: " + (gymClass != null ? gymClass.getName() : "Unknown Class"));
            return true;
        }
        System.out.println("Class not found in trainer's assigned classes.");
        return false;
    }

    public List<String> getSchedule() {
        List<String> schedule = new ArrayList<>();
        for (GymClass gymClass : assignedClasses) {
            schedule.add("Class: " + gymClass.getName() + 
                       " | Date: " + gymClass.getScheduleDate() + 
                       " | Capacity: " + gymClass.getCurrentCapacity() + "/" + gymClass.getMaxCapacity());
        }
        return schedule;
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

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public List<GymClass> getAssignedClasses() {
        return new ArrayList<>(assignedClasses); // Return a copy to maintain encapsulation
    }

    public void setAssignedClasses(List<GymClass> assignedClasses) {
        this.assignedClasses = new ArrayList<>(assignedClasses); // Create a copy to maintain encapsulation
    }

    // toString method for easy printing of trainer details
    @Override
    public String toString() {
        return "Trainer [id=" + id + ", name=" + name + ", specialty=" + specialty + 
               ", assignedClassesCount=" + assignedClasses.size() + "]";
    }
}
