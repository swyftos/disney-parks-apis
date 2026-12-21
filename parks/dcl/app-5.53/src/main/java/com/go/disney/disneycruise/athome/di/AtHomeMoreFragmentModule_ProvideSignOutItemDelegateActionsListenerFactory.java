package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory implements Factory<BorderedWhiteButtonDA.ActionsListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BorderedWhiteButtonDA.ActionsListener m293get() {
        return provideSignOutItemDelegateActionsListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory(module);
    }

    public static BorderedWhiteButtonDA.ActionsListener provideSignOutItemDelegateActionsListener(AtHomeMoreFragmentModule instance) {
        return (BorderedWhiteButtonDA.ActionsListener) Preconditions.checkNotNullFromProvides(instance.provideSignOutItemDelegateActionsListener());
    }
}
