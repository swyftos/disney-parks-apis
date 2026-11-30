package com.microblink.blinkcard.entities.recognizers;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class SignedPayload {
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    @Keep
    public SignedPayload(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public boolean d() {
        String str = this.a;
        return str == null || this.c == null || this.b == null || str.isEmpty() || this.c.isEmpty() || this.b.isEmpty();
    }
}
