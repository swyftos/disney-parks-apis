package cucumber.runtime.snippets;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class FunctionNameGenerator {
    private static final Character SUBST = ' ';
    private final Concatenator concatenator;

    public FunctionNameGenerator(Concatenator concatenator) {
        this.concatenator = concatenator;
    }

    public String generateFunctionName(String str) {
        return this.concatenator.concatenate(removeIllegalCharacters(str).trim().split("\\s"));
    }

    private String removeIllegalCharacters(String str) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Cannot create function name from empty sentence");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.isJavaIdentifierStart(str.charAt(0)) ? str.charAt(0) : SUBST.charValue());
        for (int i = 1; i < str.length(); i++) {
            if (Character.isJavaIdentifierPart(str.charAt(i))) {
                sb.append(str.charAt(i));
            } else {
                char cCharAt = sb.charAt(sb.length() - 1);
                Character ch = SUBST;
                if (cCharAt != ch.charValue() && i != str.length() - 1) {
                    sb.append(ch);
                }
            }
        }
        return sb.toString();
    }
}
