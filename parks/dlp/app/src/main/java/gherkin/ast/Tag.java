package gherkin.ast;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public class Tag extends Node {
    private final String name;

    public Tag(Location location, String str) {
        super(location);
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
