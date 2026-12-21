package com.disney.wdpro.hawkeye.headless.ble.gatt;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleGattConnectionState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\b"}, d2 = {"hawkeyeConenctionStateToBleGattConnectionState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "connectionState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;", "reasonToStatus", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "reason", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "hawkeye-headless-ble_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class BleGattConnectionStateKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final BleGattConnectionState hawkeyeConenctionStateToBleGattConnectionState(HawkeyeConnectionState connectionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        if (connectionState instanceof HawkeyeConnectionState.Connected) {
            return BleGattConnectionState.Connected.INSTANCE;
        }
        if (connectionState instanceof HawkeyeConnectionState.Disconnected) {
            return new BleGattConnectionState.Disconnected(reasonToStatus(((HawkeyeConnectionState.Disconnected) connectionState).getReason()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final BleGattConnectionState.Disconnected.Status reasonToStatus(HawkeyeDisconnectionReason hawkeyeDisconnectionReason) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(hawkeyeDisconnectionReason, HawkeyeDisconnectionReason.Cancelled.INSTANCE)) {
            return BleGattConnectionState.Disconnected.Status.Cancelled.INSTANCE;
        }
        if (Intrinsics.areEqual(hawkeyeDisconnectionReason, HawkeyeDisconnectionReason.Failed.INSTANCE)) {
            return BleGattConnectionState.Disconnected.Status.Failed.INSTANCE;
        }
        if (Intrinsics.areEqual(hawkeyeDisconnectionReason, HawkeyeDisconnectionReason.PeripheralDisconnected.INSTANCE)) {
            return BleGattConnectionState.Disconnected.Status.PeripheralDisconnected.INSTANCE;
        }
        if (Intrinsics.areEqual(hawkeyeDisconnectionReason, HawkeyeDisconnectionReason.Timeout.INSTANCE)) {
            return BleGattConnectionState.Disconnected.Status.Timeout.INSTANCE;
        }
        if (Intrinsics.areEqual(hawkeyeDisconnectionReason, HawkeyeDisconnectionReason.BondingNeeded.INSTANCE)) {
            return new BleGattConnectionState.Disconnected.Status.Unknown(15);
        }
        if (hawkeyeDisconnectionReason instanceof HawkeyeDisconnectionReason.Unknown) {
            return new BleGattConnectionState.Disconnected.Status.Unknown(((HawkeyeDisconnectionReason.Unknown) hawkeyeDisconnectionReason).getStatus());
        }
        if (hawkeyeDisconnectionReason == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
