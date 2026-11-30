package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideInformationProfileSectionDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideInformationProfileSectionDelegateAdapterFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideInformationProfileSectionDelegateAdapter(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideInformationProfileSectionDelegateAdapterFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideInformationProfileSectionDelegateAdapterFactory(module);
    }

    public static DelegateAdapter<?, ?> provideInformationProfileSectionDelegateAdapter(AtHomeMoreFragmentModule instance) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideInformationProfileSectionDelegateAdapter());
    }
}
