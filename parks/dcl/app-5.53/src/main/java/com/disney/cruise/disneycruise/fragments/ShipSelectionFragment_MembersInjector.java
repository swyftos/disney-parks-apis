package com.disney.cruise.disneycruise.fragments;

import android.content.SharedPreferences;
import com.disney.cruise.disneycruise.viewmodels.ShipSelectionViewModel;
import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.MembersInjector;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ShipSelectionFragment_MembersInjector implements MembersInjector<ShipSelectionFragment> {
    public static void injectViewModel(ShipSelectionFragment instance, ShipSelectionViewModel viewModel) {
        instance.viewModel = viewModel;
    }

    public static void injectAthomeConfigPreference(ShipSelectionFragment instance, AtHomeConfigPreference athomeConfigPreference) {
        instance.athomeConfigPreference = athomeConfigPreference;
    }

    @Named("CarryOverPrefs")
    public static void injectSharedPrefs(ShipSelectionFragment instance, SharedPreferences sharedPrefs) {
        instance.sharedPrefs = sharedPrefs;
    }

    public static void injectAnalytics(ShipSelectionFragment instance, AtHomeShipSelectionAnalytics analytics) {
        instance.analytics = analytics;
    }
}
