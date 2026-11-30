package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<ToggleViewDA.ToggleListener> listenerProvider;
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory(AtHomePreferenceCenterModule module, Provider<ToggleViewDA.ToggleListener> listenerProvider) {
        this.module = module;
        this.listenerProvider = listenerProvider;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideToggleViewDelegateAdapter(this.module, this.listenerProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory create(AtHomePreferenceCenterModule module, Provider<ToggleViewDA.ToggleListener> listenerProvider) {
        return new AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory(module, listenerProvider);
    }

    public static DelegateAdapter<?, ?> provideToggleViewDelegateAdapter(AtHomePreferenceCenterModule instance, ToggleViewDA.ToggleListener listener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideToggleViewDelegateAdapter(listener));
    }
}
