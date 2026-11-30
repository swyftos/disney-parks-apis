package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J`\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationFlex;", "Landroid/os/Parcelable;", "available", "", "preexistingPlan", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "", "enrollmentStartTime", "displayEnrollmentStartTime", "statusInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPreexistingPlan", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "()Ljava/lang/String;", "getEnrollmentStartTime", "getDisplayEnrollmentStartTime", "getStatusInfo", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationFlex;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModificationFlex implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionModificationFlex> CREATOR = new Creator();

    @Nullable
    private final Boolean available;

    @Nullable
    private final String displayEnrollmentStartTime;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final LocalTime enrollmentStartTime;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Boolean preexistingPlan;

    @NotNull
    private final ProductStatusInfoDomainModel statusInfo;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionModificationFlex> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionModificationFlex createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new OrionModificationFlex(boolValueOf, boolValueOf2, (LocalTime) parcel.readSerializable(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), ProductStatusInfoDomainModel.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionModificationFlex[] newArray(int i) {
            return new OrionModificationFlex[i];
        }
    }

    public OrionModificationFlex(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable LocalTime localTime, @Nullable String str, @Nullable LocalTime localTime2, @Nullable String str2, @NotNull ProductStatusInfoDomainModel productStatusInfoDomainModel) {
        Intrinsics.checkNotNullParameter(productStatusInfoDomainModel, "statusInfo");
        this.available = bool;
        this.preexistingPlan = bool2;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str;
        this.enrollmentStartTime = localTime2;
        this.displayEnrollmentStartTime = str2;
        this.statusInfo = productStatusInfoDomainModel;
    }

    public static /* synthetic */ OrionModificationFlex copy$default(OrionModificationFlex orionModificationFlex, Boolean bool, Boolean bool2, LocalTime localTime, String str, LocalTime localTime2, String str2, ProductStatusInfoDomainModel productStatusInfoDomainModel, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = orionModificationFlex.available;
        }
        if ((i & 2) != 0) {
            bool2 = orionModificationFlex.preexistingPlan;
        }
        if ((i & 4) != 0) {
            localTime = orionModificationFlex.nextAvailableTime;
        }
        if ((i & 8) != 0) {
            str = orionModificationFlex.displayNextAvailableTime;
        }
        if ((i & 16) != 0) {
            localTime2 = orionModificationFlex.enrollmentStartTime;
        }
        if ((i & 32) != 0) {
            str2 = orionModificationFlex.displayEnrollmentStartTime;
        }
        if ((i & 64) != 0) {
            productStatusInfoDomainModel = orionModificationFlex.statusInfo;
        }
        String str3 = str2;
        ProductStatusInfoDomainModel productStatusInfoDomainModel2 = productStatusInfoDomainModel;
        LocalTime localTime3 = localTime2;
        LocalTime localTime4 = localTime;
        return orionModificationFlex.copy(bool, bool2, localTime4, str, localTime3, str3, productStatusInfoDomainModel2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ProductStatusInfoDomainModel getStatusInfo() {
        return this.statusInfo;
    }

    @NotNull
    public final OrionModificationFlex copy(@Nullable Boolean available, @Nullable Boolean preexistingPlan, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable LocalTime enrollmentStartTime, @Nullable String displayEnrollmentStartTime, @NotNull ProductStatusInfoDomainModel statusInfo) {
        Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
        return new OrionModificationFlex(available, preexistingPlan, nextAvailableTime, displayNextAvailableTime, enrollmentStartTime, displayEnrollmentStartTime, statusInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModificationFlex)) {
            return false;
        }
        OrionModificationFlex orionModificationFlex = (OrionModificationFlex) other;
        return Intrinsics.areEqual(this.available, orionModificationFlex.available) && Intrinsics.areEqual(this.preexistingPlan, orionModificationFlex.preexistingPlan) && Intrinsics.areEqual(this.nextAvailableTime, orionModificationFlex.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, orionModificationFlex.displayNextAvailableTime) && Intrinsics.areEqual(this.enrollmentStartTime, orionModificationFlex.enrollmentStartTime) && Intrinsics.areEqual(this.displayEnrollmentStartTime, orionModificationFlex.displayEnrollmentStartTime) && Intrinsics.areEqual(this.statusInfo, orionModificationFlex.statusInfo);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @NotNull
    public final ProductStatusInfoDomainModel getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.preexistingPlan;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextAvailableTime;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime2 = this.enrollmentStartTime;
        int iHashCode5 = (iHashCode4 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str2 = this.displayEnrollmentStartTime;
        return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.statusInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionModificationFlex(available=" + this.available + ", preexistingPlan=" + this.preexistingPlan + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", enrollmentStartTime=" + this.enrollmentStartTime + ", displayEnrollmentStartTime=" + this.displayEnrollmentStartTime + ", statusInfo=" + this.statusInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.available;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.preexistingPlan;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeSerializable(this.nextAvailableTime);
        dest.writeString(this.displayNextAvailableTime);
        dest.writeSerializable(this.enrollmentStartTime);
        dest.writeString(this.displayEnrollmentStartTime);
        this.statusInfo.writeToParcel(dest, flags);
    }
}
