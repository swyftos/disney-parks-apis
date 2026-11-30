package com.disney.wdpro.digital_key_core.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BluetoothController_Factory implements Factory<BluetoothController> {
    private static final BluetoothController_Factory INSTANCE = new BluetoothController_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BluetoothController m487get() {
        return provideInstance();
    }

    public static BluetoothController provideInstance() {
        return new BluetoothController();
    }

    public static BluetoothController_Factory create() {
        return INSTANCE;
    }

    public static BluetoothController newBluetoothController() {
        return new BluetoothController();
    }
}
