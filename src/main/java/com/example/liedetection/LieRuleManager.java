package com.example.liedetection;

import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * CLI that loads rules from resources/rules.json via RulesLoader and scores input text.
 */
public class LieRuleManager {
    private static final Logger LOG = Logger.getLogger(LieRuleManager.class.getName());

    public static void main(String[] args) {
        LOG.info("Starting LieRuleManager");
        List<LieRule> rules = RulesLoader.loadRules();

        if (args.length == 1 && ("--list".equals(args[0]) || "-l".equals(args[0]))) {
            rules.forEach(LieRule::printRule);
            return;
        }

        Scanner scanner = new Scanner(System.in, "UTF-8");
        System.out.println("Enter text to analyze (type 'quit' or 'exit' to quit).");
        System.out.println("Commands: --list or -l to show rules, 'clear' to clear screen");
        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine();
            if (line == null) break;
            String cmd = line.trim();
            if (cmd.equalsIgnoreCase("quit") || cmd.equalsIgnoreCase("exit")) break;
            if (cmd.equalsIgnoreCase("clear")) {
                System.out.print("\033[H\033[2J");  // Clear screen
                System.out.flush();
                continue;
            }
            if ("--list".equals(cmd) || "-l".equals(cmd)) { rules.forEach(LieRule::printRule); continue; }
            Map<LieRule, Double> scores = scoreText(line, rules);
            List<Map.Entry<LieRule, Double>> sorted = scores.entrySet().stream()
                    .filter(e -> e.getValue() > 0)
                    .sorted(Map.Entry.<LieRule, Double>comparingByValue().reversed())
                    .collect(Collectors.toList());
            if (sorted.isEmpty()) System.out.println("No matching cues found.");
            else {
                System.out.println("Matches:");
                for (Map.Entry<LieRule, Double> e : sorted) {
                    System.out.printf(" - %s (score=%.2f)%n", e.getKey().getName(), e.getValue());
                }
            }
        }
        LOG.info("Exiting");
    }

    public static Map<LieRule, Double> scoreText(String text, List<LieRule> rules) {
        if (text == null || text.trim().isEmpty()) {
            return rules.stream().collect(Collectors.toMap(
                rule -> rule,
                rule -> 0.0,
                (a, b) -> a,
                LinkedHashMap::new
            ));
        }
        
        String normalized = text.toLowerCase(Locale.ROOT);
        List<String> tokens = Arrays.stream(normalized.split("\\s+"))
                .map(LieRuleManager::stem)
                .collect(Collectors.toList());
        Map<LieRule, Double> result = new LinkedHashMap<>();
        for (LieRule rule : rules) {
            double score = 0.0;
            for (LieRule.Keyword kw : rule.getKeywords()) {
                String kwLower = kw.getWord().toLowerCase(Locale.ROOT);
                if (kwLower.contains(" ")) {
                    if (normalized.contains(kwLower)) score += kw.getWeight();
                } else {
                    String stem = stem(kwLower);
                    for (String t : tokens) {
                        if (t.equals(stem)) { score += kw.getWeight(); break; }
                    }
                }
            }
            result.put(rule, score);
        }
        return result;
    }

    private static String stem(String word) {
        if (word == null) return "";
        word = word.toLowerCase(Locale.ROOT).trim();
        if (word.length() <= 3) return word;
        String[] suffixes = {"ing", "ed", "es", "s", "ly"};
        for (String suf : suffixes) {
            if (word.endsWith(suf) && word.length() - suf.length() >= 3) {
                return word.substring(0, word.length() - suf.length());
            }
        }
        return word;
    }
}
