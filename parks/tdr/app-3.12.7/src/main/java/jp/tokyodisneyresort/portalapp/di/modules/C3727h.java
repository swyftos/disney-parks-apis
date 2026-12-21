package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationTicketServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3727h implements p022b7.d<AuthorizationTicketService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38166a;

    public C3727h(p139k7.b<Retrofit> bVar) {
        this.f38166a = bVar;
    }

    public static C3727h a(p139k7.b<Retrofit> bVar) {
        return new C3727h(bVar);
    }

    public static AuthorizationTicketService c(Retrofit retrofit) {
        return (AuthorizationTicketService) p022b7.g.e(C3664a.f38095a.g(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationTicketService get() {
        return c(this.f38166a.get());
    }
}
