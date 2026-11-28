# QL_DESIGNER

# DESIGNER MANAGEMENT – OOP INHERITANCE PROJECT

## 1. Tổng quan dự án

Dự án **Designer Management** được xây dựng bằng ngôn ngữ **Java**, nhằm minh họa cách áp dụng lập trình hướng đối tượng (OOP), đặc biệt là tính **kế thừa (Inheritance)**.

Chương trình mô hình hóa một nhà thiết kế tổng quát (Designer) và ba nhóm nhà thiết kế chuyên môn:

- Graphic Designer – Nhà thiết kế đồ họa.
- Web Designer – Nhà thiết kế website.
- Product Designer – Nhà thiết kế sản phẩm.

Mỗi lớp con kế thừa các thông tin và chức năng chung từ lớp cha `Designer`, đồng thời bổ sung thuộc tính và phương thức riêng phù hợp với chuyên môn.

## 2. Mục tiêu dự án

- Xây dựng một lớp cha và ít nhất hai lớp con.
- Sử dụng `extends` để thể hiện quan hệ kế thừa trong Java.
- Sử dụng constructor của lớp cha thông qua `super()`.
- Thực hành đóng gói bằng các thuộc tính `private`, getter và setter.
- Ghi đè phương thức (`@Override`) để tùy chỉnh cách hiển thị thông tin ở từng lớp con.
- Tạo đối tượng và kiểm tra hoạt động của các lớp trong hàm `main`.

## 3. Cấu trúc lớp

```text
                    Designer
                       |
          +------------+------------+
          |            |            |
   GraphicDesigner  WebDesigner  ProductDesigner
```

### 3.1. Lớp cha Designer

Lớp `Designer` lưu trữ những thông tin chung của một nhà thiết kế.

**Thuộc tính:**
- `DesignerID`: Mã nhà thiết kế.
- `Name`: Họ và tên.
- `Email`: Địa chỉ email.
- `Specialization`: Lĩnh vực chuyên môn.
- `ExperienceYear`: Số năm kinh nghiệm.

**Phương thức chính:**
- Constructor không tham số và constructor có tham số.
- Getter và setter cho các thuộc tính.
- `ValidateExperience()`: Kiểm tra số năm kinh nghiệm có hợp lệ hay không.
- `DisplayInfo()`: Hiển thị thông tin nhà thiết kế.

### 3.2. Lớp con GraphicDesigner

Kế thừa từ `Designer`, mô tả nhà thiết kế đồ họa.

**Thuộc tính bổ sung:**
- `DesignSoftware`: Phần mềm thiết kế sử dụng.

**Phương thức riêng:**
- `CreateLogo()`: Mô phỏng thao tác tạo logo.
- `EditImage()`: Mô phỏng thao tác chỉnh sửa hình ảnh.
- `DisplayInfo()`: Ghi đè phương thức của lớp cha để hiển thị thêm phần mềm thiết kế.

### 3.3. Lớp con WebDesigner

Kế thừa từ `Designer`, mô tả nhà thiết kế website.

**Thuộc tính bổ sung:**
- `ProgrammingLanguage`: Ngôn ngữ lập trình sử dụng.

**Phương thức riêng:**
- `DesignWebsite()`: Mô phỏng thao tác thiết kế website.
- `CreateWebLayout()`: Mô phỏng thao tác tạo bố cục website.
- `DisplayInfo()`: Ghi đè phương thức của lớp cha để hiển thị thêm ngôn ngữ lập trình.

### 3.4. Lớp con ProductDesigner

Kế thừa từ `Designer`, mô tả nhà thiết kế sản phẩm.

**Thuộc tính bổ sung:**
- `ProductType`: Loại sản phẩm thiết kế.

**Phương thức riêng:**
- `DesignProduct()`: Mô phỏng thao tác thiết kế sản phẩm.
- `CreateProductPrototype()`: Mô phỏng thao tác tạo mẫu thử sản phẩm.
- `DisplayInfo()`: Ghi đè phương thức của lớp cha để hiển thị thêm loại sản phẩm.

## 4. Công nghệ sử dụng

- Ngôn ngữ lập trình: Java.
- Mô hình lập trình: Lập trình hướng đối tượng (OOP).
- Kiến thức áp dụng:
  - Class và Object.
  - Encapsulation (Tính đóng gói).
  - Inheritance (Tính kế thừa).
  - Constructor.
  - Từ khóa `super`.
  - Method Overriding (Ghi đè phương thức).

## 5. Cấu trúc mã nguồn

```text
Designer-Project/
├── Designer.java
├── GraphicDesigner.java
├── WebDesigner.java
├── ProductDesigner.java
└── Main.java
```

- `Designer.java`: Định nghĩa lớp cha và các thông tin, chức năng chung.
- `GraphicDesigner.java`: Định nghĩa lớp nhà thiết kế đồ họa.
- `WebDesigner.java`: Định nghĩa lớp nhà thiết kế website.
- `ProductDesigner.java`: Định nghĩa lớp nhà thiết kế sản phẩm.
- `Main.java`: Chứa hàm `main`, khởi tạo đối tượng và chạy thử các chức năng.

## 6. Hướng dẫn chạy chương trình

**Yêu cầu:**

Máy tính đã cài đặt JDK và cấu hình Java.

**Bước 1: Biên dịch chương trình**

Mở Terminal tại thư mục chứa các tệp `.java`, sau đó chạy:

```bash
javac Designer.java GraphicDesigner.java WebDesigner.java ProductDesigner.java Main.java
```

**Bước 2: Chạy chương trình**

```bash
java Main
```

Có thể chạy trực tiếp bằng các IDE hỗ trợ Java như IntelliJ IDEA, Eclipse hoặc Visual Studio Code khi đã cài đặt bộ công cụ Java phù hợp.

## 7. Kết quả hoạt động

Trong `Main.java`, chương trình tạo ba đối tượng:

- Một đối tượng `GraphicDesigner` với phần mềm thiết kế là `Photoshop`.
- Một đối tượng `WebDesigner` với ngôn ngữ là `HTML/CSS`.
- Một đối tượng `ProductDesigner` với loại sản phẩm là `Household Products`.

Với mỗi đối tượng, chương trình thực hiện:

1. Hiển thị thông tin bằng `DisplayInfo()`.
2. Kiểm tra kinh nghiệm bằng `ValidateExperience()`.
3. Gọi các phương thức riêng tương ứng với từng chuyên môn.

Các thao tác như tạo logo, chỉnh sửa ảnh, thiết kế website và tạo mẫu sản phẩm được mô phỏng bằng thông báo trên màn hình Console.

## 8. Kết luận

Dự án minh họa quan hệ kế thừa giữa lớp cha `Designer` và ba lớp con. Việc kế thừa giúp các lớp con sử dụng lại thuộc tính, getter, setter và phương thức chung, đồng thời vẫn có thể mở rộng chức năng riêng.

Thông qua dự án, chúng ta có thể hiểu rõ hơn về các kiến thức lập trình hướng đối tượng cơ bản trong Java, đặc biệt là tính kế thừa và ghi đè phương thức.
