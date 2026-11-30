package com.disney.wdpro.eservices_ui.key.receivers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class BluetoothStateChangedReceiver_Factory implements e<BluetoothStateChangedReceiver> {

    private static final class InstanceHolder {
        static final BluetoothStateChangedReceiver_Factory INSTANCE = new BluetoothStateChangedReceiver_Factory();

        private InstanceHolder() {
        }
    }

    public static BluetoothStateChangedReceiver_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BluetoothStateChangedReceiver newInstance() {
        return new BluetoothStateChangedReceiver();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BluetoothStateChangedReceiver m85get() {
        return newInstance();
    }
}
