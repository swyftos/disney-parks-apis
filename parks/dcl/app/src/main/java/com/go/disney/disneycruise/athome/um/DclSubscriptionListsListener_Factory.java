package com.go.disney.disneycruise.athome.um;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclSubscriptionListsListener_Factory implements Factory<DclSubscriptionListsListener> {
    private final Provider<StickyEventBus> busProvider;

    private DclSubscriptionListsListener_Factory(Provider<StickyEventBus> busProvider) {
        this.busProvider = busProvider;
    }

    @Override // javax.inject.Provider
    public DclSubscriptionListsListener get() {
        return newInstance(this.busProvider.get());
    }

    public static DclSubscriptionListsListener_Factory create(Provider<StickyEventBus> busProvider) {
        return new DclSubscriptionListsListener_Factory(busProvider);
    }

    public static DclSubscriptionListsListener newInstance(StickyEventBus bus) {
        return new DclSubscriptionListsListener(bus);
    }
}
