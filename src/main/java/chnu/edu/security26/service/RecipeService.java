/**
 * @author Anastasiia Klyvchuk
 * @project security-26
 * @date 01.12.2026
 */
package chnu.edu.security26.service;

import chnu.edu.security26.model.Recipe;
import chnu.edu.security26.repository.RecipeRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;

    @PostConstruct
    public void init() {
        recipeRepository.deleteAll();

        recipeRepository.save(Recipe.builder()
                .id("1")
                .name("Борщ")
                .description("Класичний український борщ з буряком та капустою")
                .cookingTimeMinutes(90)
                .difficulty("Середній")
                .build());

        recipeRepository.save(Recipe.builder()
                .id("2")
                .name("Вареники з картоплею")
                .description("Домашні вареники з картопляним пюре")
                .cookingTimeMinutes(60)
                .difficulty("Легкий")
                .build());

        recipeRepository.save(Recipe.builder()
                .id("3")
                .name("Деруни")
                .description("Смажені картопляні оладки зі сметаною")
                .cookingTimeMinutes(40)
                .difficulty("Легкий")
                .build());
    }

    public List<Recipe> getAll() {
        return recipeRepository.findAll();
    }

    public Optional<Recipe> getById(String id) {
        return recipeRepository.findById(id);
    }

    public Recipe create(Recipe recipe) {
        if (recipe.getId() == null || recipe.getId().isBlank()) {
            recipe.setId(UUID.randomUUID().toString());
        }
        return recipeRepository.save(recipe);
    }

    public Optional<Recipe> update(String id, Recipe updatedRecipe) {
        return recipeRepository.findById(id).map(existing -> {
            existing.setName(updatedRecipe.getName());
            existing.setDescription(updatedRecipe.getDescription());
            existing.setCookingTimeMinutes(updatedRecipe.getCookingTimeMinutes());
            existing.setDifficulty(updatedRecipe.getDifficulty());
            return recipeRepository.save(existing);
        });
    }

    public boolean delete(String id) {
        if (recipeRepository.existsById(id)) {
            recipeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
