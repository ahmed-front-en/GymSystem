
public class Equipment {
    // Fields
    private int id;
    private String name;
    private String status;
    private GymClass assignedClass;

    // Constructor
    public Equipment(int id, String name) {
        this.id = id;
        this.name = name;
        this.status = "Available"; // Default status when creating equipment
        this.assignedClass = null; // Not assigned to any class by default
    }

    // Methods
    public void markAsUnderMaintenance() {
        this.status = "Under Maintenance";
        // If equipment is under maintenance, it should not be assigned to any class
        this.assignedClass = null;
        System.out.println("Equipment " + name + " (ID: " + id + ") marked as under maintenance.");
    }

    public void markAsAvailable() {
        this.status = "Available";
        System.out.println("Equipment " + name + " (ID: " + id + ") marked as available.");
    }

    // Method to assign equipment to a class
    public void assignToClass(GymClass gymClass) {
        if (status.equals("Available")) {
            this.assignedClass = gymClass;
            System.out.println("Equipment " + name + " assigned to class: " + (gymClass != null ? gymClass.getName() : "Unknown Class"));
        } else {
            System.out.println("Cannot assign equipment. Status is: " + status);
        }
    }

    // Method to remove assignment from a class
    public void removeFromClass() {
        if (assignedClass != null) {
            System.out.println("Equipment " + name + " removed from class: " + assignedClass.getName());
            this.assignedClass = null;
        } else {
            System.out.println("Equipment is not assigned to any class.");
        }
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public GymClass getAssignedClass() {
        return assignedClass;
    }

    public void setAssignedClass(GymClass assignedClass) {
        this.assignedClass = assignedClass;
    }

    // toString method for easy printing of equipment details
    @Override
    public String toString() {
        return "Equipment [id=" + id + ", name=" + name + ", status=" + status + 
               ", assignedClass=" + (assignedClass != null ? assignedClass.getName() : "None") + "]";
    }
}
