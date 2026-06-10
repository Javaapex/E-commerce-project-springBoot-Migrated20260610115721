package com.jtspringproject.JtSpringProject;

.jtspringproject.JtSpringProject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import java.util.Properties;

@ExtendWith(MockitoExtension.class)
public class HibernateConfigurationTest {

    @Mock
    private Properties hibernateProperties;

    @Mock
    private DriverManagerDataSource dataSource;

    @InjectMocks
    private HibernateConfiguration hibernateConfiguration;

    @Value("${db.driver}")
    private String DRIVER;

    @Value("${db.password}")
    private String PASSWORD;

    @Value("${db.url}")
    private String URL;

    @Value("${db.username}")
    private String USERNAME;

    @Value("${hibernate.dialect}")
    private String DIALECT;

    @Value("${hibernate.show_sql}")
    private String SHOW_SQL;

    @Value("${hibernate.hbm2ddl.auto}")
    private String HBM2DDL_AUTO;

    @Value("${entitymanager.packagesToScan}")
    private String PACKAGES_TO_SCAN;

    @BeforeEach
    public void setup() {
        when(hibernateProperties.put("hibernate.dialect", DIALECT)).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.show_sql", SHOW_SQL)).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.hbm2ddl.auto", HBM2DDL_AUTO)).thenReturn(hibernateProperties);
        when(dataSource.setDriverClassName(DRIVER)).thenReturn(dataSource);
        when(dataSource.setUrl(URL)).thenReturn(dataSource);
        when(dataSource.setUsername(USERNAME)).thenReturn(dataSource);
        when(dataSource.setPassword(PASSWORD)).thenReturn(dataSource);
    }

    @Test
    public void testDataSource() {
        assertEquals(DRIVER, hibernateConfiguration.dataSource().getDriverClassName());
        assertEquals(URL, hibernateConfiguration.dataSource().getUrl());
        assertEquals(USERNAME, hibernateConfiguration.dataSource().getUsername());
        assertEquals(PASSWORD, hibernateConfiguration.dataSource().getPassword());
    }

    @Test
    public void testSessionFactory() {
        assertEquals(PACKAGES_TO_SCAN, hibernateConfiguration.sessionFactory().getPackagesToScan());
        assertEquals(DIALECT, hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.dialect"));
        assertEquals(SHOW_SQL, hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.show_sql"));
        assertEquals(HBM2DDL_AUTO, hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.hbm2ddl.auto"));
    }

    @Test
    public void testTransactionManager() {
        HibernateTransactionManager transactionManager = hibernateConfiguration.transactionManager();
        assertEquals(hibernateConfiguration.sessionFactory().getObject(), transactionManager.getSessionFactory());
    }

    @Test
    public void testDataSourceThrowsExceptionWhenDriverIsNull() {
        when(dataSource.setDriverClassName(null)).thenThrow(NullPointerException.class);
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource());
    }
}