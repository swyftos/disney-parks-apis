package xg;

import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h implements f {
    private final androidx.collection.a<g<?>, Object> b = new sh.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(g<T> gVar, Object obj, MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            f((g) this.b.i(i), this.b.m(i), messageDigest);
        }
    }

    public <T> T c(g<T> gVar) {
        return this.b.containsKey(gVar) ? (T) this.b.get(gVar) : gVar.c();
    }

    public void d(h hVar) {
        this.b.j(hVar.b);
    }

    public <T> h e(g<T> gVar, T t) {
        this.b.put(gVar, t);
        return this;
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.b.equals(((h) obj).b);
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }
}
