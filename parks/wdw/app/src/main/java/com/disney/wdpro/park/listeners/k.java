package com.disney.wdpro.park.listeners;

import com.squareup.otto.StickyEventBus;
import java.util.Set;

/* JADX INFO: loaded from: classes22.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<Set<o60.b>> subscriptionListsListenersProvider;

    private k(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.park.braze.c> jVar2, jm0.j<Set<o60.b>> jVar3) {
        this.busProvider = jVar;
        this.brazeHelperProvider = jVar2;
        this.subscriptionListsListenersProvider = jVar3;
    }

    public static k a(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.park.braze.c> jVar2, jm0.j<Set<o60.b>> jVar3) {
        return new k(jVar, jVar2, jVar3);
    }

    public static j c(StickyEventBus stickyEventBus, com.disney.wdpro.park.braze.c cVar, Set<o60.b> set) {
        return new j(stickyEventBus, cVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((StickyEventBus) this.busProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
