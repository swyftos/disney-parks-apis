package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.receivers.PowerSaveModeReceiver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PowerSaveModeManager_Factory implements Factory<PowerSaveModeManager> {
    private final Provider<PowerSaveModeReceiver> powerSaveModeReceiverProvider;

    private PowerSaveModeManager_Factory(Provider<PowerSaveModeReceiver> provider) {
        this.powerSaveModeReceiverProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PowerSaveModeManager m1721get() {
        return newInstance((PowerSaveModeReceiver) this.powerSaveModeReceiverProvider.get());
    }

    public static PowerSaveModeManager_Factory create(Provider<PowerSaveModeReceiver> provider) {
        return new PowerSaveModeManager_Factory(provider);
    }

    public static PowerSaveModeManager newInstance(PowerSaveModeReceiver powerSaveModeReceiver) {
        return new PowerSaveModeManager(powerSaveModeReceiver);
    }
}
