package v80;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class p implements t80.i {
    private final Set<t80.c> a;
    private final o b;
    private final s c;

    p(Set<t80.c> set, o oVar, s sVar) {
        this.a = set;
        this.b = oVar;
        this.c = sVar;
    }

    @Override // t80.i
    public <T> t80.h<T> a(String str, Class<T> cls, t80.c cVar, t80.g<T, byte[]> gVar) {
        if (this.a.contains(cVar)) {
            return new r(this.b, str, cVar, gVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.a));
    }
}
