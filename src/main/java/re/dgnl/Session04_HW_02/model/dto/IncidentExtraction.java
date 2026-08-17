package re.dgnl.Session04_HW_02.model.dto;

import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) dùng làm đối tượng nhận dữ liệu bóc tách từ LLM (qua BeanOutputConverter).
 * Sử dụng Java Record giúp đảm bảo tính bất biến (Immutability), phù hợp với Lập trình phòng thủ.
 */
public record IncidentExtraction(
        String driverName,
        String licensePlate,
        String incidentDescription,
        String severityLevel,
        LocalDateTime incidentTime
) {
    // Record tự động sinh ra Constructor đầy đủ tham số (All-args constructor).
    // Có thể thêm Compact Constructor để kiểm tra tính hợp lệ của dữ liệu (Validation)
    public IncidentExtraction {
        if (driverName == null || driverName.isBlank()) {
            throw new IllegalArgumentException("Tên tài xế không được để trống");
        }
        if (incidentDescription == null || incidentDescription.isBlank()) {
            throw new IllegalArgumentException("Mô tả sự cố không được để trống");
        }
    }
}
