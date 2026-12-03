# QL_DESIGNER

# DESIGNER MANAGEMENT – OOP INHERITANCE PROJECT - TH1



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



# DESIGNER MANAGEMENT – TH2
## ABSTRACT CLASS, INTERFACE & EXCEPTION HANDLING

## 1. Tổng quan dự án

Dự án **Designer Management** được xây dựng bằng ngôn ngữ Java nhằm tìm hiểu và áp dụng các kỹ thuật lập trình hướng đối tượng (OOP).

Đây là phần tiếp theo của bài thực hành TH1. Trong phiên bản TH2, chương trình được cập nhật và mở rộng bằng ba kỹ thuật chính:

- **Abstract Class (Lớp trừu tượng):** Chuyển lớp cha `Designer` thành lớp trừu tượng.
- **Interface (Giao diện):** Xây dựng giao diện `IAction` để quy định các hành động mà đối tượng cần thực hiện.
- **Exception Handling (Xử lý ngoại lệ):** Bổ sung cơ chế phát hiện và xử lý lỗi trong các phương thức của lớp cha và lớp con.

Chương trình tiếp tục mô phỏng các nhóm nhà thiết kế gồm Graphic Designer, Web Designer và Product Designer.

## 2. Mục tiêu dự án

- Tìm hiểu và áp dụng lớp trừu tượng trong Java.
- Xây dựng giao diện `IAction`.
- Sử dụng từ khóa `implements` để cài đặt giao diện.
- Sử dụng tính kế thừa giữa lớp cha và các lớp con.
- Thực hành ghi đè phương thức (`Method Overriding`).
- Áp dụng xử lý ngoại lệ bằng `try-catch` và `throw`.
- Kiểm tra và xử lý các dữ liệu đầu vào không hợp lệ.
- Nâng cao khả năng tổ chức và quản lý chương trình theo mô hình OOP.

## 3. Cấu trúc lớp

Dự án bao gồm một giao diện, một lớp cha trừu tượng và ba lớp con.

### 3.1. Giao diện IAction

`IAction` là giao diện định nghĩa các hành động mà các đối tượng trong chương trình cần thực hiện.

Giao diện giúp thống nhất cách triển khai hành động giữa các lớp con.

### 3.2. Lớp trừu tượng Designer

`Designer` là lớp cha trừu tượng, cài đặt giao diện `IAction`.

**Các thuộc tính:**
- `DesignerID`: Mã nhà thiết kế.
- `Name`: Họ và tên.
- `Email`: Địa chỉ email.
- `Specialization`: Lĩnh vực chuyên môn.
- `ExperienceYear`: Số năm kinh nghiệm.

**Các phương thức chính:**
- Constructor khởi tạo đối tượng.
- Getter và Setter.
- `ValidateExperience()`: Kiểm tra số năm kinh nghiệm.
- `DisplayInfo()`: Hiển thị thông tin nhà thiết kế.
- Các phương thức có bổ sung xử lý ngoại lệ.

### 3.3. Lớp GraphicDesigner

Kế thừa từ lớp trừu tượng `Designer`, mô tả nhà thiết kế đồ họa.

**Thuộc tính:**
- `DesignSoftware`: Phần mềm thiết kế sử dụng.

**Phương thức:**
- `CreateLogo()`: Tạo logo.
- `EditImage()`: Chỉnh sửa hình ảnh.
- `performAction()`: Thực hiện hành động theo giao diện.
- `DisplayInfo()`: Hiển thị thông tin nhà thiết kế đồ họa.

### 3.4. Lớp WebDesigner

Kế thừa từ lớp trừu tượng `Designer`, mô tả nhà thiết kế website.

**Thuộc tính:**
- `ProgrammingLanguage`: Ngôn ngữ lập trình sử dụng.

**Phương thức:**
- `DesignWebsite()`: Thiết kế website.
- `CreateWebLayout()`: Tạo bố cục website.
- `performAction()`: Thực hiện hành động theo giao diện.
- `DisplayInfo()`: Hiển thị thông tin nhà thiết kế website.

### 3.5. Lớp ProductDesigner

