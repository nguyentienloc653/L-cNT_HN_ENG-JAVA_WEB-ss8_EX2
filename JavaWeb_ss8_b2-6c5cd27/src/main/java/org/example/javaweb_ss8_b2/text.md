
Lý do hệ thống vẫn quăng 400 Bad Request dù đã có:

if (bindingResult.hasErrors()) {
return "employee-form";
}

là vì thứ tự tham số trong method đang sai.

Trong Spring MVC, khi dùng @Valid, thì BindingResult phải đặt ngay sau object được validate.

Code hiện tại đang là:

public String saveEmployee(
@Valid @ModelAttribute("employee") EmployeeDto employee,
Model model,
BindingResult bindingResult)

Ở đây BindingResult không đứng ngay sau employee, mà lại bị Model model chen vào giữa.

Kết quả:

Spring không gắn lỗi validate vào BindingResult
Khi dữ liệu sai, Spring ném exception luôn
Controller chưa kịp chạy đến bindingResult.hasErrors()
Hệ thống trả về 400 Bad Request và hiện trang trắng