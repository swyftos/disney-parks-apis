package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<CardSource> {
    private final dl0.j<com.disney.wdpro.park.dashboard.sources.a> carouselCTAsDataSourceProvider;
    private final c module;

    private e(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.a> jVar) {
        this.module = cVar;
        this.carouselCTAsDataSourceProvider = jVar;
    }

    public static e a(c cVar, dl0.j<com.disney.wdpro.park.dashboard.sources.a> jVar) {
        return new e(cVar, jVar);
    }

    public static CardSource c(c cVar, com.disney.wdpro.park.dashboard.sources.a aVar) {
        return (CardSource) dl0.i.e(cVar.b(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.sources.a) this.carouselCTAsDataSourceProvider.get());
    }
}
