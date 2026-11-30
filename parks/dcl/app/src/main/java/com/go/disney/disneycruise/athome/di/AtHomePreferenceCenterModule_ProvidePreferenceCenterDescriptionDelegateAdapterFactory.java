package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterDescriptionDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterDescriptionDelegateAdapterFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return providePreferenceCenterDescriptionDelegateAdapter(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterDescriptionDelegateAdapterFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterDescriptionDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> providePreferenceCenterDescriptionDelegateAdapter(AtHomePreferenceCenterModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterDescriptionDelegateAdapter());
    }
}
