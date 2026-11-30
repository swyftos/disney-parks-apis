package com.disney.wdpro.dinecheckin.devtools.checkinwul.di;

import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsStore;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInWulSettingsActivityModule_ProvideCheckInAndWulSettingsStoreFactory implements e<CheckInAndWulSettingsStore> {
    private final j<CheckInAndWulSettingsActivity> activityProvider;
    private final CheckInWulSettingsActivityModule module;

    private CheckInWulSettingsActivityModule_ProvideCheckInAndWulSettingsStoreFactory(CheckInWulSettingsActivityModule checkInWulSettingsActivityModule, j<CheckInAndWulSettingsActivity> jVar) {
        this.module = checkInWulSettingsActivityModule;
        this.activityProvider = jVar;
    }

    public static CheckInWulSettingsActivityModule_ProvideCheckInAndWulSettingsStoreFactory create(CheckInWulSettingsActivityModule checkInWulSettingsActivityModule, j<CheckInAndWulSettingsActivity> jVar) {
        return new CheckInWulSettingsActivityModule_ProvideCheckInAndWulSettingsStoreFactory(checkInWulSettingsActivityModule, jVar);
    }

    public static CheckInAndWulSettingsStore provideCheckInAndWulSettingsStore(CheckInWulSettingsActivityModule checkInWulSettingsActivityModule, CheckInAndWulSettingsActivity checkInAndWulSettingsActivity) {
        return (CheckInAndWulSettingsStore) i.e(checkInWulSettingsActivityModule.provideCheckInAndWulSettingsStore(checkInAndWulSettingsActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInAndWulSettingsStore m96get() {
        return provideCheckInAndWulSettingsStore(this.module, (CheckInAndWulSettingsActivity) this.activityProvider.get());
    }
}
