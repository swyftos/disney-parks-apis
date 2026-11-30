package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory implements Factory<DeskSelectionCategoryDelegate.OnItemListener> {
    private final DeskSelectionModule module;

    private DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory(DeskSelectionModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public DeskSelectionCategoryDelegate.OnItemListener get() {
        return provideSelectionCategoryDelegateActionsListener(this.module);
    }

    public static DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory create(DeskSelectionModule module) {
        return new DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory(module);
    }

    public static DeskSelectionCategoryDelegate.OnItemListener provideSelectionCategoryDelegateActionsListener(DeskSelectionModule instance) {
        return (DeskSelectionCategoryDelegate.OnItemListener) Preconditions.checkNotNullFromProvides(instance.provideSelectionCategoryDelegateActionsListener());
    }
}
