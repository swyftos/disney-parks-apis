package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<ToggleViewDA.ToggleListener> listenerProvider;
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory(AtHomePreferenceCenterModule module, Provider<ToggleViewDA.ToggleListener> listenerProvider) {
        this.module = module;
        this.listenerProvider = listenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m304get() {
        return provideToggleViewDelegateAdapter(this.module, (ToggleViewDA.ToggleListener) this.listenerProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory create(AtHomePreferenceCenterModule module, Provider<ToggleViewDA.ToggleListener> listenerProvider) {
        return new AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory(module, listenerProvider);
    }

    public static DelegateAdapter<?, ?> provideToggleViewDelegateAdapter(AtHomePreferenceCenterModule instance, ToggleViewDA.ToggleListener listener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideToggleViewDelegateAdapter(listener));
    }
}
