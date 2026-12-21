package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeFindDeviceForVidUseCase_Factory implements Factory<HawkeyeFindDeviceForVidUseCase> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeFindDeviceForVidUseCase m1006get() {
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
