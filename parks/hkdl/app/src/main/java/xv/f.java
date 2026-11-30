package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.c> countdownSourceProvider;
    private final c module;

    private f(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.c> jVar) {
        this.module = cVar;
        this.countdownSourceProvider = jVar;
    }

    public static f a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.c> jVar) {
        return new f(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.c cVar2) {
        return (CardSource) dl0.i.e(cVar.c(cVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.c) this.countdownSourceProvider.get());
    }
}
