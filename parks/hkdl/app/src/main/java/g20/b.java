package g20;

import com.squareup.otto.StickyEventBus;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<a> {
    private final j<StickyEventBus> busProvider;
    private final j<b20.b> finderConfigurationProvider;

    private b(j<StickyEventBus> jVar, j<b20.b> jVar2) {
        this.busProvider = jVar;
        this.finderConfigurationProvider = jVar2;
    }

    public static b a(j<StickyEventBus> jVar, j<b20.b> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(StickyEventBus stickyEventBus, b20.b bVar) {
        return new a(stickyEventBus, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((StickyEventBus) this.busProvider.get(), (b20.b) this.finderConfigurationProvider.get());
    }
}
