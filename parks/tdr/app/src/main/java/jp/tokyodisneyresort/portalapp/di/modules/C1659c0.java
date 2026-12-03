package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.VeriTransService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideVeriTransServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1659c0 implements p015f7.d<VeriTransService> {
    private final p042o7.b<Retrofit> a;

    public C1659c0(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1659c0 a(p042o7.b<Retrofit> bVar) {
        return new C1659c0(bVar);
    }

    public static VeriTransService c(Retrofit retrofit) {
        return (VeriTransService) p015f7.g.e(C1640a.a.a0(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VeriTransService get() {
        return c(this.a.get());
    }
}
