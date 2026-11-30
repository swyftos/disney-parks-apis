package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.v> lobOffersSourceProvider;
    private final c module;

    private n(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.v> jVar) {
        this.module = cVar;
        this.lobOffersSourceProvider = jVar;
    }

    public static n a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.v> jVar) {
        return new n(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.v vVar) {
        return (CardSource) dl0.i.e(cVar.k(vVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.v) this.lobOffersSourceProvider.get());
    }
}
