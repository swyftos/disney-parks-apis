package com.disney.wdpro.mblecore.di;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvidesBluetoothManager$magic_ble_core_lib_releaseFactory implements e<BluetoothManager> {
    private final j<Context> contextProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvidesBluetoothManager$magic_ble_core_lib_releaseFactory(MbleCoreModule mbleCoreModule, j<Context> jVar) {
        this.module = mbleCoreModule;
        this.contextProvider = jVar;
    }

    public static MbleCoreModule_ProvidesBluetoothManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule mbleCoreModule, j<Context> jVar) {
        return new MbleCoreModule_ProvidesBluetoothManager$magic_ble_core_lib_releaseFactory(mbleCoreModule, jVar);
    }

    public static BluetoothManager providesBluetoothManager$magic_ble_core_lib_release(MbleCoreModule mbleCoreModule, Context context) {
        return (BluetoothManager) i.e(mbleCoreModule.providesBluetoothManager$magic_ble_core_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BluetoothManager m56get() {
        return providesBluetoothManager$magic_ble_core_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
