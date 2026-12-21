package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideMobileOrderServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H implements p022b7.d<CtokenMobileOrderService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37851a;

    public H(p139k7.b<Retrofit> bVar) {
        this.f37851a = bVar;
    }

    public static H a(p139k7.b<Retrofit> bVar) {
        return new H(bVar);
    }

    public static CtokenMobileOrderService c(Retrofit retrofit) {
        return (CtokenMobileOrderService) p022b7.g.e(C3664a.f38095a.G(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenMobileOrderService get() {
        return c(this.f37851a.get());
    }
}
