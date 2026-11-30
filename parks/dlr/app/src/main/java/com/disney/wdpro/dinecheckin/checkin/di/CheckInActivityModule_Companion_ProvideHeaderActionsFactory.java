package com.disney.wdpro.dinecheckin.checkin.di;

import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<CheckInActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private CheckInActivityModule_Companion_ProvideHeaderActionsFactory(j<CheckInActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static CheckInActivityModule_Companion_ProvideHeaderActionsFactory create(j<CheckInActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new CheckInActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(CheckInActivity checkInActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(CheckInActivityModule.INSTANCE.provideHeaderActions(checkInActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m14get() {
        return provideHeaderActions((CheckInActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
