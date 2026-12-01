/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.config;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("Anastasiia Klyvchuk");
    }
}
