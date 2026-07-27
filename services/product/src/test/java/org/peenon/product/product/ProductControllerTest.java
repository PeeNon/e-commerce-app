package org.peenon.product.product;

import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.GetMapping;

import java.lang.reflect.Method;

import static org.assertj.core.api.Assertions.assertThat;

class ProductControllerTest {

    @Test
    void findByIdUsesPathVariableMapping() throws NoSuchMethodException {
        Method findById = ProductController.class.getDeclaredMethod("findById", Integer.class);

        assertThat(findById.getAnnotation(GetMapping.class).value()).containsExactly("/{product-id}");
    }
}
