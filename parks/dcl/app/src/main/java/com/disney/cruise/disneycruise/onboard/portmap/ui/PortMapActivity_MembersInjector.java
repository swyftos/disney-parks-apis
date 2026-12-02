package com.disney.cruise.disneycruise.onboard.portmap.ui;

import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class PortMapActivity_MembersInjector implements MembersInjector<PortMapActivity> {
    public static void injectViewModelFactory(PortMapActivity instance, OnBoardFoundationActivityViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
