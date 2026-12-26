# StudySnap AI (SmartOCRScanner / VLSC_MobileAI_Nhom1)

## 📝 Mô tả ứng dụng
**StudySnap AI** là ứng dụng Android hỗ trợ học tập thông minh áp dụng kiến trúc **Hybrid AI**:
1. **On-device (ML Kit OCR)**: Sử dụng CameraX và Google ML Kit Text Recognition (Latin bundled `16.0.1`) để nhận dạng và trích xuất chữ viết/văn bản từ ảnh chụp trực tiếp trên thiết bị (không cần mạng, bảo mật và tốc độ cao).
2. **Cloud AI (Gemini API)**: Gửi chuỗi văn bản đã trích xuất (chặn chuỗi rỗng) lên Gemini API để phân tích, tóm tắt và giải thích nội dung học tập, tối ưu số lượng token và giảm độ trễ.
3. **Lưu trữ cục bộ (Room Database)**: Lưu lịch sử các lượt quét và phân tích AI vào cơ sở dữ liệu Room theo chuẩn kiến trúc MVVM.

## 🛠️ Công nghệ & Thư viện sử dụng
- **Ngôn ngữ**: Kotlin
- **Kiến trúc**: MVVM (Model - View - ViewModel) + Clean Architecture pattern (Data, Repository, ViewModel, View)
- **Cơ sở dữ liệu**: Room Database (KSP) + Coroutines & Flow / LiveData
- **AI & OCR**: 
  - Google Generative AI (Gemini `1.5-flash` SDK)
  - Google ML Kit Text Recognition Latin bundled (`16.0.1`)
- **Camera**: AndroidX CameraX (Core, Camera2, Lifecycle, View)
- **Giao diện**: Material Design 3, ViewBinding, ConstraintLayout, CardView

## ⚙️ Hướng dẫn cài đặt & Chạy dự án

1. **Clone repository**:
   ```bash
   git clone <URL_REPO_CUA_BAN>
   cd VLSC_MobileAI_Nhom1
   ```

2. **Cấu hình `local.properties`**:
   - Nhân bản file `local.properties.example` thành file `local.properties` ở thư mục gốc của dự án.
   - Lấy **Gemini API Key** miễn phí tại [Google AI Studio](https://aistudio.google.com/app/apikey).
   - Thêm dòng cấu hình API Key vào file `local.properties`:
     ```properties
     GEMINI_API_KEY=AIzaSyYourActualGeminiApiKeyHere
     ```
   > ⚠️ **Lưu ý**: File `local.properties` đã được liệt kê trong `.gitignore` để tránh bị commit API key lên GitHub.

3. **Build & Run**:
   - Mở dự án bằng **Android Studio (2024.1 trở lên)**.
   - Chờ Gradle Sync hoàn tất.
   - Chọn thiết bị/máy ảo Android (API >= 24) và nhấn **Run (`Shift + F10`)**.

## 👥 Danh sách thành viên nhóm

| STT | Họ và tên | MSSV | Vai trò |
| :---: | :--- | :---: | :--- |
| 1 | Lê Nguyễn Đăng Khoa | 2500112301 | Vertical Slicing & Lead |
| 2 | (Thành viên 2) | (MSSV) | (Vai trò) |
| 3 | (Thành viên 3) | (MSSV) | (Vai trò) |

---
*Đồ án thuộc môn học Mobile & AI Application Development - Nhóm 1.*
