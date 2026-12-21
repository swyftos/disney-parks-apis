package p049d8;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.LastModifiedOnlineCheckInService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlineCheckInService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: OnlineCheckInLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class o implements d<n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<OnlineCheckInService> f32857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<LastModifiedOnlineCheckInService> f32858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<ETagOnlineCheckInService> f32859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b<AuthorizationOnlineCheckInService> f32860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b<ClientAnalyticsService> f32861e;

    public o(b<OnlineCheckInService> bVar, b<LastModifiedOnlineCheckInService> bVar2, b<ETagOnlineCheckInService> bVar3, b<AuthorizationOnlineCheckInService> bVar4, b<ClientAnalyticsService> bVar5) {
        this.f32857a = bVar;
        this.f32858b = bVar2;
        this.f32859c = bVar3;
        this.f32860d = bVar4;
        this.f32861e = bVar5;
    }

    public static o a(b<OnlineCheckInService> bVar, b<LastModifiedOnlineCheckInService> bVar2, b<ETagOnlineCheckInService> bVar3, b<AuthorizationOnlineCheckInService> bVar4, b<ClientAnalyticsService> bVar5) {
        return new o(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static n c(OnlineCheckInService onlineCheckInService, LastModifiedOnlineCheckInService lastModifiedOnlineCheckInService, ETagOnlineCheckInService eTagOnlineCheckInService, AuthorizationOnlineCheckInService authorizationOnlineCheckInService, ClientAnalyticsService clientAnalyticsService) {
        return new n(onlineCheckInService, lastModifiedOnlineCheckInService, eTagOnlineCheckInService, authorizationOnlineCheckInService, clientAnalyticsService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c(this.f32857a.get(), this.f32858b.get(), this.f32859c.get(), this.f32860d.get(), this.f32861e.get());
    }
}
