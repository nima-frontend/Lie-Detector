package com.example.liedetection;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.example.liedetection.validation.ValidKeywordList;

import java.util.Arrays;
import java.util.Objects;

/**
 * Model for a lie-detection rule. Jackson-friendly and immutable via constructor.
 */
public class LieRule {
    @Min(1)
    private final int id;
    
    @NotBlank(message = "Rule name cannot be blank")
    private final String name;
    
    @NotNull
    @ValidKeywordList
    private final Keyword[] keywords;

    @JsonCreator
    public LieRule(@JsonProperty("id") int id,
                   @JsonProperty("name") String name,
                   @JsonProperty("keywords") Keyword[] keywords) {
        this.id = id;
        this.name = name;
        this.keywords = keywords == null ? new Keyword[0] : Arrays.copyOf(keywords, keywords.length);
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public Keyword[] getKeywords() { return Arrays.copyOf(keywords, keywords.length); }

    public void printRule() {
        System.out.print(id + ": " + name + " - Keywords: ");
        for (Keyword k : keywords) System.out.print(k.word + "(" + k.weight + ") ");
        System.out.println();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LieRule)) return false;
        LieRule lieRule = (LieRule) o;
        return id == lieRule.id && Objects.equals(name, lieRule.name) && Arrays.equals(keywords, lieRule.keywords);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(id, name);
        result = 31 * result + Arrays.hashCode(keywords);
        return result;
    }

    @Override
    public String toString() {
        return "LieRule{id=" + id + ", name='" + name + "'}";
    }

    // Inner class to store keyword and its weight
    public static class Keyword {
        final String word;
        final double weight;

        @JsonCreator
        public Keyword(@JsonProperty("word") String word,
                       @JsonProperty("weight") double weight) {
            this.word = word;
            this.weight = weight;
        }

        public String getWord() { return word; }

        public double getWeight() { return weight; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Keyword)) return false;
            Keyword keyword = (Keyword) o;
            return Double.compare(keyword.weight, weight) == 0 && Objects.equals(word, keyword.word);
        }

        @Override
        public int hashCode() {
            return Objects.hash(word, weight);
        }

        @Override
        public String toString() { return word + "(" + weight + ")"; }
    }
}
