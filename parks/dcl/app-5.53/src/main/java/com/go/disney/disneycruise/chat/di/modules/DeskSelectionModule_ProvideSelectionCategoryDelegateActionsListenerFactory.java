package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory implements Factory<DeskSelectionCategoryDelegate.OnItemListener> {
    private final DeskSelectionModule module;

    private DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory(DeskSelectionModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeskSelectionCategoryDelegate.OnItemListener m713get() {
        return provideSelectionCategoryDelegateActionsListener(this.module);
    }

    public static DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory create(DeskSelectionModule module) {
        return new DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory(module);
    }

    public static DeskSelectionCategoryDelegate.OnItemListener provideSelectionCategoryDelegateActionsListener(DeskSelectionModule instance) {
        return (DeskSelectionCategoryDelegate.OnItemListener) Preconditions.checkNotNullFromProvides(instance.provideSelectionCategoryDelegateActionsListener());
    }
}
