package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.PaymentService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvidePaymentServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M implements p015f7.d<PaymentService> {
    private final p042o7.b<Retrofit> a;

    public M(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static M a(p042o7.b<Retrofit> bVar) {
        return new M(bVar);
    }

    public static PaymentService c(Retrofit retrofit) {
        return (PaymentService) p015f7.g.e(C1640a.a.L(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PaymentService get() {
        return c(this.a.get());
    }
}
