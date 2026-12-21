package com.disney.wdpro.photopassdownloads.ui;

import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DclDownloadsFragment_MembersInjector implements MembersInjector<DclDownloadsFragment> {
    public static void injectViewModelFactory(DclDownloadsFragment instance, DpiViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectNavigationProvider(DclDownloadsFragment instance, NavigationProvider navigationProvider) {
        instance.navigationProvider = navigationProvider;
    }
}