Kế thừa từ lớp trừu tượng `Designer`, mô tả nhà thiết kế sản phẩm.

**Thuộc tính:**
- `ProductType`: Loại sản phẩm thiết kế.

**Phương thức:**
- `DesignProduct()`: Thiết kế sản phẩm.
- `CreateProductPrototype()`: Tạo mẫu thử sản phẩm.
- `performAction()`: Thực hiện hành động theo giao diện.
- `DisplayInfo()`: Hiển thị thông tin nhà thiết kế sản phẩm.

## 4. Các kỹ thuật OOP được áp dụng

### 4.1. Abstract Class

Sử dụng từ khóa `abstract` để chuyển lớp `Designer` thành lớp trừu tượng.

Lớp này chứa các thuộc tính và phương thức chung để các lớp con kế thừa và sử dụng lại.

### 4.2. Interface

Xây dựng giao diện `IAction` để quy định các hành động chung.

Lớp `Designer` cài đặt giao diện bằng từ khóa `implements`, các lớp con thực hiện hành động theo chuyên môn riêng.

### 4.3. Exception Handling

Sử dụng cơ chế xử lý ngoại lệ nhằm hạn chế lỗi khi chương trình hoạt động.

Các kỹ thuật được sử dụng:
- `try`: Thực hiện đoạn mã có khả năng phát sinh lỗi.
- `catch`: Bắt và xử lý ngoại lệ.
- `throw`: Chủ động phát sinh ngoại lệ khi dữ liệu không hợp lệ.
- `IllegalArgumentException`: Biểu diễn lỗi liên quan đến đối số không hợp lệ.

## 5. Công nghệ sử dụng

- Ngôn ngữ lập trình: Java.
- Mô hình lập trình: Object-Oriented Programming (OOP).
- Môi trường phát triển: Visual Studio Code hoặc các IDE hỗ trợ Java.
- Các kiến thức áp dụng:
  - Class và Object.
  - Encapsulation.
  - Inheritance.
  - Abstract Class.
  - Interface.
  - Method Overriding.
  - Exception Handling.

## 6. Cấu trúc mã nguồn

```text
Designer-Project/
│
├── IAction.java
├── Designer.java
├── GraphicDesigner.java
├── WebDesigner.java
├── ProductDesigner.java
└── Main.java
```

**Chức năng các file:**

- `IAction.java`: Khai báo giao diện và các hành động cần thực hiện.
- `Designer.java`: Định nghĩa lớp cha trừu tượng và các thông tin chung.
- `GraphicDesigner.java`: Định nghĩa lớp nhà thiết kế đồ họa.
- `WebDesigner.java`: Định nghĩa lớp nhà thiết kế website.
- `ProductDesigner.java`: Định nghĩa lớp nhà thiết kế sản phẩm.
- `Main.java`: Chứa hàm main để khởi tạo đối tượng và kiểm tra chương trình.

## 7. Kết quả mong đợi

Sau khi hoàn thành bài thực hành TH2, chương trình cần đáp ứng:

- Có giao diện `IAction`.
- Lớp `Designer` được chuyển thành lớp trừu tượng và cài đặt giao diện.
- Ba lớp con kế thừa lớp `Designer`.
- Các lớp con triển khai hành động theo giao diện.
- Các phương thức được bổ sung xử lý ngoại lệ.
- Chương trình có khả năng phát hiện và xử lý dữ liệu không hợp lệ.
- Các chức năng của ba nhóm nhà thiết kế hoạt động bình thường.

## 8. Kết luận

Thông qua bài thực hành TH2, dự án Designer Management được mở rộng từ những kiến thức kế thừa và đóng gói ở TH1 sang các kỹ thuật nâng cao hơn trong lập trình hướng đối tượng.

Việc sử dụng lớp trừu tượng, giao diện và xử lý ngoại lệ giúp chương trình có cấu trúc rõ ràng, dễ mở rộng, dễ quản lý và hạn chế lỗi trong quá trình thực thi.

Dự án giúp củng cố kiến thức Java OOP thông qua một ví dụ thực tế về quản lý các nhóm nhà thiết kế khác nhau.
