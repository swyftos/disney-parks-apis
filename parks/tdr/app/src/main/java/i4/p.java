package i4;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class p implements g4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<g4.c> f17804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f17805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f17806c;

    p(Set<g4.c> set, o oVar, s sVar) {
        this.f17804a = set;
        this.f17805b = oVar;
        this.f17806c = sVar;
    }

    @Override // g4.i
    public <T> g4.h<T> a(String str, Class<T> cls, g4.c cVar, g4.g<T, byte[]> gVar) {
        if (this.f17804a.contains(cVar)) {
            return new r(this.f17805b, str, cVar, gVar, this.f17806c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f17804a));
    }
}
