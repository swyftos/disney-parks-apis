package h8;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;

/* JADX INFO: compiled from: PremierAccessLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class l implements p015f7.d<k> {
    private final p042o7.b<CtokenPremierAccessService> a;
    private final p042o7.b<AuthorizationCtokenPremierAccessService> b;

    public l(p042o7.b<CtokenPremierAccessService> bVar, p042o7.b<AuthorizationCtokenPremierAccessService> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static l a(p042o7.b<CtokenPremierAccessService> bVar, p042o7.b<AuthorizationCtokenPremierAccessService> bVar2) {
        return new l(bVar, bVar2);
    }

    public static k c(CtokenPremierAccessService ctokenPremierAccessService, AuthorizationCtokenPremierAccessService authorizationCtokenPremierAccessService) {
        return new k(ctokenPremierAccessService, authorizationCtokenPremierAccessService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.a.get(), this.b.get());
    }
}
