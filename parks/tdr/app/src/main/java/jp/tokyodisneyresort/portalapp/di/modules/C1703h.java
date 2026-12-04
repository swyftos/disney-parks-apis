package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1703h implements p015f7.d<AuthorizationTicketService> {
    private final p042o7.b<Retrofit> a;

    public C1703h(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1703h a(p042o7.b<Retrofit> bVar) {
        return new C1703h(bVar);
    }

    public static AuthorizationTicketService c(Retrofit retrofit) {
        return (AuthorizationTicketService) p015f7.g.e(C1640a.a.g(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationTicketService get() {
        return c(this.a.get());
    }
}
