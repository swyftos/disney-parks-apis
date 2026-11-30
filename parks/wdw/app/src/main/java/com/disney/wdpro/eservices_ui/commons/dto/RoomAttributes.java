package com.disney.wdpro.eservices_ui.commons.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\b\u0010*\u001a\u00020!H\u0016J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0018\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020!H\u0016R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u00061"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/RoomAttributes;", "Landroid/os/Parcelable;", "number", "", ResortConfigurationModel.MB_DESC_KEY, "typeCode", "floor", "theme", "building", "travelComponentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "setNumber", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getTypeCode", "setTypeCode", "getFloor", "setFloor", "getTheme", "setTheme", "getBuilding", "setBuilding", "getTravelComponentId", "setTravelComponentId", "equals", "", "other", "", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class RoomAttributes implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RoomAttributes> CREATOR = new Creator();

    @SerializedName(alternate = {"location"}, value = "building")
    @Nullable
    private String building;

    @Nullable
    private String description;

    @Nullable
    private String floor;

    @SerializedName(alternate = {CommonNewRelicUtils.ROOM_NUMBER_KEY}, value = "number")
    @Nullable
    private String number;

    @Nullable
    private String theme;

    @Nullable
    private String travelComponentId;

    @SerializedName(alternate = {"roomTypeCode"}, value = "typeCode")
    @Nullable
    private String typeCode;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RoomAttributes> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RoomAttributes createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RoomAttributes(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RoomAttributes[] newArray(int i) {
            return new RoomAttributes[i];
        }
    }

    public RoomAttributes() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ RoomAttributes copy$default(RoomAttributes roomAttributes, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = roomAttributes.getNumber();
        }
        if ((i & 2) != 0) {
            str2 = roomAttributes.getDescription();
        }
        if ((i & 4) != 0) {
            str3 = roomAttributes.getTypeCode();
        }
        if ((i & 8) != 0) {
            str4 = roomAttributes.getFloor();
        }
        if ((i & 16) != 0) {
            str5 = roomAttributes.getTheme();
        }
        if ((i & 32) != 0) {
            str6 = roomAttributes.getBuilding();
        }
        if ((i & 64) != 0) {
            str7 = roomAttributes.getTravelComponentId();
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return roomAttributes.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @Nullable
    public final String component1() {
        return getNumber();
    }

    @Nullable
    public final String component2() {
        return getDescription();
    }

    @Nullable
    public final String component3() {
        return getTypeCode();
    }

    @Nullable
    public final String component4() {
        return getFloor();
    }

    @Nullable
    public final String component5() {
        return getTheme();
    }

    @Nullable
    public final String component6() {
        return getBuilding();
    }

    @Nullable
    public final String component7() {
        return getTravelComponentId();
    }

    @NotNull
    public final RoomAttributes copy(@Nullable String number, @Nullable String description, @Nullable String typeCode, @Nullable String floor, @Nullable String theme, @Nullable String building, @Nullable String travelComponentId) {
        return new RoomAttributes(number, description, typeCode, floor, theme, building, travelComponentId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && Intrinsics.areEqual(getClass(), other.getClass())) {
            RoomAttributes roomAttributes = (RoomAttributes) other;
            if (Intrinsics.areEqual(getNumber(), roomAttributes.getNumber()) && Intrinsics.areEqual(getDescription(), roomAttributes.getDescription()) && Intrinsics.areEqual(getTypeCode(), roomAttributes.getTypeCode()) && Intrinsics.areEqual(getFloor(), roomAttributes.getFloor()) && Intrinsics.areEqual(getTheme(), roomAttributes.getTheme()) && Intrinsics.areEqual(getBuilding(), roomAttributes.getBuilding()) && Intrinsics.areEqual(getTravelComponentId(), roomAttributes.getTravelComponentId())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public String getBuilding() {
        return this.building;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getFloor() {
        return this.floor;
    }

    @Nullable
    public String getNumber() {
        return this.number;
    }

    @Nullable
    public String getTheme() {
        return this.theme;
    }

    @Nullable
    public String getTravelComponentId() {
        return this.travelComponentId;
    }

    @Nullable
    public String getTypeCode() {
        return this.typeCode;
    }

    public int hashCode() {
        return Objects.hash(getNumber(), getDescription(), getTypeCode(), getFloor(), getTheme(), getBuilding(), getTravelComponentId());
    }

    public void setBuilding(@Nullable String str) {
        this.building = str;
    }

    public void setDescription(@Nullable String str) {
        this.description = str;
    }

    public void setFloor(@Nullable String str) {
        this.floor = str;
    }

    public void setNumber(@Nullable String str) {
        this.number = str;
    }

    public void setTheme(@Nullable String str) {
        this.theme = str;
    }

    public void setTravelComponentId(@Nullable String str) {
        this.travelComponentId = str;
    }

    public void setTypeCode(@Nullable String str) {
        this.typeCode = str;
    }

    @NotNull
    public String toString() {
        return "RoomAttributes(number=" + getNumber() + ", description=" + getDescription() + ", typeCode=" + getTypeCode() + ", floor=" + getFloor() + ", theme=" + getTheme() + ", building=" + getBuilding() + ", travelComponentId=" + getTravelComponentId() + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.number);
        dest.writeString(this.description);
        dest.writeString(this.typeCode);
        dest.writeString(this.floor);
        dest.writeString(this.theme);
        dest.writeString(this.building);
        dest.writeString(this.travelComponentId);
    }

    public RoomAttributes(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.number = str;
        this.description = str2;
        this.typeCode = str3;
        this.floor = str4;
        this.theme = str5;
        this.building = str6;
        this.travelComponentId = str7;
    }

    public /* synthetic */ RoomAttributes(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
