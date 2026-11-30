package com.disney.wdpro.commons;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class TakeOverManager_Factory implements Factory<TakeOverManager> {
    private final Provider<TakeOverManager.TakeOverActions> actionsProvider;
    private final Provider<Bus> busProvider;

    public TakeOverManager_Factory(Provider<TakeOverManager.TakeOverActions> provider, Provider<Bus> provider2) {
        this.actionsProvider = provider;
        this.busProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TakeOverManager m422get() {
        return provideInstance(this.actionsProvider, this.busProvider);
    }

    public static TakeOverManager provideInstance(Provider<TakeOverManager.TakeOverActions> provider, Provider<Bus> provider2) {
        return new TakeOverManager((TakeOverManager.TakeOverActions) provider.get(), (Bus) provider2.get());
    }

    public static TakeOverManager_Factory create(Provider<TakeOverManager.TakeOverActions> provider, Provider<Bus> provider2) {
        return new TakeOverManager_Factory(provider, provider2);
    }

    public static TakeOverManager newTakeOverManager(TakeOverManager.TakeOverActions takeOverActions, Bus bus) {
        return new TakeOverManager(takeOverActions, bus);
    }
}
