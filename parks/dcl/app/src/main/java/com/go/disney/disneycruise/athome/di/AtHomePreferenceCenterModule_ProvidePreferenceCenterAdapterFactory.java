package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.athome.adapter.AtHomePreferenceCenterAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterAdapterFactory implements Factory<AtHomePreferenceCenterAdapter> {
    private final Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider;
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterAdapterFactory(AtHomePreferenceCenterModule module, Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider) {
        this.module = module;
        this.mapProvider = mapProvider;
    }

    @Override // javax.inject.Provider
    public AtHomePreferenceCenterAdapter get() {
        return providePreferenceCenterAdapter(this.module, this.mapProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterAdapterFactory create(AtHomePreferenceCenterModule module, Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterAdapterFactory(module, mapProvider);
    }

    public static AtHomePreferenceCenterAdapter providePreferenceCenterAdapter(AtHomePreferenceCenterModule instance, Map<Integer, DelegateAdapter<?, ?>> map) {
        return (AtHomePreferenceCenterAdapter) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterAdapter(map));
    }
}
