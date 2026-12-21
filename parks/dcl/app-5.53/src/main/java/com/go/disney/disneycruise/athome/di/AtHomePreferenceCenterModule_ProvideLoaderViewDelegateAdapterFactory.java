package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m297get() {
        return provideLoaderViewDelegateAdapter(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> provideLoaderViewDelegateAdapter(AtHomePreferenceCenterModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideLoaderViewDelegateAdapter());
    }
}
