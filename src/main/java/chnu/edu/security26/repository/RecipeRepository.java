/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.repository;

import chnu.edu.security26.model.Recipe;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RecipeRepository extends MongoRepository<Recipe, String> {
}
