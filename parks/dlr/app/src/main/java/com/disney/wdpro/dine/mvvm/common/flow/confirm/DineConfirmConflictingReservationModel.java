package com.disney.wdpro.dine.mvvm.common.flow.confirm;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "id", "", "facilityId", "facilityName", "facilityAncestorParkName", "facilityAncestorLocationName", "facilityImageUrl", "defaultIcon", "formattedStartDateTime", "partySize", "", "mealPeriodName", "numAddOns", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()Ljava/lang/String;", "getFacilityId", "getFacilityName", "getFacilityAncestorParkName", "getFacilityAncestorLocationName", "getFacilityImageUrl", "getDefaultIcon", "getFormattedStartDateTime", "getPartySize", "()I", "getMealPeriodName", "getNumAddOns", "writeToParcel", "", "flags", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineConfirmConflictingReservationModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineConfirmConflictingReservationModel.kt\ncom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,62:1\n12#2,4:63\n*S KotlinDebug\n*F\n+ 1 DineConfirmConflictingReservationModel.kt\ncom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel\n*L\n57#1:63,4\n*E\n"})
public final class DineConfirmConflictingReservationModel implements KParcelable {

    @Nullable
    private final String defaultIcon;

    @Nullable
    private final String facilityAncestorLocationName;

    @Nullable
    private final String facilityAncestorParkName;

    @NotNull
    private final String facilityId;

    @Nullable
    private final String facilityImageUrl;

    @NotNull
    private final String facilityName;

    @NotNull
    private final String formattedStartDateTime;

    @NotNull
    private final String id;

    @NotNull
    private final String mealPeriodName;
    private final int numAddOns;
    private final int partySize;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<DineConfirmConflictingReservationModel> CREATOR = new Parcelable.Creator<DineConfirmConflictingReservationModel>() { // from class: com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmConflictingReservationModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public DineConfirmConflictingReservationModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new DineConfirmConflictingReservationModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public DineConfirmConflictingReservationModel[] newArray(int size) {
            return new DineConfirmConflictingReservationModel[size];
        }
    };

    public DineConfirmConflictingReservationModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull String str8, int i, @NotNull String str9, int i2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        Intrinsics.checkNotNullParameter(str3, "facilityName");
        Intrinsics.checkNotNullParameter(str8, "formattedStartDateTime");
        Intrinsics.checkNotNullParameter(str9, "mealPeriodName");
        this.id = str;
        this.facilityId = str2;
        this.facilityName = str3;
        this.facilityAncestorParkName = str4;
        this.facilityAncestorLocationName = str5;
        this.facilityImageUrl = str6;
        this.defaultIcon = str7;
        this.formattedStartDateTime = str8;
        this.partySize = i;
        this.mealPeriodName = str9;
        this.numAddOns = i2;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @Nullable
    public final String getDefaultIcon() {
        return this.defaultIcon;
    }

    @Nullable
    public final String getFacilityAncestorLocationName() {
        return this.facilityAncestorLocationName;
    }

    @Nullable
    public final String getFacilityAncestorParkName() {
        return this.facilityAncestorParkName;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityImageUrl() {
        return this.facilityImageUrl;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final String getFormattedStartDateTime() {
        return this.formattedStartDateTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    public final int getNumAddOns() {
        return this.numAddOns;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.facilityId);
        parcel.writeString(this.facilityName);
        parcel.writeString(this.facilityAncestorParkName);
        parcel.writeString(this.facilityAncestorLocationName);
        parcel.writeString(this.facilityImageUrl);
        parcel.writeString(this.defaultIcon);
        parcel.writeString(this.formattedStartDateTime);
        parcel.writeInt(this.partySize);
        parcel.writeString(this.mealPeriodName);
        parcel.writeInt(this.numAddOns);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DineConfirmConflictingReservationModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String str4 = string8 == null ? "" : string8;
        int i = parcel.readInt();
        String string9 = parcel.readString();
        this(str, str2, str3, string4, string5, string6, string7, str4, i, string9 == null ? "" : string9, parcel.readInt());
    }
}
