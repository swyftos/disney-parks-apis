package com.disney.wdpro.wayfinding.model;

/* JADX INFO: loaded from: classes30.dex */
public enum g {
    WALKING("walking"),
    TRANSIT("transit");

    private String text;

    g(String str) {
        this.text = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }
}
