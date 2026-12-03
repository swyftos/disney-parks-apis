package M7;

import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import p015f7.d;

/* JADX INFO: compiled from: ClientGeneralLogLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c implements d<b> {
    private final p042o7.b<ClientAnalyticsService> a;

    public c(p042o7.b<ClientAnalyticsService> bVar) {
        this.a = bVar;
    }

    public static c a(p042o7.b<ClientAnalyticsService> bVar) {
        return new c(bVar);
    }

    public static b c(ClientAnalyticsService clientAnalyticsService) {
        return new b(clientAnalyticsService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.a.get());
    }
}
