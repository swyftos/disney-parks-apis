package po;

import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l implements dl0.e<StickyEventBus> {
    private final dl0.j<Bus> busProvider;

    private l(dl0.j<Bus> jVar) {
        this.busProvider = jVar;
    }

    public static l a(dl0.j<Bus> jVar) {
        return new l(jVar);
    }

    public static StickyEventBus c(Bus bus) {
        return (StickyEventBus) dl0.i.e(c.i(bus));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public StickyEventBus get() {
        return c((Bus) this.busProvider.get());
    }
}
