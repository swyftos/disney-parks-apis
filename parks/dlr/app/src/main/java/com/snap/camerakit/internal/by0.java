package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class by0 {
    public static final String a(byte[] bArr) {
        vc0.j(bArr, "<this>");
        return new String(bArr, hn0.a);
    }

    public static final byte[] b(String str) {
        vc0.j(str, "<this>");
        byte[] bytes = str.getBytes(hn0.a);
        vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
