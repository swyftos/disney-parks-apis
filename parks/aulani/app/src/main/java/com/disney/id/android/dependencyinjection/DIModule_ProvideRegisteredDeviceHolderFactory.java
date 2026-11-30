package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideRegisteredDeviceHolderFactory implements Factory<RegisteredDeviceHolder> {
    private final DIModule module;

    private DIModule_ProvideRegisteredDeviceHolderFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RegisteredDeviceHolder m363get() {
        return provideRegisteredDeviceHolder(this.module);
    }

    public static DIModule_ProvideRegisteredDeviceHolderFactory create(DIModule module) {
        return new DIModule_ProvideRegisteredDeviceHolderFactory(module);
    }

    public static RegisteredDeviceHolder provideRegisteredDeviceHolder(DIModule instance) {
        return (RegisteredDeviceHolder) Preconditions.checkNotNullFromProvides(instance.provideRegisteredDeviceHolder());
    }
}
