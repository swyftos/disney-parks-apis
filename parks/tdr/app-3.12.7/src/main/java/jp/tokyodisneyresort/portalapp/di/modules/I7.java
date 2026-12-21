package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5568o4;

/* JADX INFO: compiled from: TpsWebViewScreenModule_ProvideTpsWebViewActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I7 implements p022b7.d<C5568o4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H7 f37873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p244s8.a> f37874b;

    public I7(H7 h10, p139k7.b<p244s8.a> bVar) {
        this.f37873a = h10;
        this.f37874b = bVar;
    }

    public static I7 a(H7 h10, p139k7.b<p244s8.a> bVar) {
        return new I7(h10, bVar);
    }

    public static C5568o4 c(H7 h10, p244s8.a aVar) {
        return (C5568o4) p022b7.g.e(h10.a(aVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5568o4 get() {
        return c(this.f37873a, this.f37874b.get());
    }
}
