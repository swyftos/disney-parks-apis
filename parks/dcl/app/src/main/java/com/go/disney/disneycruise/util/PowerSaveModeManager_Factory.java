package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.receivers.PowerSaveModeReceiver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PowerSaveModeManager_Factory implements Factory<PowerSaveModeManager> {
    private final Provider<PowerSaveModeReceiver> powerSaveModeReceiverProvider;

    private PowerSaveModeManager_Factory(Provider<PowerSaveModeReceiver> provider) {
        this.powerSaveModeReceiverProvider = provider;
    }

    @Override // javax.inject.Provider
    public PowerSaveModeManager get() {
        return newInstance(this.powerSaveModeReceiverProvider.get());
    }

    public static PowerSaveModeManager_Factory create(Provider<PowerSaveModeReceiver> provider) {
        return new PowerSaveModeManager_Factory(provider);
    }

    public static PowerSaveModeManager newInstance(PowerSaveModeReceiver powerSaveModeReceiver) {
        return new PowerSaveModeManager(powerSaveModeReceiver);
    }
}
