package ug;

import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i implements f {
    private final androidx.collection.a<h<?>, Object> b = new ph.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void g(h<T> hVar, Object obj, MessageDigest messageDigest) {
        hVar.g(obj, messageDigest);
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            g((h) this.b.i(i), this.b.m(i), messageDigest);
        }
    }

    public <T> T c(h<T> hVar) {
        return this.b.containsKey(hVar) ? (T) this.b.get(hVar) : hVar.c();
    }

    public void d(i iVar) {
        this.b.j(iVar.b);
    }

    public i e(h<?> hVar) {
        this.b.remove(hVar);
        return this;
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.b.equals(((i) obj).b);
        }
        return false;
    }

    public <T> i f(h<T> hVar, T t) {
        this.b.put(hVar, t);
        return this;
    }

    @Override // ug.f
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }
}
