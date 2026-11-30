package com.disney.wdpro.opp.dine.campaign.system;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class BluetoothManagerImpl implements BluetoothManager {
    @Override // com.disney.wdpro.opp.dine.campaign.system.BluetoothManager
    public boolean isBluetoothAvailable() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }
}
