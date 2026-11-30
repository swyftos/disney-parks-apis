package rp0;

import rp0.b;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b<T, B extends b<T, B>> extends e<T, B> {
    private a<?, ?> a;

    protected static a.C0004a c(byte[] bArr) {
        return new a.C0004a(bArr);
    }

    protected a<?, ?> b() {
        a<?, ?> aVar = this.a;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("origin == null");
    }

    public B d(byte[] bArr) {
        return (B) e(c(bArr));
    }

    protected B e(a<?, ?> aVar) {
        this.a = aVar;
        return a();
    }
}
