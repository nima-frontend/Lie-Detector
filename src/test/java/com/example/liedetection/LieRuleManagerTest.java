package com.example.liedetection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import java.util.List;
import java.util.Map;

class LieRuleManagerTest {
    private List<LieRule> rules;

    @BeforeEach
    @SuppressWarnings("unused")
    void setUp() {
        rules = RulesLoader.loadRules();
    }

    @Test
    void shouldLoadAllRules() {
        assertThat(rules).hasSize(50)
                        .extracting(LieRule::getId)
                        .contains(1, 25, 50);
    }

    @ParameterizedTest
    @CsvSource({
        "hand in pocket, Hands in pockets or hidden, 1.8",
        "nodding head no while saying yes, Nod yes while saying no or shake head no while saying yes, 1.8",
        "looking away and avoiding eye contact, Avoiding eye contact when normally comfortable, 1.8"
    })
    void shouldMatchExpectedRules(String input, String expectedRuleName, double expectedScore) {
        Map<LieRule, Double> scores = LieRuleManager.scoreText(input, rules);
        
        assertThat(scores.entrySet().stream()
                .filter(e -> e.getValue() > 0)
                .filter(e -> e.getKey().getName().equals(expectedRuleName))
                .findFirst())
                .isPresent()
                .hasValueSatisfying(entry -> 
                    assertThat(entry.getValue()).isCloseTo(expectedScore, within(0.1)));
    }

    @Test
    void shouldHandleEmptyInput() {
        Map<LieRule, Double> scores = LieRuleManager.scoreText("", rules);
        assertThat(scores.values()).allMatch(score -> score == 0.0);
    }

    @Test
    void shouldHandleNullInput() {
        Map<LieRule, Double> scores = LieRuleManager.scoreText(null, rules);
        assertThat(scores.values()).allMatch(score -> score == 0.0);
    }
}