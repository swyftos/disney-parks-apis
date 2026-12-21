package cucumber.runtime.snippets;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class ArgumentPattern {
    private final Pattern pattern;
    private final String replacement;

    ArgumentPattern(Pattern pattern) {
        this(pattern, pattern.pattern());
    }

    private ArgumentPattern(Pattern pattern, String str) {
        this.pattern = pattern;
        this.replacement = str;
    }

    String replaceMatchesWithSpace(String str) {
        return replaceMatchWith(str, " ");
    }

    private String replaceMatchWith(String str, String str2) {
        return this.pattern.matcher(str).replaceAll(Matcher.quoteReplacement(str2));
    }
}
