package com.google.zxing;

/* JADX INFO: loaded from: classes36.dex */
public abstract class b {
    private final j a;

    protected b(j jVar) {
        this.a = jVar;
    }

    public abstract b a(j jVar);

    public abstract qe0.b b() throws m;

    public abstract qe0.a c(int i, qe0.a aVar) throws m;

    public final int d() {
        return this.a.getHeight();
    }

    public final j e() {
        return this.a;
    }

    public final int f() {
        return this.a.getWidth();
    }
}
