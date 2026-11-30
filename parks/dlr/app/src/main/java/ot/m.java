package ot;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\b\t\n\u0005\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lot/m;", StringUtils.EMPTY, "<init>", "()V", "Lot/h;", "a", "()I", "status", "f", "e", "g", "b", "c", "d", "Lot/m$a;", "Lot/m$b;", "Lot/m$c;", "Lot/m$d;", "Lot/m$e;", "Lot/m$f;", "Lot/m$g;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class m {

    /* JADX INFO: renamed from: ot.m$a, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lot/m$a;", "Lot/m;", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", StringUtils.EMPTY, "value", "Lot/h;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattCharacteristic;[BILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getCharacteristic", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "[B", "getValue", "()[B", "I", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnCharacteristicRead extends m {

        @NotNull
        private final BluetoothGattCharacteristic characteristic;
        private final int status;

        @NotNull
        private final byte[] value;

        public /* synthetic */ OnCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattCharacteristic, bArr, i);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCharacteristicRead)) {
                return false;
            }
            OnCharacteristicRead onCharacteristicRead = (OnCharacteristicRead) other;
            return Intrinsics.areEqual(this.characteristic, onCharacteristicRead.characteristic) && Intrinsics.areEqual(this.value, onCharacteristicRead.value) && h.d(this.status, onCharacteristicRead.status);
        }

        public int hashCode() {
            return (((this.characteristic.hashCode() * 31) + Arrays.hashCode(this.value)) * 31) + h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnCharacteristicRead(characteristic=" + this.characteristic + ", value=" + Arrays.toString(this.value) + ", status=" + h.f(this.status) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private OnCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, "characteristic");
            Intrinsics.checkNotNullParameter(bArr, "value");
            this.characteristic = bluetoothGattCharacteristic;
            this.value = bArr;
            this.status = i;
        }
    }

    /* JADX INFO: renamed from: ot.m$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lot/m$b;", "Lot/m;", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "Lot/h;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattCharacteristic;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getCharacteristic", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "I", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnCharacteristicWrite extends m {

        @NotNull
        private final BluetoothGattCharacteristic characteristic;
        private final int status;

        public /* synthetic */ OnCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattCharacteristic, i);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCharacteristicWrite)) {
                return false;
            }
            OnCharacteristicWrite onCharacteristicWrite = (OnCharacteristicWrite) other;
            return Intrinsics.areEqual(this.characteristic, onCharacteristicWrite.characteristic) && h.d(this.status, onCharacteristicWrite.status);
        }

        public int hashCode() {
            return (this.characteristic.hashCode() * 31) + h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnCharacteristicWrite(characteristic=" + this.characteristic + ", status=" + h.f(this.status) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private OnCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, "characteristic");
            this.characteristic = bluetoothGattCharacteristic;
            this.status = i;
        }
    }

    /* JADX INFO: renamed from: ot.m$c, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lot/m$c;", "Lot/m;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", StringUtils.EMPTY, "value", "Lot/h;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattDescriptor;[BILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattDescriptor;", "getDescriptor", "()Landroid/bluetooth/BluetoothGattDescriptor;", "[B", "getValue", "()[B", "I", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnDescriptorRead extends m {

        @NotNull
        private final BluetoothGattDescriptor descriptor;
        private final int status;

        @NotNull
        private final byte[] value;

        public /* synthetic */ OnDescriptorRead(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattDescriptor, bArr, i);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDescriptorRead)) {
                return false;
            }
            OnDescriptorRead onDescriptorRead = (OnDescriptorRead) other;
            return Intrinsics.areEqual(this.descriptor, onDescriptorRead.descriptor) && Intrinsics.areEqual(this.value, onDescriptorRead.value) && h.d(this.status, onDescriptorRead.status);
        }

        public int hashCode() {
            return (((this.descriptor.hashCode() * 31) + Arrays.hashCode(this.value)) * 31) + h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnDescriptorRead(descriptor=" + this.descriptor + ", value=" + Arrays.toString(this.value) + ", status=" + h.f(this.status) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private OnDescriptorRead(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(bArr, "value");
            this.descriptor = bluetoothGattDescriptor;
            this.value = bArr;
            this.status = i;
        }
    }

    /* JADX INFO: renamed from: ot.m$d, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lot/m$d;", "Lot/m;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "Lot/h;", "status", "<init>", "(Landroid/bluetooth/BluetoothGattDescriptor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Landroid/bluetooth/BluetoothGattDescriptor;", "getDescriptor", "()Landroid/bluetooth/BluetoothGattDescriptor;", "I", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnDescriptorWrite extends m {

        @NotNull
        private final BluetoothGattDescriptor descriptor;
        private final int status;

        public /* synthetic */ OnDescriptorWrite(BluetoothGattDescriptor bluetoothGattDescriptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bluetoothGattDescriptor, i);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDescriptorWrite)) {
                return false;
            }
            OnDescriptorWrite onDescriptorWrite = (OnDescriptorWrite) other;
            return Intrinsics.areEqual(this.descriptor, onDescriptorWrite.descriptor) && h.d(this.status, onDescriptorWrite.status);
        }

        public int hashCode() {
            return (this.descriptor.hashCode() * 31) + h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnDescriptorWrite(descriptor=" + this.descriptor + ", status=" + h.f(this.status) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private OnDescriptorWrite(BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, "descriptor");
            this.descriptor = bluetoothGattDescriptor;
            this.status = i;
        }
    }

    /* JADX INFO: renamed from: ot.m$e, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lot/m$e;", "Lot/m;", StringUtils.EMPTY, "mtu", "Lot/h;", "status", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "getMtu", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnMtuChanged extends m {
        private final int mtu;
        private final int status;

        public /* synthetic */ OnMtuChanged(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMtuChanged)) {
                return false;
            }
            OnMtuChanged onMtuChanged = (OnMtuChanged) other;
            return this.mtu == onMtuChanged.mtu && h.d(this.status, onMtuChanged.status);
        }

        public int hashCode() {
            return (Integer.hashCode(this.mtu) * 31) + h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnMtuChanged(mtu=" + this.mtu + ", status=" + h.f(this.status) + ")";
        }

        private OnMtuChanged(int i, int i2) {
            super(null);
            this.mtu = i;
            this.status = i2;
        }
    }

    /* JADX INFO: renamed from: ot.m$f, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lot/m$f;", "Lot/m;", StringUtils.EMPTY, "rssi", "Lot/h;", "status", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "getRssi", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnReadRemoteRssi extends m {
        private final int rssi;
        private final int status;

        public /* synthetic */ OnReadRemoteRssi(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnReadRemoteRssi)) {
                return false;
            }
            OnReadRemoteRssi onReadRemoteRssi = (OnReadRemoteRssi) other;
            return this.rssi == onReadRemoteRssi.rssi && h.d(this.status, onReadRemoteRssi.status);
        }

        public int hashCode() {
            return (Integer.hashCode(this.rssi) * 31) + h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnReadRemoteRssi(rssi=" + this.rssi + ", status=" + h.f(this.status) + ")";
        }

        private OnReadRemoteRssi(int i, int i2) {
            super(null);
            this.rssi = i;
            this.status = i2;
        }
    }

    /* JADX INFO: renamed from: ot.m$g, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lot/m$g;", "Lot/m;", "Lot/h;", "status", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "a", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnServicesDiscovered extends m {
        private final int status;

        public /* synthetic */ OnServicesDiscovered(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        @Override // ot.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnServicesDiscovered) && h.d(this.status, ((OnServicesDiscovered) other).status);
        }

        public int hashCode() {
            return h.e(this.status);
        }

        @NotNull
        public String toString() {
            return "OnServicesDiscovered(status=" + h.f(this.status) + ")";
        }

        private OnServicesDiscovered(int i) {
            super(null);
            this.status = i;
        }
    }

    public /* synthetic */ m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract int getStatus();

    private m() {
    }
}
