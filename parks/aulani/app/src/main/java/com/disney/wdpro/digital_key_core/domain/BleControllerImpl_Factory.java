package com.disney.wdpro.digital_key_core.domain;

import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.SystemTime;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BleControllerImpl_Factory implements Factory<BleControllerImpl> {
    private final Provider<PreferencesUtils> preferencesUtilsProvider;
    private final Provider<SystemTime> systemTimeProvider;

    public BleControllerImpl_Factory(Provider<PreferencesUtils> provider, Provider<SystemTime> provider2) {
        this.preferencesUtilsProvider = provider;
        this.systemTimeProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BleControllerImpl m486get() {
        return provideInstance(this.preferencesUtilsProvider, this.systemTimeProvider);
    }

    public static BleControllerImpl provideInstance(Provider<PreferencesUtils> provider, Provider<SystemTime> provider2) {
        return new BleControllerImpl((PreferencesUtils) provider.get(), (SystemTime) provider2.get());
    }

    public static BleControllerImpl_Factory create(Provider<PreferencesUtils> provider, Provider<SystemTime> provider2) {
        return new BleControllerImpl_Factory(provider, provider2);
    }

    public static BleControllerImpl newBleControllerImpl(PreferencesUtils preferencesUtils, SystemTime systemTime) {
        return new BleControllerImpl(preferencesUtils, systemTime);
    }
}
