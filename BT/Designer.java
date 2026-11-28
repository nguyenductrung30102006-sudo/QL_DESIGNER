
public class Designer {
    private int DesignerID;
    private String Name;
    private String Email;
    private String Specialization;
    private int ExperienceYear;

    // Default Constructor
    public Designer() {
    }

    // Parameterized Constructor
    public Designer(int id, String name, String email,
                    String specialization, int experience) {
        DesignerID = id;
        Name = name;
        Email = email;
        Specialization = specialization;
        ExperienceYear = experience;
    }

    // Getter and Setter
    public int getDesignerID() {
        return DesignerID;
    }

    public void setDesignerID(int id) {
        DesignerID = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public void setSpecialization(String specialization) {
        Specialization = specialization;
    }

    public int getExperienceYear() {
        return ExperienceYear;
    }

    public void setExperienceYear(int year) {
        ExperienceYear = year;
    }

    // Validate Experience
    public boolean ValidateExperience() {
        return ExperienceYear >= 0;
    }

    // Display Information
    public void DisplayInfo() {
        System.out.println("Designer ID: " + DesignerID);
        System.out.println("Name: " + Name);
        System.out.println("Email: " + Email);
        System.out.println("Specialization: " + Specialization);
        System.out.println("Experience Year: " + ExperienceYear);
    }
}
