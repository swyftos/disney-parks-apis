package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.p> doubleCardSourceProvider;
    private final c module;

    private j(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.p> jVar) {
        this.module = cVar;
        this.doubleCardSourceProvider = jVar;
    }

    public static j a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.p> jVar) {
        return new j(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.p pVar) {
        return (CardSource) dl0.i.e(cVar.g(pVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.p) this.doubleCardSourceProvider.get());
    }
}
