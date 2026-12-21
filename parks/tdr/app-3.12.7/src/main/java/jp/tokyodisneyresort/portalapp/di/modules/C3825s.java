package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3825s implements p022b7.d<CtokenTicketService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38264a;

    public C3825s(p139k7.b<Retrofit> bVar) {
        this.f38264a = bVar;
    }

    public static C3825s a(p139k7.b<Retrofit> bVar) {
        return new C3825s(bVar);
    }

    public static CtokenTicketService c(Retrofit retrofit) {
        return (CtokenTicketService) p022b7.g.e(C3664a.f38095a.r(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenTicketService get() {
        return c(this.f38264a.get());
    }
}
