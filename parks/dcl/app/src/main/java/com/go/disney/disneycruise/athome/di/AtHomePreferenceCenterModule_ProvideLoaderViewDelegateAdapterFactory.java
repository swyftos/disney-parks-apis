package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideLoaderViewDelegateAdapter(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> provideLoaderViewDelegateAdapter(AtHomePreferenceCenterModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideLoaderViewDelegateAdapter());
    }
}
