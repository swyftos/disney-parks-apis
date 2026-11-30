package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilder;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilderImpl;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInModule_ProvideCheckInUrlBuilderFactory implements jm0.e<CheckInUrlBuilder> {
    private final j<CheckInUrlBuilderImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideCheckInUrlBuilderFactory(DineCheckInModule dineCheckInModule, j<CheckInUrlBuilderImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideCheckInUrlBuilderFactory create(DineCheckInModule dineCheckInModule, j<CheckInUrlBuilderImpl> jVar) {
        return new DineCheckInModule_ProvideCheckInUrlBuilderFactory(dineCheckInModule, jVar);
    }

    public static CheckInUrlBuilder provideCheckInUrlBuilder(DineCheckInModule dineCheckInModule, CheckInUrlBuilderImpl checkInUrlBuilderImpl) {
        return (CheckInUrlBuilder) i.e(dineCheckInModule.provideCheckInUrlBuilder(checkInUrlBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInUrlBuilder m102get() {
        return provideCheckInUrlBuilder(this.module, (CheckInUrlBuilderImpl) this.implProvider.get());
    }
}
