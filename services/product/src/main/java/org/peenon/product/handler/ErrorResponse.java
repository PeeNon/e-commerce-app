package org.peenon.product.handler;

import java.util.Map;

public record ErrorResponse (Map<String, String> errors) {
}
