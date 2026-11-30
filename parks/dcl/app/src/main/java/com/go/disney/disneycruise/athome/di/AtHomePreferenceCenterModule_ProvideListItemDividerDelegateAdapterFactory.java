package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideListItemDividerDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideListItemDividerDelegateAdapterFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideListItemDividerDelegateAdapter(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideListItemDividerDelegateAdapterFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideListItemDividerDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> provideListItemDividerDelegateAdapter(AtHomePreferenceCenterModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideListItemDividerDelegateAdapter());
    }
}
