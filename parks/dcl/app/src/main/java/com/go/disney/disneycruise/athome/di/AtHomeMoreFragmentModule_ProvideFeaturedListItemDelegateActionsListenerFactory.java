package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory implements Factory<FeaturedListItemCtaDA.ActionsListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public FeaturedListItemCtaDA.ActionsListener get() {
        return provideFeaturedListItemDelegateActionsListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory(module);
    }

    public static FeaturedListItemCtaDA.ActionsListener provideFeaturedListItemDelegateActionsListener(AtHomeMoreFragmentModule instance) {
        return (FeaturedListItemCtaDA.ActionsListener) Preconditions.checkNotNullFromProvides(instance.provideFeaturedListItemDelegateActionsListener());
    }
}
