package com.go.disney.disneycruise.athome.um;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclSubscriptionListsListener_Factory implements Factory<DclSubscriptionListsListener> {
    private final Provider<StickyEventBus> busProvider;

    private DclSubscriptionListsListener_Factory(Provider<StickyEventBus> busProvider) {
        this.busProvider = busProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclSubscriptionListsListener m476get() {
        return newInstance((StickyEventBus) this.busProvider.get());
    }

    public static DclSubscriptionListsListener_Factory create(Provider<StickyEventBus> busProvider) {
        return new DclSubscriptionListsListener_Factory(busProvider);
    }

    public static DclSubscriptionListsListener newInstance(StickyEventBus bus) {
        return new DclSubscriptionListsListener(bus);
    }
}
