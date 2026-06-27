package br.com.devpiologo.coursesapi.modules.health.service;

import br.com.devpiologo.coursesapi.modules.health.dto.HealthResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponseDTO getHealth() {
        var healthResponseDTO = HealthResponseDTO.builder()
                .status("OK")
                .message("course API is healthy!")
                .build();

        return healthResponseDTO;
    }
}
