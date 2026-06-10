package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Cart;
import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.CartProductId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartProductTest {

    @Mock
    private Cart cart;

    @Mock
    private Product product;

    @InjectMocks
    private CartProduct cartProduct;

    @BeforeEach
    void setup() {
        cartProduct = new CartProduct();
    }

    @Test
    void testDefaultConstructor() {
        assertThat(cartProduct).isNotNull();
    }

    @Test
    void testConstructorWithCartAndProduct() {
        when(cart.getId()).thenReturn(1L);
        when(product.getId()).thenReturn(2L);
        cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct.getCart()).isEqualTo(cart);
        assertThat(cartProduct.getProduct()).isEqualTo(product);
        assertThat(cartProduct.getId()).isInstanceOf(CartProductId.class);
    }

    @Test
    void testGetCart() {
        when(cartProduct.getCart()).thenReturn(cart);
        assertThat(cartProduct.getCart()).isEqualTo(cart);
    }

    @Test
    void testSetCart() {
        cartProduct.setCart(cart);
        assertThat(cartProduct.getCart()).isEqualTo(cart);
    }

    @Test
    void testGetProduct() {
        when(cartProduct.getProduct()).thenReturn(product);
        assertThat(cartProduct.getProduct()).isEqualTo(product);
    }

    @Test
    void testSetProduct() {
        cartProduct.setProduct(product);
        assertThat(cartProduct.getProduct()).isEqualTo(product);
    }

    @Test
    void testGetId() {
        when(cartProduct.getId()).thenReturn(new CartProductId(1L, 2L));
        assertThat(cartProduct.getId()).isInstanceOf(CartProductId.class);
    }

    @Test
    void testSetId() {
        CartProductId id = new CartProductId(1L, 2L);
        cartProduct.setId(id);
        assertThat(cartProduct.getId()).isEqualTo(id);
    }
}