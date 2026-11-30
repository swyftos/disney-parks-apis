package com.go.disney.disneycruise.chat.di.modules;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeskSelectionModule_ProvideDeskSelectionCategoryFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<DeskSelectionCategoryDelegate.OnItemListener> actionsListenerProvider;
    private final DeskSelectionModule module;

    private DeskSelectionModule_ProvideDeskSelectionCategoryFactory(DeskSelectionModule module, Provider<DeskSelectionCategoryDelegate.OnItemListener> actionsListenerProvider) {
        this.module = module;
        this.actionsListenerProvider = actionsListenerProvider;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideDeskSelectionCategory(this.module, this.actionsListenerProvider.get());
    }

    public static DeskSelectionModule_ProvideDeskSelectionCategoryFactory create(DeskSelectionModule module, Provider<DeskSelectionCategoryDelegate.OnItemListener> actionsListenerProvider) {
        return new DeskSelectionModule_ProvideDeskSelectionCategoryFactory(module, actionsListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideDeskSelectionCategory(DeskSelectionModule instance, DeskSelectionCategoryDelegate.OnItemListener actionsListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideDeskSelectionCategory(actionsListener));
    }
}
