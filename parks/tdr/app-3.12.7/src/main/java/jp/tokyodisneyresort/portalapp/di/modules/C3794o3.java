package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5488b2;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideTicketSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3794o3 implements p022b7.d<p309x8.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3758k3 f38221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<C5488b2> f38222b;

    public C3794o3(C3758k3 c3758k3, p139k7.b<C5488b2> bVar) {
        this.f38221a = c3758k3;
        this.f38222b = bVar;
    }

    public static C3794o3 a(C3758k3 c3758k3, p139k7.b<C5488b2> bVar) {
        return new C3794o3(c3758k3, bVar);
    }

    public static p309x8.b c(C3758k3 c3758k3, C5488b2 c5488b2) {
        return (p309x8.b) p022b7.g.e(c3758k3.c(c5488b2));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p309x8.b get() {
        return c(this.f38221a, this.f38222b.get());
    }
}
