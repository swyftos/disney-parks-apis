package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5528i0;

/* JADX INFO: compiled from: FastPassCancelScreenModule_ProvideFastPassCancelScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q1 implements p022b7.d<C5528i0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O1 f37965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<R7.l> f37966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p101h8.h> f37967c;

    public Q1(O1 o10, p139k7.b<R7.l> bVar, p139k7.b<p101h8.h> bVar2) {
        this.f37965a = o10;
        this.f37966b = bVar;
        this.f37967c = bVar2;
    }

    public static Q1 a(O1 o10, p139k7.b<R7.l> bVar, p139k7.b<p101h8.h> bVar2) {
        return new Q1(o10, bVar, bVar2);
    }

    public static C5528i0 c(O1 o10, R7.l lVar, p101h8.h hVar) {
        return (C5528i0) p022b7.g.e(o10.b(lVar, hVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5528i0 get() {
        return c(this.f37965a, this.f37966b.get(), this.f37967c.get());
    }
}
