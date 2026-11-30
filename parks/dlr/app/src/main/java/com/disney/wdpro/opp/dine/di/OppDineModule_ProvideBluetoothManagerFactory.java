package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.campaign.system.BluetoothManager;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideBluetoothManagerFactory implements tk0.e<BluetoothManager> {
    private final OppDineModule module;

    private OppDineModule_ProvideBluetoothManagerFactory(OppDineModule oppDineModule) {
        this.module = oppDineModule;
    }

    public static OppDineModule_ProvideBluetoothManagerFactory create(OppDineModule oppDineModule) {
        return new OppDineModule_ProvideBluetoothManagerFactory(oppDineModule);
    }

    public static BluetoothManager provideBluetoothManager(OppDineModule oppDineModule) {
        return (BluetoothManager) tk0.i.e(oppDineModule.provideBluetoothManager());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BluetoothManager m1257get() {
        return provideBluetoothManager(this.module);
    }
}
