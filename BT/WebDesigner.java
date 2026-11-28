
public class WebDesigner extends Designer {
    private String ProgrammingLanguage;

    public WebDesigner() {
    }

    public WebDesigner(int id, String name, String email,
                       String specialization, int experience,
                       String language) {
        super(id, name, email, specialization, experience);
        ProgrammingLanguage = language;
    }

    public String getProgrammingLanguage() {
        return ProgrammingLanguage;
    }

    public void setProgrammingLanguage(String language) {
        ProgrammingLanguage = language;
    }

    public void DesignWebsite() {
        System.out.println("Designing website...");
    }

    public void CreateWebLayout() {
        System.out.println("Creating web layout...");
    }

    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Programming Language: " + ProgrammingLanguage);
    }
}

