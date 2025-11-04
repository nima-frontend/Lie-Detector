package com.example.liedetection;

import java.util.ArrayList;
import java.util.List;

public final class DefaultRules {
    private DefaultRules() {}

    public static List<LieRule> createDefaultRules() {
        List<LieRule> rules = new ArrayList<>();
        rules.add(new LieRule(1, "Mismatched words and body language", new LieRule.Keyword[]{
                new LieRule.Keyword("mismatch", 1.0),
                new LieRule.Keyword("inconsistent", 0.8)}));
        rules.add(new LieRule(2, "Excessive eye contact compared to baseline", new LieRule.Keyword[]{
                new LieRule.Keyword("eye contact", 1.0),
                new LieRule.Keyword("excessive", 0.8)}));
        rules.add(new LieRule(3, "Avoiding eye contact when normally comfortable", new LieRule.Keyword[]{
                new LieRule.Keyword("avoid", 1.0),
                new LieRule.Keyword("eye contact", 0.8)}));
        rules.add(new LieRule(4, "Rapid blinking or abrupt change in blink rate", new LieRule.Keyword[]{
                new LieRule.Keyword("blink", 1.0),
                new LieRule.Keyword("rapid", 0.8)}));
        rules.add(new LieRule(5, "Touching or covering the mouth while speaking", new LieRule.Keyword[]{
                new LieRule.Keyword("mouth", 1.0),
                new LieRule.Keyword("cover", 0.8),
                new LieRule.Keyword("touch", 0.8)}));
        rules.add(new LieRule(6, "Pulling at the ear or earlobe during explanation", new LieRule.Keyword[]{
                new LieRule.Keyword("ear", 1.0),
                new LieRule.Keyword("pull", 0.8),
                new LieRule.Keyword("earlobe", 0.8)}));
        rules.add(new LieRule(7, "Stroking the neck or rubbing the neck area", new LieRule.Keyword[]{
                new LieRule.Keyword("neck", 1.0),
                new LieRule.Keyword("rub", 0.8),
                new LieRule.Keyword("stroke", 0.8)}));
        rules.add(new LieRule(8, "Firm jaw set or clenching while answering", new LieRule.Keyword[]{
                new LieRule.Keyword("jaw", 1.0),
                new LieRule.Keyword("clench", 0.8),
                new LieRule.Keyword("firm", 0.7)}));
        rules.add(new LieRule(9, "Fidgeting hands, fingers tapping, or playing with hair", new LieRule.Keyword[]{
                new LieRule.Keyword("fidget", 1.0),
                new LieRule.Keyword("hand", 0.8),
                new LieRule.Keyword("tap", 0.7),
                new LieRule.Keyword("hair", 0.7)}));
        rules.add(new LieRule(10, "Feet pointing toward exit or turned away from interlocutor", new LieRule.Keyword[]{
                new LieRule.Keyword("foot", 1.0),
                new LieRule.Keyword("point", 0.8),
                new LieRule.Keyword("exit", 0.7)}));
        rules.add(new LieRule(11, "Crossed arms or legs suddenly when topic shifts", new LieRule.Keyword[]{
                new LieRule.Keyword("cross", 1.0),
                new LieRule.Keyword("arm", 0.8),
                new LieRule.Keyword("leg", 0.8)}));
        rules.add(new LieRule(12, "Shrinking posture / shoulders hunching inward", new LieRule.Keyword[]{
                new LieRule.Keyword("shrinking", 1.0),
                new LieRule.Keyword("shoulder", 0.8),
                new LieRule.Keyword("hunch", 0.7)}));
        rules.add(new LieRule(13, "Mirroring stops or becomes unusual mid-conversation", new LieRule.Keyword[]{
                new LieRule.Keyword("mirror", 1.0),
                new LieRule.Keyword("stop", 0.8),
                new LieRule.Keyword("unusual", 0.7)}));
        rules.add(new LieRule(14, "Too many gestures or too few gestures compared to baseline", new LieRule.Keyword[]{
                new LieRule.Keyword("gesture", 1.0),
                new LieRule.Keyword("too many", 0.7),
                new LieRule.Keyword("too few", 0.7)}));
        rules.add(new LieRule(15, "Hands behind back or hidden under table when asked direct question", new LieRule.Keyword[]{
                new LieRule.Keyword("hand", 1.0),
                new LieRule.Keyword("hidden", 0.8),
                new LieRule.Keyword("back", 0.7)}));
        rules.add(new LieRule(16, "Elevated pitch of voice when making a statement", new LieRule.Keyword[]{
                new LieRule.Keyword("voice", 1.0),
                new LieRule.Keyword("pitch", 1.0),
                new LieRule.Keyword("elevate", 0.8)}));
        rules.add(new LieRule(17, "Sudden change in voice volume", new LieRule.Keyword[]{
                new LieRule.Keyword("voice", 1.0),
                new LieRule.Keyword("volume", 0.8),
                new LieRule.Keyword("sudden", 0.7)}));
        rules.add(new LieRule(18, "Using fillers more than usual when responding", new LieRule.Keyword[]{
                new LieRule.Keyword("um", 1.0),
                new LieRule.Keyword("uh", 1.0),
                new LieRule.Keyword("like", 0.8)}));
        rules.add(new LieRule(19, "Repeating the question before answering", new LieRule.Keyword[]{
                new LieRule.Keyword("repeat", 1.0),
                new LieRule.Keyword("question", 0.8)}));
        rules.add(new LieRule(20, "Providing overly specific or memorized details", new LieRule.Keyword[]{
                new LieRule.Keyword("specific", 1.0),
                new LieRule.Keyword("memorized", 0.8)}));
        rules.add(new LieRule(21, "Changing story details when retelling the narrative", new LieRule.Keyword[]{
                new LieRule.Keyword("change", 1.0),
                new LieRule.Keyword("story", 0.8),
                new LieRule.Keyword("detail", 0.8)}));
        rules.add(new LieRule(22, "Using distancing language", new LieRule.Keyword[]{
                new LieRule.Keyword("they", 1.0),
                new LieRule.Keyword("person", 0.8),
                new LieRule.Keyword("not I", 0.8)}));
        rules.add(new LieRule(23, "Covering one’s face when talking about sensitive topic", new LieRule.Keyword[]{
                new LieRule.Keyword("face", 1.0),
                new LieRule.Keyword("cover", 0.8)}));
        rules.add(new LieRule(24, "Dry or pursed lips, lip biting when questioned", new LieRule.Keyword[]{
                new LieRule.Keyword("lip", 1.0),
                new LieRule.Keyword("bite", 0.8)}));
        rules.add(new LieRule(25, "Flush of the face or sudden skin color change under stress", new LieRule.Keyword[]{
                new LieRule.Keyword("flush", 1.0),
                new LieRule.Keyword("color", 0.8),
                new LieRule.Keyword("stress", 0.8)}));
        rules.add(new LieRule(26, "Body turning slightly away while continuing verbal engagement", new LieRule.Keyword[]{
                new LieRule.Keyword("turn", 1.0),
                new LieRule.Keyword("away", 0.8)}));
        rules.add(new LieRule(27, "Nod yes while saying no or shake head no while saying yes", new LieRule.Keyword[]{
                new LieRule.Keyword("nod", 1.0),
                new LieRule.Keyword("shake", 0.8),
                new LieRule.Keyword("mismatch", 0.7)}));
        rules.add(new LieRule(28, "Rapid shifting in seating position", new LieRule.Keyword[]{
                new LieRule.Keyword("shift", 1.0),
                new LieRule.Keyword("seat", 0.8),
                new LieRule.Keyword("adjust", 0.7)}));
        rules.add(new LieRule(29, "Reduced illustrators gestures", new LieRule.Keyword[]{
                new LieRule.Keyword("gesture", 1.0),
                new LieRule.Keyword("reduce", 0.8)}));
        rules.add(new LieRule(30, "Self-soothing gestures", new LieRule.Keyword[]{
                new LieRule.Keyword("self-soothing", 1.0),
                new LieRule.Keyword("rub", 0.8),
                new LieRule.Keyword("hug", 0.7)}));
        rules.add(new LieRule(31, "Foot/floor tapping or repeated leg movement", new LieRule.Keyword[]{
                new LieRule.Keyword("tap", 1.0),
                new LieRule.Keyword("leg", 0.8),
                new LieRule.Keyword("foot", 0.8)}));
        rules.add(new LieRule(32, "Too much smile or too long smile in inappropriate moment", new LieRule.Keyword[]{
                new LieRule.Keyword("smile", 1.0),
                new LieRule.Keyword("excessive", 0.8)}));
        rules.add(new LieRule(33, "Blink suppression then burst of blinks", new LieRule.Keyword[]{
                new LieRule.Keyword("blink", 1.0),
                new LieRule.Keyword("burst", 0.8)}));
        rules.add(new LieRule(34, "Gaze directed to one side or up while thinking", new LieRule.Keyword[]{
                new LieRule.Keyword("gaze", 1.0),
                new LieRule.Keyword("look up", 0.8),
                new LieRule.Keyword("side", 0.7)}));
        rules.add(new LieRule(35, "Inconsistent facial expression", new LieRule.Keyword[]{
                new LieRule.Keyword("expression", 1.0),
                new LieRule.Keyword("inconsistent", 0.8)}));
        rules.add(new LieRule(36, "Voice clears throat, gulping, swallowing hard", new LieRule.Keyword[]{
                new LieRule.Keyword("throat", 1.0),
                new LieRule.Keyword("gulp", 0.8),
                new LieRule.Keyword("swallow", 0.7)}));
        rules.add(new LieRule(37, "Hands in pockets or hidden", new LieRule.Keyword[]{
                new LieRule.Keyword("hand", 1.0),
                new LieRule.Keyword("pocket", 0.8),
                new LieRule.Keyword("hide", 0.8)}));
        rules.add(new LieRule(38, "Re-introducing a subject or question", new LieRule.Keyword[]{
                new LieRule.Keyword("repeat", 1.0),
                new LieRule.Keyword("reintroduce", 0.8)}));
        rules.add(new LieRule(39, "Quicker breathing or visible inhale/exhale", new LieRule.Keyword[]{
                new LieRule.Keyword("breath", 1.0),
                new LieRule.Keyword("inhale", 0.8),
                new LieRule.Keyword("exhale", 0.8)}));
        rules.add(new LieRule(40, "Defensive micro-postures", new LieRule.Keyword[]{
                new LieRule.Keyword("defensive", 1.0),
                new LieRule.Keyword("posture", 0.8)}));
        rules.add(new LieRule(41, "Foot withdraws/ankle pulls under chair", new LieRule.Keyword[]{
                new LieRule.Keyword("foot", 1.0),
                new LieRule.Keyword("withdraw", 0.8)}));
        rules.add(new LieRule(42, "Parallel story lines don’t align", new LieRule.Keyword[]{
                new LieRule.Keyword("story", 1.0),
                new LieRule.Keyword("inconsistent", 0.8)}));
        rules.add(new LieRule(43, "Sudden pause after sentence then rush to finish", new LieRule.Keyword[]{
                new LieRule.Keyword("pause", 1.0),
                new LieRule.Keyword("rush", 0.8)}));
        rules.add(new LieRule(44, "Over-grooming gestures", new LieRule.Keyword[]{
                new LieRule.Keyword("adjust", 1.0),
                new LieRule.Keyword("groom", 0.8)}));
        rules.add(new LieRule(45, "Too rigid body position", new LieRule.Keyword[]{
                new LieRule.Keyword("rigid", 1.0),
                new LieRule.Keyword("frozen", 0.8)}));
        rules.add(new LieRule(46, "Delay in starting to speak after a question", new LieRule.Keyword[]{
                new LieRule.Keyword("delay", 1.0),
                new LieRule.Keyword("hesitate", 0.8)}));
        rules.add(new LieRule(47, "Using qualifiers excessively", new LieRule.Keyword[]{
                new LieRule.Keyword("honestly", 1.0),
                new LieRule.Keyword("swear", 0.8),
                new LieRule.Keyword("truth", 0.8)}));
        rules.add(new LieRule(48, "Mirrored posture breaks", new LieRule.Keyword[]{
                new LieRule.Keyword("mirror", 1.0),
                new LieRule.Keyword("break", 0.8)}));
        rules.add(new LieRule(49, "Hands clasped tightly or fingers interlocked", new LieRule.Keyword[]{
                new LieRule.Keyword("hand", 1.0),
                new LieRule.Keyword("clasp", 0.8)}));
        rules.add(new LieRule(50, "Shadowing your question before answering", new LieRule.Keyword[]{
                new LieRule.Keyword("repeat", 1.0),
                new LieRule.Keyword("shadow", 0.8)}));
        return rules;
    }
}
