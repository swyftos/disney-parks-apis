package gherkin.ast;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public class DocString extends Node {
    private final String content;
    private final String contentType;

    public DocString(Location location, String str, String str2) {
        super(location);
        this.contentType = str;
        this.content = str2;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentType() {
        return this.contentType;
    }
}
