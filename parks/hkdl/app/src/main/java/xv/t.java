package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.n> dashboardOrderingSourceProvider;
    private final c module;

    private t(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.n> jVar) {
        this.module = cVar;
        this.dashboardOrderingSourceProvider = jVar;
    }

    public static t a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.n> jVar) {
        return new t(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.n nVar) {
        return (CardSource) dl0.i.e(cVar.q(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.n) this.dashboardOrderingSourceProvider.get());
    }
}
