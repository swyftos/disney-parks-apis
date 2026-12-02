package com.disney.cruise.disneycruise.activities;

import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclFoundationParentActivity_MembersInjector implements MembersInjector<DclFoundationParentActivity> {
    public static void injectViewModelFactory(DclFoundationParentActivity instance, OnBoardFoundationActivityViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
