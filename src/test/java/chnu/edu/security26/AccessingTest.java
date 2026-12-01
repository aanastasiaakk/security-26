/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AccessingTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }

    @Test
    void anonymousUser_cannotAccessRecipes() throws Exception {
        mockMvc.perform(get("/api/v1/recipes"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void admin_canAccessHelloAdmin() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/hello/admin"))
                .andExpect(status().isOk())
                .andReturn();

        assertEquals("Hello, Admin!", result.getResponse().getContentAsString());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void admin_cannotAccessHelloUser() throws Exception {
        mockMvc.perform(get("/api/v1/hello/user"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void admin_canAccessHelloMan() throws Exception {
        mockMvc.perform(get("/api/v1/hello/man"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void admin_cannotAccessHelloSuperAdmin() throws Exception {
        mockMvc.perform(get("/api/v1/hello/superadmin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void user_canAccessHelloUser() throws Exception {
        mockMvc.perform(get("/api/v1/hello/user"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void user_cannotAccessHelloAdmin() throws Exception {
        mockMvc.perform(get("/api/v1/hello/admin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void user_canAccessHelloMan() throws Exception {
        mockMvc.perform(get("/api/v1/hello/man"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "superadmin", roles = "SUPERADMIN")
    void superAdmin_canAccessHelloSuperAdmin() throws Exception {
        mockMvc.perform(get("/api/v1/hello/superadmin"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "superadmin", roles = "SUPERADMIN")
    void superAdmin_cannotAccessHelloMan() throws Exception {
        mockMvc.perform(get("/api/v1/hello/man"))
                .andExpect(status().isForbidden());
    }
}
