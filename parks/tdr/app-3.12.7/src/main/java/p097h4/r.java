package p097h4;

import p071f4.c;
import p071f4.d;
import p071f4.g;
import p071f4.h;
import p071f4.j;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class r<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f33970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f33972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g<T, byte[]> f33973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f33974e;

    r(o oVar, String str, c cVar, g<T, byte[]> gVar, s sVar) {
        this.f33970a = oVar;
        this.f33971b = str;
        this.f33972c = cVar;
        this.f33973d = gVar;
        this.f33974e = sVar;
    }

    @Override // p071f4.h
    public void a(d<T> dVar, j jVar) {
        this.f33974e.a(n.a().e(this.f33970a).c(dVar).f(this.f33971b).d(this.f33973d).b(this.f33972c).a(), jVar);
    }

    @Override // p071f4.h
    public void b(d<T> dVar) {
        a(dVar, new j() { // from class: h4.q
            @Override // p071f4.j
            public final void a(Exception exc) {
                r.c(exc);
            }
        });
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}
