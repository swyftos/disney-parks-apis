package com.disney.cruise.disneycruise.activities;

import com.disney.cruise.disneycruise.viewmodels.HowToConnectViewModel;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ShipConnectActivity_MembersInjector implements MembersInjector<ShipConnectActivity> {
    public static void injectHowToConnectViewModel(ShipConnectActivity instance, HowToConnectViewModel howToConnectViewModel) {
        instance.howToConnectViewModel = howToConnectViewModel;
    }

    public static void injectAtHomeConfigPreference(ShipConnectActivity instance, AtHomeConfigPreference atHomeConfigPreference) {
        instance.atHomeConfigPreference = atHomeConfigPreference;
    }
}
