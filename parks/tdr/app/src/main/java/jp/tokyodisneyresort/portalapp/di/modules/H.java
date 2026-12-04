package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideMobileOrderServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H implements p015f7.d<CtokenMobileOrderService> {
    private final p042o7.b<Retrofit> a;

    public H(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static H a(p042o7.b<Retrofit> bVar) {
        return new H(bVar);
    }

    public static CtokenMobileOrderService c(Retrofit retrofit) {
        return (CtokenMobileOrderService) p015f7.g.e(C1640a.a.G(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenMobileOrderService get() {
        return c(this.a.get());
    }
}
