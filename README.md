# Mẫu Observer trong Java – Bài 8.6 và 8.7

Hai bài cùng dùng một lịch diễn theo tuần. Khi xóa phim Arrival khỏi lịch thứ Hai, hai phiên bản ghi nhận thao tác theo hai cách khác nhau.

## Bài 8.6 – Push

`PushProgram` lưu một bản sao của suất diễn trước khi xóa rồi gửi bản sao đó cho `ProgramObserver`. Nhờ vậy, `RecordingObserver` ghi được tên phim Arrival sau khi suất diễn đã bị xóa.

## Bài 8.7 – Pull

`AdditionObserver` theo dõi việc thêm suất. `RemovalObserver` theo dõi việc xóa một suất hoặc xóa cả lịch. Sau khi nhận thông báo, observer đọc lịch qua `ProgramView`. Với cùng thao tác xóa phim Arrival, observer thấy lịch thứ Hai đã trống. Giao diện này chỉ cung cấp phương thức đọc `get(day)`.
