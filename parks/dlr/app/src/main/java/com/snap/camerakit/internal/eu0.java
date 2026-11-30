package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum eu0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String protocol;

    eu0(String str) {
        this.protocol = str;
    }

    public static eu0 a(String str) throws IOException {
        eu0 eu0Var = HTTP_1_0;
        if (str.equals(eu0Var.protocol)) {
            return eu0Var;
        }
        eu0 eu0Var2 = HTTP_1_1;
        if (str.equals(eu0Var2.protocol)) {
            return eu0Var2;
        }
        eu0 eu0Var3 = HTTP_2;
        if (str.equals(eu0Var3.protocol)) {
            return eu0Var3;
        }
        eu0 eu0Var4 = SPDY_3;
        if (str.equals(eu0Var4.protocol)) {
            return eu0Var4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.protocol;
    }
}
