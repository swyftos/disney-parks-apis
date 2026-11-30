package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements dl0.e<CardSource> {
    private final c module;
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.a0> multiVideoSourceProvider;

    private s(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.a0> jVar) {
        this.module = cVar;
        this.multiVideoSourceProvider = jVar;
    }

    public static s a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.a0> jVar) {
        return new s(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.a0 a0Var) {
        return (CardSource) dl0.i.e(cVar.p(a0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.a0) this.multiVideoSourceProvider.get());
    }
}
