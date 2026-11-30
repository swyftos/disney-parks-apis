package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum aa0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    public static final uz Companion = new uz();
    private final String javaName;

    aa0(String str) {
        this.javaName = str;
    }

    public final String a() {
        return this.javaName;
    }
}
