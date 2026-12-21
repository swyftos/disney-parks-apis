package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5574p4;

/* JADX INFO: compiled from: Tvc2WebViewScreenModule_ProvideTvc2WebViewActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class N7 implements p022b7.d<C5574p4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7 f37941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Y7.e> f37942b;

    public N7(L7 l10, p139k7.b<Y7.e> bVar) {
        this.f37941a = l10;
        this.f37942b = bVar;
    }

    public static N7 a(L7 l10, p139k7.b<Y7.e> bVar) {
        return new N7(l10, bVar);
    }

    public static C5574p4 c(L7 l10, Y7.e eVar) {
        return (C5574p4) p022b7.g.e(l10.b(eVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5574p4 get() {
        return c(this.f37941a, this.f37942b.get());
    }
}
