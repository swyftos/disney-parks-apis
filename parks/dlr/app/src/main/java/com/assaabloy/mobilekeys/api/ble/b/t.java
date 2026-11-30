package com.assaabloy.mobilekeys.api.ble.b;

import com.assaabloy.mobilekeys.api.ble.Movement;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class t extends Reader {
    public t(String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar) {
        super(str, str2, eVar);
    }

    final o b() {
        return new o(getScanRssiHolder().a(), getScanRssiHolder().d(), getScanRssiHolder().c(), address(), getName(), getAdvertisementPackage(), getPeripheralMovement(), getScanRssiHolder().e());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final Movement getMovement() {
        return getPeripheralMovement();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final long lastScanTimeStamp() {
        return getScanRssiHolder().c();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final int rawRssi() {
        return getScanRssiHolder().d();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final int rssi() {
        return getScanRssiHolder().a();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final Collection<Long> scanHistory() {
        return getScanRssiHolder().e();
    }

    public t(String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar, SignalFilter signalFilter) {
        super(str, str2, eVar, signalFilter);
    }
}
