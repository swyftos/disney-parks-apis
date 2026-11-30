package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c {
    private final b a;
    private ce0.b b;

    public c(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.a = bVar;
    }

    public ce0.b a() throws m {
        if (this.b == null) {
            this.b = this.a.b();
        }
        return this.b;
    }

    public ce0.a b(int i, ce0.a aVar) throws m {
        return this.a.c(i, aVar);
    }

    public int c() {
        return this.a.d();
    }

    public int d() {
        return this.a.f();
    }

    public boolean e() {
        return this.a.e().f();
    }

    public c f() {
        return new c(this.a.a(this.a.e().g()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (m unused) {
            return "";
        }
    }
}
