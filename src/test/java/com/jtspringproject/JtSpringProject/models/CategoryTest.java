package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.services.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryTest {

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private Category category;

    @BeforeEach
    public void setup() {
        category = new Category();
    }

    @Test
    public void testGetId() {
        // Test normal case
        category.setId(1);
        assertThat(category.getId()).isEqualTo(1);

        // Test null input
        category.setId(null);
        assertThrows(NullPointerException.class, category::getId);
    }

    @Test
    public void testSetName() {
        // Test normal case
        category.setName("Test Category");
        assertThat(category.getName()).isEqualTo("Test Category");

        // Test null input
        category.setName(null);
        assertThat(category.getName()).isNull();

        // Test empty string input
        category.setName("");
        assertThat(category.getName()).isEmpty();
    }

    @Test
    public void testSetId() {
        // Test normal case
        category.setId(1);
        assertThat(category.getId()).isEqualTo(1);

        // Test negative input
        category.setId(-1);
        assertThat(category.getId()).isLessThanOrEqualTo(0);

        // Test zero input
        category.setId(0);
        assertThat(category.getId()).isEqualTo(0);
    }
}