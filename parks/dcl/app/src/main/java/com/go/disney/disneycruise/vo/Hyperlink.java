package com.go.disney.disneycruise.vo;

/* JADX INFO: loaded from: classes5.dex */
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
