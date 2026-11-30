package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeFindDeviceForVidUseCase_Factory implements Factory<HawkeyeFindDeviceForVidUseCase> {
    @Override // javax.inject.Provider
    public HawkeyeFindDeviceForVidUseCase get() {
        return newInstance();
    }

    public static HawkeyeFindDeviceForVidUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HawkeyeFindDeviceForVidUseCase newInstance() {
        return new HawkeyeFindDeviceForVidUseCase();
    }

    private static final class InstanceHolder {
        static final HawkeyeFindDeviceForVidUseCase_Factory INSTANCE = new HawkeyeFindDeviceForVidUseCase_Factory();

        private InstanceHolder() {
        }
    }
}
