package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.ble.BondState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "bondingState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "connectionState", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/BondState;Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "getBondingState", "()Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "getConnectionState", "()Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final /* data */ class ConnectionData {
    private final BondState bondingState;
    private final BleGattConnectionState connectionState;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionData)) {
            return false;
        }
        ConnectionData connectionData = (ConnectionData) other;
        return this.bondingState == connectionData.bondingState && Intrinsics.areEqual(this.connectionState, connectionData.connectionState);
    }

    public int hashCode() {
        return (this.bondingState.hashCode() * 31) + this.connectionState.hashCode();
    }

    public String toString() {
        return "ConnectionData(bondingState=" + this.bondingState + ", connectionState=" + this.connectionState + ')';
    }

    public ConnectionData(BondState bondingState, BleGattConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(bondingState, "bondingState");
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        this.bondingState = bondingState;
        this.connectionState = connectionState;
    }

    public final BondState getBondingState() {
        return this.bondingState;
    }

    public final BleGattConnectionState getConnectionState() {
        return this.connectionState;
    }
}
