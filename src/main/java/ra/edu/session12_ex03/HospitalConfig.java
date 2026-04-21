package ra.edu.session12_ex03;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalConfig {
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("===== Hospital Configuration =====");
        System.out.println("Hospital Name: " + this.hospitalName);
        System.out.println("Hotline: " + this.hotline);
    }
}