package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum vb6 {
    Text("Text"),
    Number("Number"),
    Phone("Phone"),
    Url("Url");

    public static final b26 Companion = new b26();
    private final String value;

    vb6(String str) {
        this.value = str;
    }

    public final String a() {
        return this.value;
    }
}
