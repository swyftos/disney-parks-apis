package p097h4;

import java.util.Set;
import p071f4.c;
import p071f4.g;
import p071f4.h;
import p071f4.i;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<c> f33967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f33968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f33969c;

    p(Set<c> set, o oVar, s sVar) {
        this.f33967a = set;
        this.f33968b = oVar;
        this.f33969c = sVar;
    }

    @Override // p071f4.i
    public <T> h<T> a(String str, Class<T> cls, c cVar, g<T, byte[]> gVar) {
        if (this.f33967a.contains(cVar)) {
            return new r(this.f33968b, str, cVar, gVar, this.f33969c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f33967a));
    }
}
