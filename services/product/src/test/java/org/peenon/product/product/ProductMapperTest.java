package org.peenon.product.product;

import org.junit.jupiter.api.Test;
import org.springframework.stereotype.Service;
import org.springframework.core.annotation.AnnotationUtils;

import static org.assertj.core.api.Assertions.assertThat;

class ProductMapperTest {

    @Test
    void isSpringServiceBean() {
        assertThat(AnnotationUtils.findAnnotation(ProductMapper.class, Service.class)).isNotNull();
    }
}
