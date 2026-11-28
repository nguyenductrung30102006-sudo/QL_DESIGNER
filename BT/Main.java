
public class Main {
    public static void main(String[] args) {

        // Graphic Designer
        GraphicDesigner graphic = new GraphicDesigner(
            1, "Nguyen Van A", "a@gmail.com",
            "Graphic Design", 3, "Photoshop"
        );

        // Web Designer
        WebDesigner web = new WebDesigner(
            2, "Tran Van B", "b@gmail.com",
            "Web Design", 5, "HTML/CSS"
        );

        // Product Designer
        ProductDesigner product = new ProductDesigner(
            3, "Le Van C", "c@gmail.com",
            "Product Design", 2, "Household Products"
        );

        // Display Graphic Designer
        System.out.println("=== GRAPHIC DESIGNER ===");
        graphic.DisplayInfo();
        System.out.println("Valid Experience: "
                + graphic.ValidateExperience());
        graphic.CreateLogo();
        graphic.EditImage();

        // Display Web Designer
        System.out.println("\n=== WEB DESIGNER ===");
        web.DisplayInfo();
        System.out.println("Valid Experience: "
                + web.ValidateExperience());
        web.DesignWebsite();
        web.CreateWebLayout();

        // Display Product Designer
        System.out.println("\n=== PRODUCT DESIGNER ===");
        product.DisplayInfo();
        System.out.println("Valid Experience: "
                + product.ValidateExperience());
        product.DesignProduct();
        product.CreateProductPrototype();
    }
}
