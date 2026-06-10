package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class productDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @Mock
    private Session session;

    @InjectMocks
    private productDao productDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(session);
    }

    @Test
    public void testGetProducts() {
        // Arrange
        when(session.createQuery("from PRODUCT", Product.class).list()).thenReturn(List.of(new Product()));

        // Act
        List<Product> products = productDao.getProducts();

        // Assert
        assertThat(products).isNotNull();
        assertThat(products.size()).isEqualTo(1);
    }

    @Test
    public void testGetProducts_EmptyList() {
        // Arrange
        when(session.createQuery("from PRODUCT", Product.class).list()).thenReturn(List.of());

        // Act
        List<Product> products = productDao.getProducts();

        // Assert
        assertThat(products).isNotNull();
        assertThat(products.size()).isEqualTo(0);
    }

    @Test
    public void testAddProduct() {
        // Arrange
        Product product = new Product();
        when(session.save(any(Product.class))).thenReturn(product);

        // Act
        Product addedProduct = productDao.addProduct(product);

        // Assert
        assertThat(addedProduct).isNotNull();
        assertThat(addedProduct.getId()).isNotNull();
    }

    @Test
    public void testAddProduct_NullProduct() {
        // Act and Assert
        assertThatThrownBy(() -> productDao.addProduct(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetProduct() {
        // Arrange
        Product product = new Product();
        when(session.get(Product.class, 1)).thenReturn(product);

        // Act
        Product retrievedProduct = productDao.getProduct(1);

        // Assert
        assertThat(retrievedProduct).isNotNull();
        assertThat(retrievedProduct.getId()).isEqualTo(1);
    }

    @Test
    public void testGetProduct_NotFound() {
        // Arrange
        when(session.get(Product.class, 1)).thenReturn(null);

        // Act and Assert
        assertThat(productDao.getProduct(1)).isNull();
    }

    @Test
    public void testUpdateProduct() {
        // Arrange
        Product product = new Product();
        when(session.update(any(Product.class))).thenReturn(product);

        // Act
        Product updatedProduct = productDao.updateProduct(product);

        // Assert
        assertThat(updatedProduct).isNotNull();
        assertThat(updatedProduct.getId()).isNotNull();
    }

    @Test
    public void testUpdateProduct_NullProduct() {
        // Act and Assert
        assertThatThrownBy(() -> productDao.updateProduct(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testDeleteProduct() {
        // Arrange
        when(session.get(Product.class, 1)).thenReturn(new Product());
        when(session.delete(any(Product.class))).thenReturn(true);

        // Act
        Boolean deleted = productDao.deleteProduct(1);

        // Assert
        assertThat(deleted).isTrue();
    }

    @Test
    public void testDeleteProduct_NotFound() {
        // Arrange
        when(session.get(Product.class, 1)).thenReturn(null);

        // Act and Assert
        assertThat(productDao.deleteProduct(1)).isFalse();
    }
}