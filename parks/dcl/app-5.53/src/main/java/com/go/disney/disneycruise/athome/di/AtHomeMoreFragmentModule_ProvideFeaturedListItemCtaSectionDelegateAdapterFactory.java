package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<FeaturedListItemCtaDA.ActionsListener> actionListenerProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory(AtHomeMoreFragmentModule module, Provider<FeaturedListItemCtaDA.ActionsListener> actionListenerProvider) {
        this.module = module;
        this.actionListenerProvider = actionListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m283get() {
        return provideFeaturedListItemCtaSectionDelegateAdapter(this.module, (FeaturedListItemCtaDA.ActionsListener) this.actionListenerProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory create(AtHomeMoreFragmentModule module, Provider<FeaturedListItemCtaDA.ActionsListener> actionListenerProvider) {
        return new AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory(module, actionListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideFeaturedListItemCtaSectionDelegateAdapter(AtHomeMoreFragmentModule instance, FeaturedListItemCtaDA.ActionsListener actionListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideFeaturedListItemCtaSectionDelegateAdapter(actionListener));
    }
}
