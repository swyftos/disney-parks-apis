package com.disney.wdpro.eservices_ui.key.domain;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class BluetoothController_Factory implements e<BluetoothController> {

    private static final class InstanceHolder {
        static final BluetoothController_Factory INSTANCE = new BluetoothController_Factory();

        private InstanceHolder() {
        }
    }

    public static BluetoothController_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BluetoothController newInstance() {
        return new BluetoothController();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BluetoothController m72get() {
        return newInstance();
    }
}
