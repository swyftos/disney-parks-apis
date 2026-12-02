package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1801s implements p015f7.d<CtokenTicketService> {
    private final p042o7.b<Retrofit> a;

    public C1801s(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1801s a(p042o7.b<Retrofit> bVar) {
        return new C1801s(bVar);
    }

    public static CtokenTicketService c(Retrofit retrofit) {
        return (CtokenTicketService) p015f7.g.e(C1640a.a.r(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenTicketService get() {
        return c(this.a.get());
    }
}
