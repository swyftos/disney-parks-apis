package com.disney.cruise.disneycruise.fragments;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.MembersInjector;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ConfirmationScreenFragment_MembersInjector implements MembersInjector<ConfirmationScreenFragment> {
    public static void injectAtHomeConfigPreference(ConfirmationScreenFragment instance, AtHomeConfigPreference atHomeConfigPreference) {
        instance.atHomeConfigPreference = atHomeConfigPreference;
    }

    @Named("CarryOverPrefs")
    public static void injectSharedPrefs(ConfirmationScreenFragment instance, SharedPreferences sharedPrefs) {
        instance.sharedPrefs = sharedPrefs;
    }
}
