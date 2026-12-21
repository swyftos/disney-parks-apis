package gherkin.ast;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class TableCell extends Node {
    private final String value;

    public TableCell(Location location, String str) {
        super(location);
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
