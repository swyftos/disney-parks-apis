package com.android.volley;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class u extends Exception {
    public final k a;
    private long b;

    public u() {
        this.a = null;
    }

    void a(long j) {
        this.b = j;
    }

    public u(k kVar) {
        this.a = kVar;
    }

    public u(Throwable th) {
        super(th);
        this.a = null;
    }
}
