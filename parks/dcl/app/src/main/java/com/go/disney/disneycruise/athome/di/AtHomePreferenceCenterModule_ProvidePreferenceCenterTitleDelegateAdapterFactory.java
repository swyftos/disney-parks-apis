package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterTitleDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterTitleDelegateAdapterFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return providePreferenceCenterTitleDelegateAdapter(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterTitleDelegateAdapterFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterTitleDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> providePreferenceCenterTitleDelegateAdapter(AtHomePreferenceCenterModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterTitleDelegateAdapter());
    }
}
