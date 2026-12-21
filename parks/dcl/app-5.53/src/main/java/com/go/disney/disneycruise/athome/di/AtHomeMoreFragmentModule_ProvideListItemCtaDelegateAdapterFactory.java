package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<ListItemCtaDA.ActionsListener> actionsListenerProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory(AtHomeMoreFragmentModule module, Provider<ListItemCtaDA.ActionsListener> actionsListenerProvider) {
        this.module = module;
        this.actionsListenerProvider = actionsListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m287get() {
        return provideListItemCtaDelegateAdapter(this.module, (ListItemCtaDA.ActionsListener) this.actionsListenerProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory create(AtHomeMoreFragmentModule module, Provider<ListItemCtaDA.ActionsListener> actionsListenerProvider) {
        return new AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory(module, actionsListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideListItemCtaDelegateAdapter(AtHomeMoreFragmentModule instance, ListItemCtaDA.ActionsListener actionsListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideListItemCtaDelegateAdapter(actionsListener));
    }
}
