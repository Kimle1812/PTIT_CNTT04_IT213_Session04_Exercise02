package re.dgnl.Session04_HW_02;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import re.dgnl.Session04_HW_02.model.dto.IncidentExtraction;
import re.dgnl.Session04_HW_02.model.entity.IncidentReport;

import java.time.LocalDateTime;

@SpringBootApplication
public class Session04Hw02Application {

    public static void main(String[] args) {
        SpringApplication.run(Session04Hw02Application.class, args);
    }

    @Bean
    public CommandLineRunner run() {
        return args -> {
            System.out.println("=========================================");
            System.out.println("Bắt đầu thử nghiệm DTO và JPA Entity");
            
            // Khởi tạo DTO (Giả lập việc bóc tách từ LLM)
            IncidentExtraction dto = new IncidentExtraction(
                    "Nguyễn Văn A", 
                    "29A-123.45", 
                    "Xe bị hỏng lốp trên đường cao tốc", 
                    "High", 
                    LocalDateTime.now()
            );
            System.out.println("Khởi tạo DTO thành công: " + dto);

            // Map DTO sang Entity
            IncidentReport entity = new IncidentReport(
                    dto.driverName(),
                    dto.licensePlate(),
                    dto.incidentDescription(),
                    dto.severityLevel(),
                    dto.incidentTime()
            );
            
            System.out.println("Khởi tạo Entity từ DTO thành công, Driver: " + entity.getDriverName());
            System.out.println("=========================================");
        };
    }
}
