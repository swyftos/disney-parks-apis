package com.disney.wdpro.hawkeye.headless.ble.gatt;

import android.bluetooth.BluetoothGatt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleGattConnectionState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;", "", "Connected", "Disconnected", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState$Connected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState$Disconnected;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeConnectionState {

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState$Connected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;", "Landroid/bluetooth/BluetoothGatt;", "bluetoothGatt", "<init>", "(Landroid/bluetooth/BluetoothGatt;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGatt;", "getBluetoothGatt", "()Landroid/bluetooth/BluetoothGatt;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Connected implements HawkeyeConnectionState {
        private final BluetoothGatt bluetoothGatt;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connected) && Intrinsics.areEqual(this.bluetoothGatt, ((Connected) other).bluetoothGatt);
        }

        public int hashCode() {
            return this.bluetoothGatt.hashCode();
        }

        public String toString() {
            return "Connected(bluetoothGatt=" + this.bluetoothGatt + ')';
        }

        public Connected(BluetoothGatt bluetoothGatt) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, "bluetoothGatt");
            this.bluetoothGatt = bluetoothGatt;
        }

        public final BluetoothGatt getBluetoothGatt() {
            return this.bluetoothGatt;
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState$Disconnected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "reason", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "getReason", "()Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Disconnected implements HawkeyeConnectionState {
        private final HawkeyeDisconnectionReason reason;

        /* JADX WARN: Multi-variable type inference failed */
        public Disconnected() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnected) && Intrinsics.areEqual(this.reason, ((Disconnected) other).reason);
        }

        public int hashCode() {
            HawkeyeDisconnectionReason hawkeyeDisconnectionReason = this.reason;
            if (hawkeyeDisconnectionReason == null) {
                return 0;
            }
            return hawkeyeDisconnectionReason.hashCode();
        }

        public String toString() {
            return "Disconnected(reason=" + this.reason + ')';
        }

        public Disconnected(HawkeyeDisconnectionReason hawkeyeDisconnectionReason) {
            this.reason = hawkeyeDisconnectionReason;
        }

        public /* synthetic */ Disconnected(HawkeyeDisconnectionReason hawkeyeDisconnectionReason, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : hawkeyeDisconnectionReason);
        }

        public final HawkeyeDisconnectionReason getReason() {
            return this.reason;
        }
    }
}
