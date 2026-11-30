package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.model.CheckInSession;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideCheckInSessionFactory implements tk0.e<CheckInSession> {
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideCheckInSessionFactory(DineCheckInModule dineCheckInModule) {
        this.module = dineCheckInModule;
    }

    public static DineCheckInModule_ProvideCheckInSessionFactory create(DineCheckInModule dineCheckInModule) {
        return new DineCheckInModule_ProvideCheckInSessionFactory(dineCheckInModule);
    }

    public static CheckInSession provideCheckInSession(DineCheckInModule dineCheckInModule) {
        return (CheckInSession) i.e(dineCheckInModule.provideCheckInSession());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInSession m101get() {
        return provideCheckInSession(this.module);
    }
}
