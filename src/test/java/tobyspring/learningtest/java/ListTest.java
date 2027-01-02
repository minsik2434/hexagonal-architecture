package tobyspring.learningtest.java;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ListTest {

    @Test
    void init() {
        var list1 = List.of(1,2,3,4);

        assertThatThrownBy(() -> list1.set(0,0))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
