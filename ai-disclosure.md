# AI Disclosure / Ghi nhận công cụ AI hỗ trợ

Dự án **StudySnap AI** (VLSC_MobileAI_Nhom1) có sử dụng các công cụ Trí tuệ nhân tạo (AI) trong quá trình nghiên cứu, phát triển và kiểm thử ứng dụng.

## 🤖 Các công cụ AI được sử dụng
1. **Google Gemini API (Cloud Services)**:
   - Được tích hợp trực tiếp vào ứng dụng Android để xử lý tác vụ tóm tắt nội dung, phân tích cú pháp và giải thích bài tập từ văn bản được quét OCR.
2. **Công cụ Trợ lý AI phát triển phần mềm (AI Coding Assistants)**:
   - **Android Studio Gemini / LLM Tools**: Hỗ trợ khởi tạo khung cấu trúc kiến trúc MVVM, cấu hình KSP cho Room Database, tư vấn xử lý lỗi tương thích Gradle DSL và đề xuất phương án tối ưu hiệu năng.

## 🛡️ Cam kết Đạo đức & Bảo mật dữ liệu
- **Bảo mật khóa API**: Toàn bộ API Key được bảo vệ qua cơ sở chế `local.properties` và `BuildConfig`, tuyệt đối không hardcode trong mã nguồn public.
- **Bảo vệ quyền riêng tư người dùng**: Sử dụng mô hình OCR On-Device (ML Kit) để trích xuất văn bản ngay tại thiết bị. Ứng dụng chỉ truyền chuỗi văn bản thuần (text string) lên Gemini API, không tải ảnh gốc của người dùng lên server.
- **Kiểm duyệt mã nguồn**: Tất cả mã nguồn do AI gợi ý đều đã được thành viên nhóm xem xét, tái cấu trúc và kiểm thử thực tế (Android Build & Run) trước khi commit.
