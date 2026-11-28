package com.example.crudwithvaadin;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/info -> information about the application (no login needed).
 *
 * @author Mohamed Ayad
 */
@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> info() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", "73180");
        info.put("applicationName", "First-Java-CRUD-REST");
        info.put("version", "1.0.0");
        return info;
    }
}
