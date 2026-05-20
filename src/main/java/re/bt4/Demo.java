package re.bt4;

public class Demo {
//    Phần 1 – Phân tích logic
//
//Trong hệ thống của công ty tài chính, việc lựa chọn SOAP hay REST cần dựa vào đặc điểm và yêu cầu của từng hệ thống.
//
//Đối với hệ thống Legacy Core Banking, SOAP là lựa chọn phù hợp hơn vì hệ thống này yêu cầu mức độ bảo mật và độ tin cậy
// rất cao. SOAP hỗ trợ chuẩn WS-Security giúp mã hóa dữ liệu, xác thực và ký số mạnh mẽ, rất cần thiết cho các giao dịch
// tài chính. Ngoài ra, SOAP còn hỗ trợ distributed transactions và đảm bảo tính nhất quán dữ liệu trong các nghiệp vụ như
// chuyển khoản hay thanh toán. Tuy nhiên, SOAP sử dụng XML nên dữ liệu nặng, tốc độ xử lý chậm hơn REST và việc phát triển,
// bảo trì cũng phức tạp hơn.
//
//Ngược lại, đối với hệ thống Microservices mới phục vụ web và mobile, REST là lựa chọn tối ưu hơn. REST thường sử dụng JSON
// nên dữ liệu nhẹ, tốc độ nhanh và tiết kiệm tài nguyên mạng. REST có tính stateless nên dễ mở rộng và rất phù hợp với kiến
// trúc microservices hiện đại. Ngoài ra REST đơn giản hơn SOAP nên giúp tăng tốc độ phát triển, triển khai tính năng mới và
// tích hợp dễ dàng với frontend hoặc mobile. Tuy nhiên, REST không mạnh về transaction và bảo mật enterprise-level như SOAP
// nên không phù hợp cho các nghiệp vụ tài chính lõi yêu cầu độ an toàn tuyệt đối.
//
//Từ đó có thể thấy SOAP phù hợp cho hệ thống legacy core banking, còn REST phù hợp cho hệ thống microservices hiện đại.
//
//Phần 2 – Báo cáo đề xuất
//
//Công ty nên áp dụng mô hình kết hợp cả SOAP và REST để tận dụng ưu điểm của từng công nghệ.
//
//Đối với hệ thống Legacy Core Banking, nên tiếp tục sử dụng SOAP vì:
//
//Hỗ trợ bảo mật mạnh với WS-Security
//Đảm bảo tính toàn vẹn dữ liệu và transaction
//Phù hợp với các hệ thống doanh nghiệp cũ
//Độ ổn định cao cho các giao dịch tài chính
//
//Đối với hệ thống Microservices mới, nên sử dụng REST vì:
//
//Hiệu suất cao hơn SOAP
//Dữ liệu JSON nhẹ và xử lý nhanh
//Dễ mở rộng và triển khai trên cloud
//Phù hợp cho web, mobile và API hiện đại
//Tăng tốc độ phát triển và triển khai tính năng mới
//
//Ngoài ra công ty có thể sử dụng API Gateway hoặc ESB để kết nối giữa SOAP và REST nhằm đảm bảo các hệ thống có thể hoạt
// động đồng thời trong quá trình chuyển đổi số.
//
//Một số khái niệm quan trọng:
//
//SOAP là giao thức Web Service dựa trên XML, hỗ trợ bảo mật và transaction mạnh.
//REST là kiến trúc Web Service sử dụng HTTP methods như GET, POST, PUT, DELETE và thường trao đổi dữ liệu bằng JSON.
//WS-Security là chuẩn bảo mật của SOAP.
//Stateless là đặc điểm REST không lưu trạng thái giữa các request.
//Content Negotiation là cơ chế cho phép client chọn định dạng dữ liệu như JSON hoặc XML.
//
//Kết luận, SOAP nên được dùng cho hệ thống ngân hàng lõi để đảm bảo an toàn và tính nhất quán dữ liệu, còn REST nên dùng
// cho microservices hiện đại để tối ưu hiệu suất và khả năng mở rộng.
}
