/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {

    @GetMapping("/admin")
    public String helloAdmin() {
        return "Hello, Admin!";
    }

    @GetMapping("/user")
    public String helloUser() {
        return "Hello, User!";
    }

    @GetMapping("/superadmin")
    public String helloSuperAdmin() {
        return "Hello, Super Admin!";
    }

    @GetMapping("/man")
    public String helloMan() {
        return "Hello, Admin or User!";
    }
}
