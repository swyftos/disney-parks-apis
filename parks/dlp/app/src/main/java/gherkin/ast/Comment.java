package gherkin.ast;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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
