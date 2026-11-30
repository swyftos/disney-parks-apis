package com.assaabloy.mobilekeys.api.ble.b;

import com.assaabloy.mobilekeys.api.ble.Movement;
import com.assaabloy.mobilekeys.api.ble.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class o extends Reader {
    private final long a;
    private final Movement b;
    private final Collection<Long> c;
    private final int d;
    private final int e;

    o(int i, int i2, long j, String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar, Movement movement, Collection<Long> collection) {
        super(str, str2, eVar);
        this.e = i;
        this.d = i2;
        this.a = j;
        this.b = movement;
        this.c = Collections.unmodifiableCollection(new ArrayList(collection));
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final Movement getMovement() {
        return this.b;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final long lastScanTimeStamp() {
        return this.a;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final int rawRssi() {
        return this.d;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final int rssi() {
        return this.e;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.Reader
    public final Collection<Long> scanHistory() {
        return this.c;
    }
}
