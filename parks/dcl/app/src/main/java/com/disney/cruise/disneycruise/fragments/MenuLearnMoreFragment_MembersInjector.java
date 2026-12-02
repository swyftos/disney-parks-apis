package com.disney.cruise.disneycruise.fragments;

import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MenuLearnMoreFragment_MembersInjector implements MembersInjector<MenuLearnMoreFragment> {
    public static void injectMenuLearnMoreViewModelFactory(MenuLearnMoreFragment instance, MenuLearnMoreViewModelFactory menuLearnMoreViewModelFactory) {
        instance.menuLearnMoreViewModelFactory = menuLearnMoreViewModelFactory;
    }

    public static void injectMenuLearnMoreAnalytics(MenuLearnMoreFragment instance, MenuLearnMoreAnalytics MenuLearnMoreAnalytics) {
        instance.MenuLearnMoreAnalytics = MenuLearnMoreAnalytics;
    }
}
