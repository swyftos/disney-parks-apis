package com.disney.wdpro.dinecheckin.devtools.checkinwul.di;

import androidx.lifecycle.u1;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.facilityui.manager.n;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInWulSettingsActivityModule_ProvideCheckInWulSettingsViewModelFactoryFactory implements e<u1.c> {
    private final j<CheckInAndWulSettingsActivity> activityProvider;
    private final j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final CheckInWulSettingsActivityModule module;
    private final j<n> syncFacilityManagerProvider;

    private CheckInWulSettingsActivityModule_ProvideCheckInWulSettingsViewModelFactoryFactory(CheckInWulSettingsActivityModule checkInWulSettingsActivityModule, j<CheckInAndWulSettingsActivity> jVar, j<n> jVar2, j<DiningReservationWalkUpManager> jVar3) {
        this.module = checkInWulSettingsActivityModule;
        this.activityProvider = jVar;
        this.syncFacilityManagerProvider = jVar2;
        this.diningReservationWalkUpManagerProvider = jVar3;
    }

    public static CheckInWulSettingsActivityModule_ProvideCheckInWulSettingsViewModelFactoryFactory create(CheckInWulSettingsActivityModule checkInWulSettingsActivityModule, j<CheckInAndWulSettingsActivity> jVar, j<n> jVar2, j<DiningReservationWalkUpManager> jVar3) {
        return new CheckInWulSettingsActivityModule_ProvideCheckInWulSettingsViewModelFactoryFactory(checkInWulSettingsActivityModule, jVar, jVar2, jVar3);
    }

    public static u1.c provideCheckInWulSettingsViewModelFactory(CheckInWulSettingsActivityModule checkInWulSettingsActivityModule, CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, n nVar, DiningReservationWalkUpManager diningReservationWalkUpManager) {
        return (u1.c) i.e(checkInWulSettingsActivityModule.provideCheckInWulSettingsViewModelFactory(checkInAndWulSettingsActivity, nVar, diningReservationWalkUpManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u1.c m97get() {
        return provideCheckInWulSettingsViewModelFactory(this.module, (CheckInAndWulSettingsActivity) this.activityProvider.get(), (n) this.syncFacilityManagerProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get());
    }
}
