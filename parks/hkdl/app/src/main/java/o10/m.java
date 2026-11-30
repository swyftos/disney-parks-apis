package o10;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<c> clientCardSourcesProvider;
    private final dl0.j<k> onboardingManagerProvider;
    private final dl0.j<x> timeProvider;

    private m(dl0.j<bp.a> jVar, dl0.j<k> jVar2, dl0.j<x> jVar3, dl0.j<c> jVar4) {
        this.appVersionUtilsProvider = jVar;
        this.onboardingManagerProvider = jVar2;
        this.timeProvider = jVar3;
        this.clientCardSourcesProvider = jVar4;
    }

    public static m a(dl0.j<bp.a> jVar, dl0.j<k> jVar2, dl0.j<x> jVar3, dl0.j<c> jVar4) {
        return new m(jVar, jVar2, jVar3, jVar4);
    }

    public static l c(bp.a aVar, k kVar, x xVar, c cVar) {
        return new l(aVar, kVar, xVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((bp.a) this.appVersionUtilsProvider.get(), (k) this.onboardingManagerProvider.get(), (x) this.timeProvider.get(), (c) this.clientCardSourcesProvider.get());
    }
}
