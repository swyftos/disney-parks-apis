package ed0;

/* JADX INFO: loaded from: classes8.dex */
abstract class g {
    static final g b = new e(null, 0, 0);
    private final g a;

    g(g gVar) {
        this.a = gVar;
    }

    final g a(int i, int i2) {
        return new e(this, i, i2);
    }

    final g b(int i, int i2) {
        return new b(this, i, i2);
    }

    abstract void c(id0.a aVar, byte[] bArr);

    final g d() {
        return this.a;
    }
}
