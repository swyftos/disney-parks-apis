package com.google.firebase.installations;

import ec0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class d extends j {
    private final a a;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public d(a aVar) {
        this.a = aVar;
    }

    public d(String str, a aVar) {
        super(str);
        this.a = aVar;
    }
}
