package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideRegisteredDeviceHolderFactory implements e<RegisteredDeviceHolder> {
    private final DIModule module;

    private DIModule_ProvideRegisteredDeviceHolderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideRegisteredDeviceHolderFactory create(DIModule dIModule) {
        return new DIModule_ProvideRegisteredDeviceHolderFactory(dIModule);
    }

    public static RegisteredDeviceHolder provideRegisteredDeviceHolder(DIModule dIModule) {
        return (RegisteredDeviceHolder) i.e(dIModule.provideRegisteredDeviceHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RegisteredDeviceHolder m193get() {
        return provideRegisteredDeviceHolder(this.module);
    }
}
