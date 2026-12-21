package gherkin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class TokenFormatterBuilder implements Parser.Builder<String> {
    private final TokenFormatter formatter = new TokenFormatter();
    private final StringBuilder tokensTextBuilder = new StringBuilder();

    @Override // gherkin.Parser.Builder
    public void endRule(Parser.RuleType ruleType) {
    }

    @Override // gherkin.Parser.Builder
    public void reset() {
    }

    @Override // gherkin.Parser.Builder
    public void startRule(Parser.RuleType ruleType) {
    }

    @Override // gherkin.Parser.Builder
    public void build(Token token) {
        StringBuilder sb = this.tokensTextBuilder;
        sb.append(this.formatter.formatToken(token));
        sb.append("\n");
    }

    @Override // gherkin.Parser.Builder
    public String getResult() {
        return this.tokensTextBuilder.toString();
    }
}
