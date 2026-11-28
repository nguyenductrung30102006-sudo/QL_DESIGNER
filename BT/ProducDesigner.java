
public class ProductDesigner extends Designer {
    private String ProductType;

    public ProductDesigner() {
    }

    public ProductDesigner(int id, String name, String email,
                           String specialization, int experience,
                           String productType) {
        super(id, name, email, specialization, experience);
        ProductType = productType;
    }

    public String getProductType() {
        return ProductType;
    }

    public void setProductType(String productType) {
        ProductType = productType;
    }

    public void DesignProduct() {
        System.out.println("Designing product...");
    }

    public void CreateProductPrototype() {
        System.out.println("Creating product prototype...");
    }

    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Product Type: " + ProductType);
    }
}
