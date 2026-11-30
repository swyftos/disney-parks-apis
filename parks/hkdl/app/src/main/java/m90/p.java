package m90;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class p implements k90.i {
    private final Set<k90.c> a;
    private final o b;
    private final s c;

    p(Set<k90.c> set, o oVar, s sVar) {
        this.a = set;
        this.b = oVar;
        this.c = sVar;
    }

    @Override // k90.i
    public <T> k90.h<T> a(String str, Class<T> cls, k90.c cVar, k90.g<T, byte[]> gVar) {
        if (this.a.contains(cVar)) {
            return new r(this.b, str, cVar, gVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.a));
    }
}
