package com.disney.wdpro.hawkeye.headless.ble.gatt;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleGattConnectionState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "", "<init>", "()V", "Connected", "Disconnected", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Connected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class BleGattConnectionState {
    public /* synthetic */ BleGattConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BleGattConnectionState() {
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Connected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Connected extends BleGattConnectionState {
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BleGattConnectionState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "status", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "getStatus", "()Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "Status", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Disconnected extends BleGattConnectionState {
        private final Status status;

        /* JADX WARN: Multi-variable type inference failed */
        public Disconnected() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnected) && Intrinsics.areEqual(this.status, ((Disconnected) other).status);
        }

        public int hashCode() {
            Status status = this.status;
            if (status == null) {
                return 0;
            }
            return status.hashCode();
        }

        public String toString() {
            return "Disconnected(status=" + this.status + ')';
        }

        /* JADX INFO: compiled from: BleGattConnectionState.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "", "()V", "Cancelled", "Failed", "PeripheralDisconnected", "Timeout", "Unknown", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Cancelled;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Failed;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$PeripheralDisconnected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Timeout;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Unknown;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static abstract class Status {
            public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Status() {
            }

            /* JADX INFO: compiled from: BleGattConnectionState.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$PeripheralDisconnected;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class PeripheralDisconnected extends Status {
                public static final PeripheralDisconnected INSTANCE = new PeripheralDisconnected();

                private PeripheralDisconnected() {
                    super(null);
                }
            }

            /* JADX INFO: compiled from: BleGattConnectionState.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Failed;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Failed extends Status {
                public static final Failed INSTANCE = new Failed();

                private Failed() {
                    super(null);
                }
            }

            /* JADX INFO: compiled from: BleGattConnectionState.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Timeout;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Timeout extends Status {
                public static final Timeout INSTANCE = new Timeout();

                private Timeout() {
                    super(null);
                }
            }

            /* JADX INFO: compiled from: BleGattConnectionState.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Cancelled;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Cancelled extends Status {
                public static final Cancelled INSTANCE = new Cancelled();

                private Cancelled() {
                    super(null);
                }
            }

            /* JADX INFO: compiled from: BleGattConnectionState.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status$Unknown;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState$Disconnected$Status;", "", "status", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class Unknown extends Status {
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
                    super(null);
                    this.status = i;
                }
            }
        }

        public Disconnected(Status status) {
            super(null);
            this.status = status;
        }

        public /* synthetic */ Disconnected(Status status, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : status);
        }

        public final Status getStatus() {
            return this.status;
        }
    }
}
