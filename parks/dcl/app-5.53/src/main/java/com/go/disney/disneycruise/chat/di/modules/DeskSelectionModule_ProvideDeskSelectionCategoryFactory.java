package com.go.disney.disneycruise.chat.di.modules;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeskSelectionModule_ProvideDeskSelectionCategoryFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<DeskSelectionCategoryDelegate.OnItemListener> actionsListenerProvider;
    private final DeskSelectionModule module;

    private DeskSelectionModule_ProvideDeskSelectionCategoryFactory(DeskSelectionModule module, Provider<DeskSelectionCategoryDelegate.OnItemListener> actionsListenerProvider) {
        this.module = module;
        this.actionsListenerProvider = actionsListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m712get() {
        return provideDeskSelectionCategory(this.module, (DeskSelectionCategoryDelegate.OnItemListener) this.actionsListenerProvider.get());
    }

    public static DeskSelectionModule_ProvideDeskSelectionCategoryFactory create(DeskSelectionModule module, Provider<DeskSelectionCategoryDelegate.OnItemListener> actionsListenerProvider) {
        return new DeskSelectionModule_ProvideDeskSelectionCategoryFactory(module, actionsListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideDeskSelectionCategory(DeskSelectionModule instance, DeskSelectionCategoryDelegate.OnItemListener actionsListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideDeskSelectionCategory(actionsListener));
    }
}
