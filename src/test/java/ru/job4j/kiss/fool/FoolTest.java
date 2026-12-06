package ru.job4j.kiss.fool;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class FoolTest {

    @Test
    public void when3ThenFizz() {
        assertThat(Fool.check(3)).isEqualTo("Fizz");
    }

    @Test
    public void when5ThenBuzz() {
        assertThat(Fool.check(5)).isEqualTo("Buzz");
    }

    @Test
    public void when15ThenFizzBuzz() {
        assertThat(Fool.check(15)).isEqualTo("FizzBuzz");
    }

    @Test
    public void when1Then1() {
        assertThat(Fool.check(1)).isEqualTo("1");
    }

    @Test
    public void when90ThenFizzBuzz() {
        assertThat(Fool.check(90)).isEqualTo("FizzBuzz");
    }
}