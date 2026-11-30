package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r implements dl0.e<CardSource> {
    private final dl0.j<gw.a> mobileOrderCardDataSourceProvider;
    private final c module;

    private r(c cVar, dl0.j<gw.a> jVar) {
        this.module = cVar;
        this.mobileOrderCardDataSourceProvider = jVar;
    }

    public static r a(c cVar, dl0.j<gw.a> jVar) {
        return new r(cVar, jVar);
    }

    public static CardSource c(c cVar, gw.a aVar) {
        return (CardSource) dl0.i.e(cVar.o(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (gw.a) this.mobileOrderCardDataSourceProvider.get());
    }
}
