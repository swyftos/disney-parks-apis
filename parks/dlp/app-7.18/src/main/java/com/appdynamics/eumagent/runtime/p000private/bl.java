package com.appdynamics.eumagent.runtime.p000private;

import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class bl {
    final String a;
    final byte[] b;
    final InputStream c;

    bl(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = null;
    }

    bl(String str, InputStream inputStream) {
        this.a = str;
        this.c = inputStream;
        this.b = null;
    }
}
