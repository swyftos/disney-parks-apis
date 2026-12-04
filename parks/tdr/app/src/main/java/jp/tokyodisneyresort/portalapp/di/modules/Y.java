package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.TicketService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y implements p015f7.d<TicketService> {
    private final p042o7.b<Retrofit> a;

    public Y(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static Y a(p042o7.b<Retrofit> bVar) {
        return new Y(bVar);
    }

    public static TicketService c(Retrofit retrofit) {
        return (TicketService) p015f7.g.e(C1640a.a.W(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketService get() {
        return c(this.a.get());
    }
}
