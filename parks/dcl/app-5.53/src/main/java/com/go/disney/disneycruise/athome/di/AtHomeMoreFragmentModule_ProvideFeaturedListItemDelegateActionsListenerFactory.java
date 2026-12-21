package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory implements Factory<FeaturedListItemCtaDA.ActionsListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FeaturedListItemCtaDA.ActionsListener m284get() {
        return provideFeaturedListItemDelegateActionsListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory(module);
    }

    public static FeaturedListItemCtaDA.ActionsListener provideFeaturedListItemDelegateActionsListener(AtHomeMoreFragmentModule instance) {
        return (FeaturedListItemCtaDA.ActionsListener) Preconditions.checkNotNullFromProvides(instance.provideFeaturedListItemDelegateActionsListener());
    }
}
