package m20;

import c10.c;
import com.squareup.otto.StickyEventBus;
import dl0.e;
import dl0.j;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<a> {
    private final j<c> brazeHelperProvider;
    private final j<StickyEventBus> busProvider;
    private final j<Set<q60.b>> subscriptionListsListenersProvider;

    private b(j<StickyEventBus> jVar, j<c> jVar2, j<Set<q60.b>> jVar3) {
        this.busProvider = jVar;
        this.brazeHelperProvider = jVar2;
        this.subscriptionListsListenersProvider = jVar3;
    }

    public static b a(j<StickyEventBus> jVar, j<c> jVar2, j<Set<q60.b>> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(StickyEventBus stickyEventBus, c cVar, Set<q60.b> set) {
        return new a(stickyEventBus, cVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((StickyEventBus) this.busProvider.get(), (c) this.brazeHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
