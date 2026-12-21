package com.disney.wdpro.hawkeye.headless.ble.gatt;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Response.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0007\b\t\n\u000b\f\rB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u0004X¦\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "", "()V", "status", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "getStatus-p_nsHKw", "()I", "OnCharacteristicRead", "OnCharacteristicWrite", "OnDescriptorRead", "OnDescriptorWrite", "OnMtuChanged", "OnReadRemoteRssi", "OnServicesDiscovered", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnCharacteristicRead;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnCharacteristicWrite;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnDescriptorRead;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnDescriptorWrite;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnMtuChanged;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnReadRemoteRssi;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnServicesDiscovered;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class Response {
    public /* synthetic */ Response(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: not valid java name */
    public abstract int getStatus();

    private Response() {
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\fR#\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0014\u0010\f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnReadRemoteRssi;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "", "rssi", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getRssi", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnReadRemoteRssi extends Response {
        private final int rssi;
        private final int status;

        public /* synthetic */ OnReadRemoteRssi(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnReadRemoteRssi)) {
                return false;
            }
            OnReadRemoteRssi onReadRemoteRssi = (OnReadRemoteRssi) other;
            return this.rssi == onReadRemoteRssi.rssi && GattStatus.m9728equalsimpl0(getStatus(), onReadRemoteRssi.getStatus());
        }

        public int hashCode() {
            return (Integer.hashCode(this.rssi) * 31) + GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnReadRemoteRssi(rssi=" + this.rssi + ", status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnReadRemoteRssi(int i, int i2) {
            super(null);
            this.rssi = i;
            this.status = i2;
        }
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\fR#\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0014\u0010\f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnMtuChanged;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "", "mtu", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMtu", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnMtuChanged extends Response {
        private final int mtu;
        private final int status;

        public /* synthetic */ OnMtuChanged(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMtuChanged)) {
                return false;
            }
            OnMtuChanged onMtuChanged = (OnMtuChanged) other;
            return this.mtu == onMtuChanged.mtu && GattStatus.m9728equalsimpl0(getStatus(), onMtuChanged.getStatus());
        }

        public int hashCode() {
            return (Integer.hashCode(this.mtu) * 31) + GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnMtuChanged(mtu=" + this.mtu + ", status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnMtuChanged(int i, int i2) {
            super(null);
            this.mtu = i;
            this.status = i2;
        }
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnServicesDiscovered;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnServicesDiscovered extends Response {
        private final int status;

        public /* synthetic */ OnServicesDiscovered(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnServicesDiscovered) && GattStatus.m9728equalsimpl0(getStatus(), ((OnServicesDiscovered) other).getStatus());
        }

        public int hashCode() {
            return GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnServicesDiscovered(status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnServicesDiscovered(int i) {
            super(null);
            this.status = i;
        }
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnCharacteristicRead;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "", "value", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattCharacteristic;[BILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getCharacteristic", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "[B", "getValue", "()[B", "I", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnCharacteristicRead extends Response {
        private final BluetoothGattCharacteristic characteristic;
        private final int status;
        private final byte[] value;

        public /* synthetic */ OnCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattCharacteristic, bArr, i);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCharacteristicRead)) {
                return false;
            }
            OnCharacteristicRead onCharacteristicRead = (OnCharacteristicRead) other;
            return Intrinsics.areEqual(this.characteristic, onCharacteristicRead.characteristic) && Intrinsics.areEqual(this.value, onCharacteristicRead.value) && GattStatus.m9728equalsimpl0(getStatus(), onCharacteristicRead.getStatus());
        }

        public int hashCode() {
            return (((this.characteristic.hashCode() * 31) + Arrays.hashCode(this.value)) * 31) + GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnCharacteristicRead(characteristic=" + this.characteristic + ", value=" + Arrays.toString(this.value) + ", status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
            super(null);
            this.characteristic = bluetoothGattCharacteristic;
            this.value = bArr;
            this.status = i;
        }
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnCharacteristicWrite;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattCharacteristic;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getCharacteristic", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "I", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnCharacteristicWrite extends Response {
        private final BluetoothGattCharacteristic characteristic;
        private final int status;

        public /* synthetic */ OnCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattCharacteristic, i);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCharacteristicWrite)) {
                return false;
            }
            OnCharacteristicWrite onCharacteristicWrite = (OnCharacteristicWrite) other;
            return Intrinsics.areEqual(this.characteristic, onCharacteristicWrite.characteristic) && GattStatus.m9728equalsimpl0(getStatus(), onCharacteristicWrite.getStatus());
        }

        public int hashCode() {
            return (this.characteristic.hashCode() * 31) + GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnCharacteristicWrite(characteristic=" + this.characteristic + ", status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super(null);
            this.characteristic = bluetoothGattCharacteristic;
            this.status = i;
        }
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnDescriptorRead;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "", "value", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattDescriptor;[BILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattDescriptor;", "getDescriptor", "()Landroid/bluetooth/BluetoothGattDescriptor;", "[B", "getValue", "()[B", "I", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnDescriptorRead extends Response {
        private final BluetoothGattDescriptor descriptor;
        private final int status;
        private final byte[] value;

        public /* synthetic */ OnDescriptorRead(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattDescriptor, bArr, i);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDescriptorRead)) {
                return false;
            }
            OnDescriptorRead onDescriptorRead = (OnDescriptorRead) other;
            return Intrinsics.areEqual(this.descriptor, onDescriptorRead.descriptor) && Intrinsics.areEqual(this.value, onDescriptorRead.value) && GattStatus.m9728equalsimpl0(getStatus(), onDescriptorRead.getStatus());
        }

        public int hashCode() {
            return (((this.descriptor.hashCode() * 31) + Arrays.hashCode(this.value)) * 31) + GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnDescriptorRead(descriptor=" + this.descriptor + ", value=" + Arrays.toString(this.value) + ", status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnDescriptorRead(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i) {
            super(null);
            this.descriptor = bluetoothGattDescriptor;
            this.value = bArr;
            this.status = i;
        }
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response$OnDescriptorWrite;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/GattStatus;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattDescriptor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattDescriptor;", "getDescriptor", "()Landroid/bluetooth/BluetoothGattDescriptor;", "I", "getStatus-p_nsHKw", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class OnDescriptorWrite extends Response {
        private final BluetoothGattDescriptor descriptor;
        private final int status;

        public /* synthetic */ OnDescriptorWrite(BluetoothGattDescriptor bluetoothGattDescriptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattDescriptor, i);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDescriptorWrite)) {
                return false;
            }
            OnDescriptorWrite onDescriptorWrite = (OnDescriptorWrite) other;
            return Intrinsics.areEqual(this.descriptor, onDescriptorWrite.descriptor) && GattStatus.m9728equalsimpl0(getStatus(), onDescriptorWrite.getStatus());
        }

        public int hashCode() {
            return (this.descriptor.hashCode() * 31) + GattStatus.m9729hashCodeimpl(getStatus());
        }

        public String toString() {
            return "OnDescriptorWrite(descriptor=" + this.descriptor + ", status=" + ((Object) GattStatus.m9730toStringimpl(getStatus())) + ')';
        }

        @Override // com.disney.wdpro.hawkeye.headless.ble.gatt.Response
        /* JADX INFO: renamed from: getStatus-p_nsHKw, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        private OnDescriptorWrite(BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            super(null);
            this.descriptor = bluetoothGattDescriptor;
            this.status = i;
        }
    }
}
