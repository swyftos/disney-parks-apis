package gherkin.ast;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Comment extends Node {
    private final String text;

    public Comment(Location location, String str) {
        super(location);
        this.text = str;
    }

    public String getText() {
        return this.text;
    }
}
