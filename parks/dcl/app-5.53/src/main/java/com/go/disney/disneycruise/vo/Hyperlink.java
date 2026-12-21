package com.go.disney.disneycruise.vo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Hyperlink {
    private int end;
    private String label;
    private String link;
    private int start;

    public Hyperlink(String str, String str2, int i, int i2) {
        this.label = str;
        this.link = str2;
        this.start = i;
        this.end = i2;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLink() {
        return this.link;
    }

    public int getStart() {
        return this.start;
    }

    public int getEnd() {
        return this.end;
    }
}
