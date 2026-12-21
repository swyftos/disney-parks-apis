package com.disney.wdpro.hawkeye.headless.ble.gatt;

import kotlin.Metadata;

/* JADX INFO: compiled from: BleGattConnectionState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "", "BondingNeeded", "Cancelled", "Failed", "PeripheralDisconnected", "Timeout", "Unknown", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$BondingNeeded;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Cancelled;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Failed;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$PeripheralDisconnected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Timeout;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Unknown;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeDisconnectionReason {

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$PeripheralDisconnected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PeripheralDisconnected implements HawkeyeDisconnectionReason {
        public static final PeripheralDisconnected INSTANCE = new PeripheralDisconnected();

        private PeripheralDisconnected() {
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Failed;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Failed implements HawkeyeDisconnectionReason {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Timeout;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Timeout implements HawkeyeDisconnectionReason {
        public static final Timeout INSTANCE = new Timeout();

        private Timeout() {
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Cancelled;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Cancelled implements HawkeyeDisconnectionReason {
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$BondingNeeded;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BondingNeeded implements HawkeyeDisconnectionReason {
        public static final BondingNeeded INSTANCE = new BondingNeeded();

        private BondingNeeded() {
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason$Unknown;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "", "status", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Unknown implements HawkeyeDisconnectionReason {
        private final int status;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && this.status == ((Unknown) other).status;
        }

        public int hashCode() {
            return Integer.hashCode(this.status);
        }

        public String toString() {
            return "Unknown(status=" + this.status + ')';
        }

        public Unknown(int i) {
            this.status = i;
        }

        public final int getStatus() {
            return this.status;
        }
    }
}
