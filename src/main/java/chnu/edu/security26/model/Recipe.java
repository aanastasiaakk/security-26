/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "recipes")
public class Recipe extends AuditTable {

    private String id;
    private String name;
    private String description;
    private int cookingTimeMinutes;
    private String difficulty;
}
