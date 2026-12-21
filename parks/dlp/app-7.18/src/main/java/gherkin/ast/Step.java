package gherkin.ast;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Step extends Node {
    private final Node argument;
    private final String keyword;
    private final String text;

    public Step(Location location, String str, String str2, Node node) {
        super(location);
        this.keyword = str;
        this.text = str2;
        this.argument = node;
    }

    public String getText() {
        return this.text;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public Node getArgument() {
        return this.argument;
    }
}
