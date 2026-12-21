package p291w3;

import Q3.b;
import S.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<g<?>, Object> f57968b = new b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void g(g<T> gVar, Object obj, MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f57968b.getSize(); i10++) {
            g(this.f57968b.f(i10), this.f57968b.j(i10), messageDigest);
        }
    }

    public <T> T c(g<T> gVar) {
        return this.f57968b.containsKey(gVar) ? (T) this.f57968b.get(gVar) : gVar.c();
    }

    public void d(h hVar) {
        this.f57968b.g(hVar.f57968b);
    }

    public h e(g<?> gVar) {
        this.f57968b.remove(gVar);
        return this;
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f57968b.equals(((h) obj).f57968b);
        }
        return false;
    }

    public <T> h f(g<T> gVar, T t10) {
        this.f57968b.put(gVar, t10);
        return this;
    }

    @Override // p291w3.e
    public int hashCode() {
        return this.f57968b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f57968b + '}';
    }
}
