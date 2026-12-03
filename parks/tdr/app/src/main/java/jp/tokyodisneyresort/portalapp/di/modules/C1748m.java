package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenIfNeedTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1748m implements p015f7.d<CtokenIfNeedTicketService> {
    private final p042o7.b<Retrofit> a;

    public C1748m(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1748m a(p042o7.b<Retrofit> bVar) {
        return new C1748m(bVar);
    }

    public static CtokenIfNeedTicketService c(Retrofit retrofit) {
        return (CtokenIfNeedTicketService) p015f7.g.e(C1640a.a.l(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenIfNeedTicketService get() {
        return c(this.a.get());
    }
}
