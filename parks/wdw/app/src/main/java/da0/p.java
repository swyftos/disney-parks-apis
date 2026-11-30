package da0;

import java.util.Set;

/* JADX INFO: loaded from: classes30.dex */
final class p implements ba0.i {
    private final Set<ba0.c> a;
    private final o b;
    private final s c;

    p(Set<ba0.c> set, o oVar, s sVar) {
        this.a = set;
        this.b = oVar;
        this.c = sVar;
    }

    @Override // ba0.i
    public <T> ba0.h<T> a(String str, Class<T> cls, ba0.c cVar, ba0.g<T, byte[]> gVar) {
        if (this.a.contains(cVar)) {
            return new r(this.b, str, cVar, gVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.a));
    }
}
