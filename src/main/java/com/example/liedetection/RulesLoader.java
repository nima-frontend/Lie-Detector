package com.example.liedetection;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.liedetection.exception.InvalidRuleException;
import com.example.liedetection.exception.RuleLoadException;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Loads lie detection rules from JSON resources or falls back to built-in defaults.
 */
public final class RulesLoader {
    private static final Logger LOG = Logger.getLogger(RulesLoader.class.getName());
    private static final ObjectMapper MAPPER = new ObjectMapper();
    
    private RulesLoader() {} // Utility class

    /**
     * Load rules from classpath resource rules.json or fall back to defaults.
     * @return List of rules from JSON file or default rules if loading fails
     */
    public static List<LieRule> loadRules() {
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("rules.json")) {
            if (is == null) {
                String msg = "rules.json not found on classpath; using built-in defaults";
                LOG.info(msg);
                throw new RuleLoadException(msg);
            }
            List<LieRule> rules = MAPPER.readValue(is, new TypeReference<List<LieRule>>() {});
            LOG.info(String.format("Loaded %d rules from rules.json", rules.size()));
            // Validate rules
            for (LieRule rule : rules) {
                if (rule.getId() <= 0 || rule.getName() == null || rule.getName().trim().isEmpty() 
                    || rule.getKeywords() == null || rule.getKeywords().length == 0) {
                    throw new InvalidRuleException("Invalid rule found: " + rule.getId());
                }
            }
            return rules;
        } catch (Exception e) {
            LOG.log(Level.WARNING, e, () -> "Failed to load/parse rules.json, using defaults");
            return DefaultRules.createDefaultRules();
        }
    }
}
