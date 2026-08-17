package re.dgnl.Session04_HW_02.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

import java.time.LocalDateTime;

@Entity
public class IncidentReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String driverName;

    private String licensePlate;

    @Column(nullable = false, length = 1000)
    private String incidentDescription;

    private String severityLevel;

    private LocalDateTime incidentTime;

    private LocalDateTime createdAt;

    // Hibernate/JPA bắt buộc phải có Default Constructor (No-args)
    // Điều này đi ngược lại tính đóng gói hoàn toàn nhưng là ràng buộc của Framework
    protected IncidentReport() {
        this.createdAt = LocalDateTime.now();
    }

    // Constructor dùng để map từ DTO sang Entity
    public IncidentReport(String driverName, String licensePlate, String incidentDescription, String severityLevel, LocalDateTime incidentTime) {
        this.driverName = driverName;
        this.licensePlate = licensePlate;
        this.incidentDescription = incidentDescription;
        this.severityLevel = severityLevel;
        this.incidentTime = incidentTime;
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public Long getId() {
        return id;
    }
    public String getDriverName() {
        return driverName;
    }
    public String getLicensePlate() {
        return licensePlate;
    }
    public String getIncidentDescription() {
        return incidentDescription;
    }
    public String getSeverityLevel() {
        return severityLevel;
    }
    public LocalDateTime getIncidentTime() {
        return incidentTime;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
