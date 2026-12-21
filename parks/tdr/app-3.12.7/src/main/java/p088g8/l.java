package p088g8;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: PremierAccessLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class l implements d<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<CtokenPremierAccessService> f33717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<AuthorizationCtokenPremierAccessService> f33718b;

    public l(b<CtokenPremierAccessService> bVar, b<AuthorizationCtokenPremierAccessService> bVar2) {
        this.f33717a = bVar;
        this.f33718b = bVar2;
    }

    public static l a(b<CtokenPremierAccessService> bVar, b<AuthorizationCtokenPremierAccessService> bVar2) {
        return new l(bVar, bVar2);
    }

    public static k c(CtokenPremierAccessService ctokenPremierAccessService, AuthorizationCtokenPremierAccessService authorizationCtokenPremierAccessService) {
        return new k(ctokenPremierAccessService, authorizationCtokenPremierAccessService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.f33717a.get(), this.f33718b.get());
    }
}
