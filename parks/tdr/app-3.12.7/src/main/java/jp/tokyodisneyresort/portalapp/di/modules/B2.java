package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5620y1;

/* JADX INFO: compiled from: LoginModule_ProvideLoginScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B2 implements p022b7.d<C5620y1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2 f37786a;

    public B2(A2 a10) {
        this.f37786a = a10;
    }

    public static B2 a(A2 a10) {
        return new B2(a10);
    }

    public static C5620y1 c(A2 a10) {
        return (C5620y1) p022b7.g.e(a10.a());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5620y1 get() {
        return c(this.f37786a);
    }
}
