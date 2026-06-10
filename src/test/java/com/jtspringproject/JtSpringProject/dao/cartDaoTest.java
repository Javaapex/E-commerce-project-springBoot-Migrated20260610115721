package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Cart;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class cartDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartDao cartDao;

    @BeforeEach
    void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(mock(org.hibernate.Session.class));
    }

    @Test
    void testAddCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().save(any(Cart.class))).thenReturn(cart);

        // Act
        Cart result = cartDao.addCart(cart);

        // Assert
        assertThat(result).isSameAs(cart);
        verify(sessionFactory.getCurrentSession(), times(1)).save(any(Cart.class));
    }

    @Test
    void testAddCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> cartDao.addCart(cart));
    }

    @Test
    void testGetCarts() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery(anyString(), any(Class.class)).list()).thenReturn(List.of(new Cart()));

        // Act
        List<Cart> result = cartDao.getCarts();

        // Assert
        assertThat(result).hasSize(1);
        verify(sessionFactory.getCurrentSession(), times(1)).createQuery(anyString(), any(Class.class)).list();
    }

    @Test
    void testGetCartsEmpty() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery(anyString(), any(Class.class)).list()).thenReturn(List.of());

        // Act
        List<Cart> result = cartDao.getCarts();

        // Assert
        assertThat(result).isEmpty();
        verify(sessionFactory.getCurrentSession(), times(1)).createQuery(anyString(), any(Class.class)).list();
    }

    @Test
    void testUpdateCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().update(any(Cart.class))).thenReturn(cart);

        // Act
        cartDao.updateCart(cart);

        // Assert
        verify(sessionFactory.getCurrentSession(), times(1)).update(any(Cart.class));
    }

    @Test
    void testUpdateCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> cartDao.updateCart(cart));
    }

    @Test
    void testDeleteCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().delete(any(Cart.class))).thenReturn(cart);

        // Act
        cartDao.deleteCart(cart);

        // Assert
        verify(sessionFactory.getCurrentSession(), times(1)).delete(any(Cart.class));
    }

    @Test
    void testDeleteCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> cartDao.deleteCart(cart));
    }
}