package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.e> dpaSourceProvider;
    private final c module;

    private g(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.e> jVar) {
        this.module = cVar;
        this.dpaSourceProvider = jVar;
    }

    public static g a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.e> jVar) {
        return new g(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.e eVar) {
        return (CardSource) dl0.i.e(cVar.d(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.e) this.dpaSourceProvider.get());
    }
}
