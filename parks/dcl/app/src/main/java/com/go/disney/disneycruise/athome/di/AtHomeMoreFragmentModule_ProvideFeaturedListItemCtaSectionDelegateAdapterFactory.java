package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<FeaturedListItemCtaDA.ActionsListener> actionListenerProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory(AtHomeMoreFragmentModule module, Provider<FeaturedListItemCtaDA.ActionsListener> actionListenerProvider) {
        this.module = module;
        this.actionListenerProvider = actionListenerProvider;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideFeaturedListItemCtaSectionDelegateAdapter(this.module, this.actionListenerProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory create(AtHomeMoreFragmentModule module, Provider<FeaturedListItemCtaDA.ActionsListener> actionListenerProvider) {
        return new AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory(module, actionListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideFeaturedListItemCtaSectionDelegateAdapter(AtHomeMoreFragmentModule instance, FeaturedListItemCtaDA.ActionsListener actionListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideFeaturedListItemCtaSectionDelegateAdapter(actionListener));
    }
}
