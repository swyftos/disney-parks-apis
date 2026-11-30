package com.google.zxing;

/* JADX INFO: loaded from: classes36.dex */
public final class c {
    private final b a;
    private qe0.b b;

    public c(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.a = bVar;
    }

    public qe0.b a() throws m {
        if (this.b == null) {
            this.b = this.a.b();
        }
        return this.b;
    }

    public qe0.a b(int i, qe0.a aVar) throws m {
        return this.a.c(i, aVar);
    }

    public int c() {
        return this.a.d();
    }

    public int d() {
        return this.a.f();
    }

    public boolean e() {
        return this.a.e().isRotateSupported();
    }

    public c f() {
        return new c(this.a.a(this.a.e().rotateCounterClockwise()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (m unused) {
            return "";
        }
    }
}
