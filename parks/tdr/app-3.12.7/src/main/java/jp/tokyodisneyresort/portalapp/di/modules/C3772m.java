package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenIfNeedTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3772m implements p022b7.d<CtokenIfNeedTicketService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38207a;

    public C3772m(p139k7.b<Retrofit> bVar) {
        this.f38207a = bVar;
    }

    public static C3772m a(p139k7.b<Retrofit> bVar) {
        return new C3772m(bVar);
    }

    public static CtokenIfNeedTicketService c(Retrofit retrofit) {
        return (CtokenIfNeedTicketService) p022b7.g.e(C3664a.f38095a.l(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenIfNeedTicketService get() {
        return c(this.f38207a.get());
    }
}
