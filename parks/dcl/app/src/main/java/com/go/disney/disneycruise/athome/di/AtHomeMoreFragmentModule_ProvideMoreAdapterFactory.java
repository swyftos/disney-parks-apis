package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideMoreAdapterFactory implements Factory<DclBaseAdapter> {
    private final Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideMoreAdapterFactory(AtHomeMoreFragmentModule module, Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider) {
        this.module = module;
        this.mapProvider = mapProvider;
    }

    @Override // javax.inject.Provider
    public DclBaseAdapter get() {
        return provideMoreAdapter(this.module, this.mapProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideMoreAdapterFactory create(AtHomeMoreFragmentModule module, Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider) {
        return new AtHomeMoreFragmentModule_ProvideMoreAdapterFactory(module, mapProvider);
    }

    public static DclBaseAdapter provideMoreAdapter(AtHomeMoreFragmentModule instance, Map<Integer, DelegateAdapter<?, ?>> map) {
        return (DclBaseAdapter) Preconditions.checkNotNullFromProvides(instance.provideMoreAdapter(map));
    }
}
