package com.disney.wdpro.dinecheckin.checkin.di;

import com.disney.wdpro.dinecheckin.checkin.CheckInActionsActivity;
import com.disney.wdpro.dinecheckin.checkin.CheckInActionsActivityImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActivityModule_ProvideDineActionsActivityFactory implements e<CheckInActionsActivity> {
    private final j<CheckInActionsActivityImpl> implProvider;
    private final CheckInActivityModule module;

    private CheckInActivityModule_ProvideDineActionsActivityFactory(CheckInActivityModule checkInActivityModule, j<CheckInActionsActivityImpl> jVar) {
        this.module = checkInActivityModule;
        this.implProvider = jVar;
    }

    public static CheckInActivityModule_ProvideDineActionsActivityFactory create(CheckInActivityModule checkInActivityModule, j<CheckInActionsActivityImpl> jVar) {
        return new CheckInActivityModule_ProvideDineActionsActivityFactory(checkInActivityModule, jVar);
    }

    public static CheckInActionsActivity provideDineActionsActivity(CheckInActivityModule checkInActivityModule, CheckInActionsActivityImpl checkInActionsActivityImpl) {
        return (CheckInActionsActivity) i.e(checkInActivityModule.provideDineActionsActivity(checkInActionsActivityImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInActionsActivity m17get() {
        return provideDineActionsActivity(this.module, (CheckInActionsActivityImpl) this.implProvider.get());
    }
}
