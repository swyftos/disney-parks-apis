package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.x> loginSourceProvider;
    private final c module;

    private o(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.x> jVar) {
        this.module = cVar;
        this.loginSourceProvider = jVar;
    }

    public static o a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.x> jVar) {
        return new o(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.x xVar) {
        return (CardSource) dl0.i.e(cVar.l(xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.x) this.loginSourceProvider.get());
    }
}
