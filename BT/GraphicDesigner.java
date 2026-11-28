
public class GraphicDesigner extends Designer {
    private String DesignSoftware;

    public GraphicDesigner() {
    }

    public GraphicDesigner(int id, String name, String email,
                           String specialization, int experience,
                           String software) {
        super(id, name, email, specialization, experience);
        DesignSoftware = software;
    }

    public String getDesignSoftware() {
        return DesignSoftware;
    }

    public void setDesignSoftware(String software) {
        DesignSoftware = software;
    }

    public void CreateLogo() {
        System.out.println("Creating logo...");
    }

    public void EditImage() {
        System.out.println("Editing image...");
    }

    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Design Software: " + DesignSoftware);
    }
}
