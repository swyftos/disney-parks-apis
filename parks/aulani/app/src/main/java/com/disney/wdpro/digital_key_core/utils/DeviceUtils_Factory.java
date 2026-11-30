package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DeviceUtils_Factory implements Factory<DeviceUtils> {
    private final Provider<Context> contextProvider;

    public DeviceUtils_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceUtils m492get() {
        return provideInstance(this.contextProvider);
    }

    public static DeviceUtils provideInstance(Provider<Context> provider) {
        return new DeviceUtils((Context) provider.get());
    }

    public static DeviceUtils_Factory create(Provider<Context> provider) {
        return new DeviceUtils_Factory(provider);
    }

    public static DeviceUtils newDeviceUtils(Context context) {
        return new DeviceUtils(context);
    }
}
