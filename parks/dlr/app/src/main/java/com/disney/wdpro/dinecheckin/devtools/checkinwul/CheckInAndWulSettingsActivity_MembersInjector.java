package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import androidx.lifecycle.u1;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.di.CheckInWulSettingsActivityModuleKt;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInAndWulSettingsActivity_MembersInjector implements sk0.b<CheckInAndWulSettingsActivity> {
    private final tk0.j<CheckInAndWulSettingsStore> storeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private CheckInAndWulSettingsActivity_MembersInjector(tk0.j<u1.c> jVar, tk0.j<CheckInAndWulSettingsStore> jVar2) {
        this.viewModelFactoryProvider = jVar;
        this.storeProvider = jVar2;
    }

    public static sk0.b<CheckInAndWulSettingsActivity> create(tk0.j<u1.c> jVar, tk0.j<CheckInAndWulSettingsStore> jVar2) {
        return new CheckInAndWulSettingsActivity_MembersInjector(jVar, jVar2);
    }

    public static void injectStore(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, CheckInAndWulSettingsStore checkInAndWulSettingsStore) {
        checkInAndWulSettingsActivity.store = checkInAndWulSettingsStore;
    }

    @Named(CheckInWulSettingsActivityModuleKt.CHECK_IN_WUL_SETTINGS_VIEW_MODEL_FACTORY)
    public static void injectViewModelFactory(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, u1.c cVar) {
        checkInAndWulSettingsActivity.viewModelFactory = cVar;
    }

    public void injectMembers(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity) {
        injectViewModelFactory(checkInAndWulSettingsActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectStore(checkInAndWulSettingsActivity, (CheckInAndWulSettingsStore) this.storeProvider.get());
    }
}
