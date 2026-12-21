package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5602u3;

/* JADX INFO: compiled from: NicknameChangeScreenModule_ProvideChangeNicknameScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Y3 implements p022b7.d<C5602u3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X3 f38067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p205p8.C> f38068b;

    public Y3(X3 x10, p139k7.b<p205p8.C> bVar) {
        this.f38067a = x10;
        this.f38068b = bVar;
    }

    public static Y3 a(X3 x10, p139k7.b<p205p8.C> bVar) {
        return new Y3(x10, bVar);
    }

    public static C5602u3 c(X3 x10, p205p8.C c10) {
        return (C5602u3) p022b7.g.e(x10.a(c10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5602u3 get() {
        return c(this.f38067a, this.f38068b.get());
    }
}
