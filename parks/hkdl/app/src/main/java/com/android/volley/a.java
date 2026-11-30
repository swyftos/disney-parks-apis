package com.android.volley;

import android.content.Intent;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a extends u {
    private Intent c;

    public a() {
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.c != null ? "User needs to (re)enter credentials." : super.getMessage();
    }

    public a(k kVar) {
        super(kVar);
    }
}
