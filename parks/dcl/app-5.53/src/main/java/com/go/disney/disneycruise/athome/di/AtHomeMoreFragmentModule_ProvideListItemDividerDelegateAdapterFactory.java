package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideListItemDividerDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideListItemDividerDelegateAdapterFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m288get() {
        return provideListItemDividerDelegateAdapter(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideListItemDividerDelegateAdapterFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideListItemDividerDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> provideListItemDividerDelegateAdapter(AtHomeMoreFragmentModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideListItemDividerDelegateAdapter());
    }
}
