package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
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
    public RegisteredDeviceHolder m87get() {
        return provideRegisteredDeviceHolder(this.module);
    }
}
