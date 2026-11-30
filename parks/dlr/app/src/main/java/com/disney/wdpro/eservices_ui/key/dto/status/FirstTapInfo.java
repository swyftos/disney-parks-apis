package com.disney.wdpro.eservices_ui.key.dto.status;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "Landroid/os/Parcelable;", "deviceIdentifier", "Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceIdentifier;", "detail", "Lcom/disney/wdpro/eservices_ui/key/dto/status/Detail;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceIdentifier;Lcom/disney/wdpro/eservices_ui/key/dto/status/Detail;Ljava/lang/String;)V", "getDeviceIdentifier", "()Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceIdentifier;", "setDeviceIdentifier", "(Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceIdentifier;)V", "getDetail", "()Lcom/disney/wdpro/eservices_ui/key/dto/status/Detail;", "setDetail", "(Lcom/disney/wdpro/eservices_ui/key/dto/status/Detail;)V", "getReservationNumber", "()Ljava/lang/String;", "setReservationNumber", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class FirstTapInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FirstTapInfo> CREATOR = new Creator();

    @SerializedName("firstTapDetail")
    @Nullable
    private Detail detail;

    @Nullable
    private DeviceIdentifier deviceIdentifier;

    @Nullable
    private String reservationNumber;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FirstTapInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FirstTapInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FirstTapInfo((DeviceIdentifier) parcel.readParcelable(FirstTapInfo.class.getClassLoader()), (Detail) parcel.readParcelable(FirstTapInfo.class.getClassLoader()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FirstTapInfo[] newArray(int i) {
            return new FirstTapInfo[i];
        }
    }

    @JvmOverloads
    public FirstTapInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FirstTapInfo copy$default(FirstTapInfo firstTapInfo, DeviceIdentifier deviceIdentifier, Detail detail, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            deviceIdentifier = firstTapInfo.getDeviceIdentifier();
        }
        if ((i & 2) != 0) {
            detail = firstTapInfo.getDetail();
        }
        if ((i & 4) != 0) {
            str = firstTapInfo.getReservationNumber();
        }
        return firstTapInfo.copy(deviceIdentifier, detail, str);
    }

    @Nullable
    public final DeviceIdentifier component1() {
        return getDeviceIdentifier();
    }

    @Nullable
    public final Detail component2() {
        return getDetail();
    }

    @Nullable
    public final String component3() {
        return getReservationNumber();
    }

    @NotNull
    public final FirstTapInfo copy(@Nullable DeviceIdentifier deviceIdentifier, @Nullable Detail detail, @Nullable String reservationNumber) {
        return new FirstTapInfo(deviceIdentifier, detail, reservationNumber);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirstTapInfo)) {
            return false;
        }
        FirstTapInfo firstTapInfo = (FirstTapInfo) other;
        return Intrinsics.areEqual(getDeviceIdentifier(), firstTapInfo.getDeviceIdentifier()) && Intrinsics.areEqual(getDetail(), firstTapInfo.getDetail()) && Intrinsics.areEqual(getReservationNumber(), firstTapInfo.getReservationNumber());
    }

    @Nullable
    public Detail getDetail() {
        return this.detail;
    }

    @Nullable
    public DeviceIdentifier getDeviceIdentifier() {
        return this.deviceIdentifier;
    }

    @Nullable
    public String getReservationNumber() {
        return this.reservationNumber;
    }

    public int hashCode() {
        return ((((getDeviceIdentifier() == null ? 0 : getDeviceIdentifier().hashCode()) * 31) + (getDetail() == null ? 0 : getDetail().hashCode())) * 31) + (getReservationNumber() != null ? getReservationNumber().hashCode() : 0);
    }

    public void setDetail(@Nullable Detail detail) {
        this.detail = detail;
    }

    public void setDeviceIdentifier(@Nullable DeviceIdentifier deviceIdentifier) {
        this.deviceIdentifier = deviceIdentifier;
    }

    public void setReservationNumber(@Nullable String str) {
        this.reservationNumber = str;
    }

    @NotNull
    public String toString() {
        return "FirstTapInfo(deviceIdentifier=" + getDeviceIdentifier() + ", detail=" + getDetail() + ", reservationNumber=" + getReservationNumber() + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.deviceIdentifier, flags);
        dest.writeParcelable(this.detail, flags);
        dest.writeString(this.reservationNumber);
    }

    @JvmOverloads
    public FirstTapInfo(@Nullable DeviceIdentifier deviceIdentifier) {
        this(deviceIdentifier, null, null, 6, null);
    }

    @JvmOverloads
    public FirstTapInfo(@Nullable DeviceIdentifier deviceIdentifier, @Nullable Detail detail) {
        this(deviceIdentifier, detail, null, 4, null);
    }

    @JvmOverloads
    public FirstTapInfo(@Nullable DeviceIdentifier deviceIdentifier, @Nullable Detail detail, @Nullable String str) {
        this.deviceIdentifier = deviceIdentifier;
        this.detail = detail;
        this.reservationNumber = str;
    }

    public /* synthetic */ FirstTapInfo(DeviceIdentifier deviceIdentifier, Detail detail, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : deviceIdentifier, (i & 2) != 0 ? null : detail, (i & 4) != 0 ? null : str);
    }
}
