package e8;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlineCheckInService;

/* JADX INFO: compiled from: OnlineCheckInLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class o implements p015f7.d<n> {
    private final p042o7.b<OnlineCheckInService> a;
    private final p042o7.b<LastModifiedOnlineCheckInService> b;
    private final p042o7.b<ETagOnlineCheckInService> c;
    private final p042o7.b<AuthorizationOnlineCheckInService> d;
    private final p042o7.b<ClientAnalyticsService> e;

    public o(p042o7.b<OnlineCheckInService> bVar, p042o7.b<LastModifiedOnlineCheckInService> bVar2, p042o7.b<ETagOnlineCheckInService> bVar3, p042o7.b<AuthorizationOnlineCheckInService> bVar4, p042o7.b<ClientAnalyticsService> bVar5) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = bVar5;
    }

    public static o a(p042o7.b<OnlineCheckInService> bVar, p042o7.b<LastModifiedOnlineCheckInService> bVar2, p042o7.b<ETagOnlineCheckInService> bVar3, p042o7.b<AuthorizationOnlineCheckInService> bVar4, p042o7.b<ClientAnalyticsService> bVar5) {
        return new o(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static n c(OnlineCheckInService onlineCheckInService, LastModifiedOnlineCheckInService lastModifiedOnlineCheckInService, ETagOnlineCheckInService eTagOnlineCheckInService, AuthorizationOnlineCheckInService authorizationOnlineCheckInService, ClientAnalyticsService clientAnalyticsService) {
        return new n(onlineCheckInService, lastModifiedOnlineCheckInService, eTagOnlineCheckInService, authorizationOnlineCheckInService, clientAnalyticsService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
