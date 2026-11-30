package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v implements dl0.e<CardSource> {
    private final c module;
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.g0> videoSourceProvider;

    private v(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.g0> jVar) {
        this.module = cVar;
        this.videoSourceProvider = jVar;
    }

    public static v a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.g0> jVar) {
        return new v(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.g0 g0Var) {
        return (CardSource) dl0.i.e(cVar.s(g0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.g0) this.videoSourceProvider.get());
    }
}
