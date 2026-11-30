package com.disney.wdpro.digital_key_core.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BluetoothStateChangeReceiver_Factory implements Factory<BluetoothStateChangeReceiver> {
    private static final BluetoothStateChangeReceiver_Factory INSTANCE = new BluetoothStateChangeReceiver_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BluetoothStateChangeReceiver m488get() {
        return provideInstance();
    }

    public static BluetoothStateChangeReceiver provideInstance() {
        return new BluetoothStateChangeReceiver();
    }

    public static BluetoothStateChangeReceiver_Factory create() {
        return INSTANCE;
    }

    public static BluetoothStateChangeReceiver newBluetoothStateChangeReceiver() {
        return new BluetoothStateChangeReceiver();
    }
}
