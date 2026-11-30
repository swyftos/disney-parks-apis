package y30;

import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements e<a> {
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;

    private b(j<StickyEventBus> jVar, j<com.disney.wdpro.park.finder.b> jVar2) {
        this.busProvider = jVar;
        this.finderConfigurationProvider = jVar2;
    }

    public static b a(j<StickyEventBus> jVar, j<com.disney.wdpro.park.finder.b> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(StickyEventBus stickyEventBus, com.disney.wdpro.park.finder.b bVar) {
        return new a(stickyEventBus, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((StickyEventBus) this.busProvider.get(), (com.disney.wdpro.park.finder.b) this.finderConfigurationProvider.get());
    }
}
