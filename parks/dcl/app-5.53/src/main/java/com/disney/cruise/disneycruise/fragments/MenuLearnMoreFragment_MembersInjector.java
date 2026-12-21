package com.disney.cruise.disneycruise.fragments;

import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MenuLearnMoreFragment_MembersInjector implements MembersInjector<MenuLearnMoreFragment> {
    public static void injectMenuLearnMoreViewModelFactory(MenuLearnMoreFragment instance, MenuLearnMoreViewModelFactory menuLearnMoreViewModelFactory) {
        instance.menuLearnMoreViewModelFactory = menuLearnMoreViewModelFactory;
    }

    public static void injectMenuLearnMoreAnalytics(MenuLearnMoreFragment instance, MenuLearnMoreAnalytics MenuLearnMoreAnalytics) {
        instance.MenuLearnMoreAnalytics = MenuLearnMoreAnalytics;
    }
}
