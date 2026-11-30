package ot;

import android.bluetooth.BluetoothGattCharacteristic;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ot.k, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lot/k;", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", StringUtils.EMPTY, "value", "<init>", "(Landroid/bluetooth/BluetoothGattCharacteristic;[B)V", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "Landroid/bluetooth/BluetoothGattCharacteristic;", "a", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "[B", "b", "()[B", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnCharacteristicChanged {

    @NotNull
    private final BluetoothGattCharacteristic characteristic;

    @NotNull
    private final byte[] value;

    public OnCharacteristicChanged(@NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, "characteristic");
        Intrinsics.checkNotNullParameter(bArr, "value");
        this.characteristic = bluetoothGattCharacteristic;
        this.value = bArr;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final BluetoothGattCharacteristic getCharacteristic() {
        return this.characteristic;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(OnCharacteristicChanged.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.headless.ble.gatt.OnCharacteristicChanged");
        OnCharacteristicChanged onCharacteristicChanged = (OnCharacteristicChanged) other;
        return Intrinsics.areEqual(this.characteristic, onCharacteristicChanged.characteristic) && Arrays.equals(this.value, onCharacteristicChanged.value);
    }

    public int hashCode() {
        return (this.characteristic.hashCode() * 31) + Arrays.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "OnCharacteristicChanged(characteristic=" + this.characteristic + ", value=" + Arrays.toString(this.value) + ")";
    }
}
