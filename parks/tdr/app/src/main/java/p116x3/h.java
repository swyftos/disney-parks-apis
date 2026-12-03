package p116x3;

import R3.b;
import S.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<g<?>, Object> f21392b = new b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void g(g<T> gVar, Object obj, MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        for (int i5 = 0; i5 < this.f21392b.getSize(); i5++) {
            g(this.f21392b.f(i5), this.f21392b.k(i5), messageDigest);
        }
    }

    public <T> T c(g<T> gVar) {
        return this.f21392b.containsKey(gVar) ? (T) this.f21392b.get(gVar) : gVar.c();
    }

    public void d(h hVar) {
        this.f21392b.g(hVar.f21392b);
    }

    public h e(g<?> gVar) {
        this.f21392b.remove(gVar);
        return this;
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f21392b.equals(((h) obj).f21392b);
        }
        return false;
    }

    public <T> h f(g<T> gVar, T t5) {
        this.f21392b.put(gVar, t5);
        return this;
    }

    @Override // p116x3.e
    public int hashCode() {
        return this.f21392b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f21392b + '}';
    }
}
