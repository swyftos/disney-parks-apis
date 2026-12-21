package com.allegion.accessblecredential.ble;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.core.AllegionBleDevice;
import com.allegion.core.enums.AlBLEDeviceType;
import com.allegion.core.enums.ProtocolBlockType;
import com.amplitude.core.events.Plan;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rBG\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013B\u000f\b\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\b\u0010%\u001a\u00020\nH\u0016J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\nH\u0016R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001fR\u001a\u0010 \u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006+"}, d2 = {"Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "Lcom/allegion/core/AllegionBleDevice;", "Landroid/os/Parcelable;", BuildConfig.DEVICE_KEY_REFERENCE, "Landroid/bluetooth/BluetoothDevice;", "serial", "", "deviceType", "Lcom/allegion/core/enums/AlBLEDeviceType;", "rssi", "", "deviceProtocolVersion", "Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "(Landroid/bluetooth/BluetoothDevice;[BLcom/allegion/core/enums/AlBLEDeviceType;ILcom/allegion/accessblecredential/enums/AlProtocolVersion;)V", "deviceFeatures", "Ljava/util/EnumSet;", "Lcom/allegion/core/enums/ProtocolBlockType;", "isShortRange", "", "(Landroid/bluetooth/BluetoothDevice;[BLcom/allegion/core/enums/AlBLEDeviceType;ILjava/util/EnumSet;Lcom/allegion/accessblecredential/enums/AlProtocolVersion;Z)V", Plan.AMP_PLAN_SOURCE, "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "<set-?>", "bluetoothDevice", "getBluetoothDevice", "()Landroid/bluetooth/BluetoothDevice;", "getDeviceFeatures", "()Ljava/util/EnumSet;", "getDeviceProtocolVersion", "()Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "()Z", "rssiSearchValue", "getRssiSearchValue", "()I", "setRssiSearchValue", "(I)V", "describeContents", "writeToParcel", "", "dest", "flags", "CREATOR", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class CredentialBLEDevice extends AllegionBleDevice implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private BluetoothDevice bluetoothDevice;

    @NotNull
    private final EnumSet<ProtocolBlockType> deviceFeatures;

    @NotNull
    private final AlProtocolVersion deviceProtocolVersion;
    private final boolean isShortRange;
    private int rssiSearchValue;

    /* JADX INFO: renamed from: com.allegion.accessblecredential.ble.CredentialBLEDevice$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/allegion/accessblecredential/ble/CredentialBLEDevice$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CredentialBLEDevice> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CredentialBLEDevice createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CredentialBLEDevice(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CredentialBLEDevice[] newArray(int size) {
            return new CredentialBLEDevice[size];
        }
    }

    public /* synthetic */ CredentialBLEDevice(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final BluetoothDevice getBluetoothDevice() {
        return this.bluetoothDevice;
    }

    @NotNull
    public final EnumSet<ProtocolBlockType> getDeviceFeatures() {
        return this.deviceFeatures;
    }

    @NotNull
    public final AlProtocolVersion getDeviceProtocolVersion() {
        return this.deviceProtocolVersion;
    }

    public final int getRssiSearchValue() {
        return this.rssiSearchValue;
    }

    /* JADX INFO: renamed from: isShortRange, reason: from getter */
    public final boolean getIsShortRange() {
        return this.isShortRange;
    }

    public final void setRssiSearchValue(int i) {
        this.rssiSearchValue = i;
    }

    @Override // com.allegion.core.AllegionBleDevice, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeInt(this.rssiSearchValue);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CredentialBLEDevice(@NotNull BluetoothDevice bluetoothDevice, @NotNull byte[] bArr, @NotNull AlBLEDeviceType alBLEDeviceType, int i, @NotNull AlProtocolVersion alProtocolVersion) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(bArr, "serial");
        Intrinsics.checkNotNullParameter(alBLEDeviceType, "deviceType");
        Intrinsics.checkNotNullParameter(alProtocolVersion, "deviceProtocolVersion");
        EnumSet enumSetNoneOf = EnumSet.noneOf(ProtocolBlockType.class);
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(...)");
        this(bluetoothDevice, bArr, alBLEDeviceType, i, enumSetNoneOf, alProtocolVersion, false, 64, null);
    }

    public /* synthetic */ CredentialBLEDevice(BluetoothDevice bluetoothDevice, byte[] bArr, AlBLEDeviceType alBLEDeviceType, int i, EnumSet enumSet, AlProtocolVersion alProtocolVersion, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothDevice, bArr, alBLEDeviceType, i, enumSet, alProtocolVersion, (i2 & 64) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialBLEDevice(@NotNull BluetoothDevice bluetoothDevice, @NotNull byte[] bArr, @NotNull AlBLEDeviceType alBLEDeviceType, int i, @NotNull EnumSet<ProtocolBlockType> enumSet, @NotNull AlProtocolVersion alProtocolVersion, boolean z) {
        super(bluetoothDevice.getName(), bluetoothDevice.getAddress(), bArr, alBLEDeviceType);
        Intrinsics.checkNotNullParameter(bluetoothDevice, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(bArr, "serial");
        Intrinsics.checkNotNullParameter(alBLEDeviceType, "deviceType");
        Intrinsics.checkNotNullParameter(enumSet, "deviceFeatures");
        Intrinsics.checkNotNullParameter(alProtocolVersion, "deviceProtocolVersion");
        this.bluetoothDevice = bluetoothDevice;
        this.rssiSearchValue = i;
        this.deviceFeatures = enumSet;
        this.deviceProtocolVersion = alProtocolVersion;
        this.isShortRange = z;
    }

    private CredentialBLEDevice(Parcel parcel) {
        super(parcel);
        EnumSet<ProtocolBlockType> enumSetNoneOf = EnumSet.noneOf(ProtocolBlockType.class);
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(...)");
        this.deviceFeatures = enumSetNoneOf;
        this.deviceProtocolVersion = AlProtocolVersion.PLATINUM_V1;
        this.isShortRange = false;
    }
}
