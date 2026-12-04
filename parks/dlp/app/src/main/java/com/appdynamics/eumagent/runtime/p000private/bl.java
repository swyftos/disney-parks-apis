package com.appdynamics.eumagent.runtime.p000private;

import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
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
