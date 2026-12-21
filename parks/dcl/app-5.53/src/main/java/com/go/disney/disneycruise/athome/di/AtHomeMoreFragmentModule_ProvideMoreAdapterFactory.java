package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideMoreAdapterFactory implements Factory<DclBaseAdapter> {
    private final Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideMoreAdapterFactory(AtHomeMoreFragmentModule module, Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider) {
        this.module = module;
        this.mapProvider = mapProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclBaseAdapter m289get() {
        return provideMoreAdapter(this.module, (Map) this.mapProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideMoreAdapterFactory create(AtHomeMoreFragmentModule module, Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider) {
        return new AtHomeMoreFragmentModule_ProvideMoreAdapterFactory(module, mapProvider);
    }

    public static DclBaseAdapter provideMoreAdapter(AtHomeMoreFragmentModule instance, Map<Integer, DelegateAdapter<?, ?>> map) {
        return (DclBaseAdapter) Preconditions.checkNotNullFromProvides(instance.provideMoreAdapter(map));
    }
}
