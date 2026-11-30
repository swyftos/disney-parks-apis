package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001ABw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0094\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u00020\u00032\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u000206HÖ\u0001J\t\u0010;\u001a\u00020\u0006HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000206R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b&\u0010\u0016R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b'\u0010\u0016¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "Landroid/os/Parcelable;", "available", "", "segments", "", "", "preexistingPlan", "nextAvailableTime", "Ljava/time/LocalTime;", "displayNextAvailableTime", "enrollmentStartTime", "displayEnrollmentStartTime", "statusInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "preexistingPlanData", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex$OrionFlexPreexistingPlanData;", "canModify", "canRedeem", "<init>", "(Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex$OrionFlexPreexistingPlanData;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSegments", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getPreexistingPlan", "getNextAvailableTime", "()Ljava/time/LocalTime;", "getDisplayNextAvailableTime", "()Ljava/lang/String;", "getEnrollmentStartTime", "getDisplayEnrollmentStartTime", "getStatusInfo", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "getPreexistingPlanData", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex$OrionFlexPreexistingPlanData;", "getCanModify", "getCanRedeem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex$OrionFlexPreexistingPlanData;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "OrionFlexPreexistingPlanData", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlex implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionFlex> CREATOR = new Creator();

    @Nullable
    private final Boolean available;

    @Nullable
    private final Boolean canModify;

    @Nullable
    private final Boolean canRedeem;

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

    @Nullable
    private final OrionFlexPreexistingPlanData preexistingPlanData;

    @NotNull
    private final String[] segments;

    @NotNull
    private final ProductStatusInfoDomainModel statusInfo;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlex> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlex createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            OrionFlexPreexistingPlanData orionFlexPreexistingPlanData;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String[] strArrCreateStringArray = parcel.createStringArray();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            Boolean bool = boolValueOf2;
            String string = parcel.readString();
            LocalTime localTime2 = (LocalTime) parcel.readSerializable();
            String string2 = parcel.readString();
            ProductStatusInfoDomainModel productStatusInfoDomainModelCreateFromParcel = ProductStatusInfoDomainModel.CREATOR.createFromParcel(parcel);
            OrionFlexPreexistingPlanData orionFlexPreexistingPlanDataCreateFromParcel = parcel.readInt() == 0 ? null : OrionFlexPreexistingPlanData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
                orionFlexPreexistingPlanData = orionFlexPreexistingPlanDataCreateFromParcel;
            } else {
                orionFlexPreexistingPlanData = orionFlexPreexistingPlanDataCreateFromParcel;
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new OrionFlex(boolValueOf, strArrCreateStringArray, bool, localTime, string, localTime2, string2, productStatusInfoDomainModelCreateFromParcel, orionFlexPreexistingPlanData, boolValueOf3, boolValueOf4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlex[] newArray(int i) {
            return new OrionFlex[i];
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex$OrionFlexPreexistingPlanData;", "Landroid/os/Parcelable;", EADetailsManagerImpl.ENTITLEMENT_ID, "", "startDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getEntitlementId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexPreexistingPlanData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<OrionFlexPreexistingPlanData> CREATOR = new Creator();

        @NotNull
        private final String entitlementId;

        @Nullable
        private final LocalDateTime startDateTime;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionFlexPreexistingPlanData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionFlexPreexistingPlanData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionFlexPreexistingPlanData(parcel.readString(), (LocalDateTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionFlexPreexistingPlanData[] newArray(int i) {
                return new OrionFlexPreexistingPlanData[i];
            }
        }

        public OrionFlexPreexistingPlanData(@NotNull String str, @Nullable LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.ENTITLEMENT_ID);
            this.entitlementId = str;
            this.startDateTime = localDateTime;
        }

        public static /* synthetic */ OrionFlexPreexistingPlanData copy$default(OrionFlexPreexistingPlanData orionFlexPreexistingPlanData, String str, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionFlexPreexistingPlanData.entitlementId;
            }
            if ((i & 2) != 0) {
                localDateTime = orionFlexPreexistingPlanData.startDateTime;
            }
            return orionFlexPreexistingPlanData.copy(str, localDateTime);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        public final OrionFlexPreexistingPlanData copy(@NotNull String entitlementId, @Nullable LocalDateTime startDateTime) {
            Intrinsics.checkNotNullParameter(entitlementId, EADetailsManagerImpl.ENTITLEMENT_ID);
            return new OrionFlexPreexistingPlanData(entitlementId, startDateTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexPreexistingPlanData)) {
                return false;
            }
            OrionFlexPreexistingPlanData orionFlexPreexistingPlanData = (OrionFlexPreexistingPlanData) other;
            return Intrinsics.areEqual(this.entitlementId, orionFlexPreexistingPlanData.entitlementId) && Intrinsics.areEqual(this.startDateTime, orionFlexPreexistingPlanData.startDateTime);
        }

        @NotNull
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        @Nullable
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            int iHashCode = this.entitlementId.hashCode() * 31;
            LocalDateTime localDateTime = this.startDateTime;
            return iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionFlexPreexistingPlanData(entitlementId=" + this.entitlementId + ", startDateTime=" + this.startDateTime + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.entitlementId);
            dest.writeSerializable(this.startDateTime);
        }
    }

    public OrionFlex(@Nullable Boolean bool, @NotNull String[] strArr, @Nullable Boolean bool2, @Nullable LocalTime localTime, @Nullable String str, @Nullable LocalTime localTime2, @Nullable String str2, @NotNull ProductStatusInfoDomainModel productStatusInfoDomainModel, @Nullable OrionFlexPreexistingPlanData orionFlexPreexistingPlanData, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        Intrinsics.checkNotNullParameter(strArr, "segments");
        Intrinsics.checkNotNullParameter(productStatusInfoDomainModel, "statusInfo");
        this.available = bool;
        this.segments = strArr;
        this.preexistingPlan = bool2;
        this.nextAvailableTime = localTime;
        this.displayNextAvailableTime = str;
        this.enrollmentStartTime = localTime2;
        this.displayEnrollmentStartTime = str2;
        this.statusInfo = productStatusInfoDomainModel;
        this.preexistingPlanData = orionFlexPreexistingPlanData;
        this.canModify = bool3;
        this.canRedeem = bool4;
    }

    public static /* synthetic */ OrionFlex copy$default(OrionFlex orionFlex, Boolean bool, String[] strArr, Boolean bool2, LocalTime localTime, String str, LocalTime localTime2, String str2, ProductStatusInfoDomainModel productStatusInfoDomainModel, OrionFlexPreexistingPlanData orionFlexPreexistingPlanData, Boolean bool3, Boolean bool4, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = orionFlex.available;
        }
        if ((i & 2) != 0) {
            strArr = orionFlex.segments;
        }
        if ((i & 4) != 0) {
            bool2 = orionFlex.preexistingPlan;
        }
        if ((i & 8) != 0) {
            localTime = orionFlex.nextAvailableTime;
        }
        if ((i & 16) != 0) {
            str = orionFlex.displayNextAvailableTime;
        }
        if ((i & 32) != 0) {
            localTime2 = orionFlex.enrollmentStartTime;
        }
        if ((i & 64) != 0) {
            str2 = orionFlex.displayEnrollmentStartTime;
        }
        if ((i & 128) != 0) {
            productStatusInfoDomainModel = orionFlex.statusInfo;
        }
        if ((i & 256) != 0) {
            orionFlexPreexistingPlanData = orionFlex.preexistingPlanData;
        }
        if ((i & 512) != 0) {
            bool3 = orionFlex.canModify;
        }
        if ((i & NewHope.POLY_SIZE) != 0) {
            bool4 = orionFlex.canRedeem;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        ProductStatusInfoDomainModel productStatusInfoDomainModel2 = productStatusInfoDomainModel;
        OrionFlexPreexistingPlanData orionFlexPreexistingPlanData2 = orionFlexPreexistingPlanData;
        LocalTime localTime3 = localTime2;
        String str3 = str2;
        String str4 = str;
        Boolean bool7 = bool2;
        return orionFlex.copy(bool, strArr, bool7, localTime, str4, localTime3, str3, productStatusInfoDomainModel2, orionFlexPreexistingPlanData2, bool5, bool6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getCanRedeem() {
        return this.canRedeem;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getSegments() {
        return this.segments;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getPreexistingPlan() {
        return this.preexistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ProductStatusInfoDomainModel getStatusInfo() {
        return this.statusInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionFlexPreexistingPlanData getPreexistingPlanData() {
        return this.preexistingPlanData;
    }

    @NotNull
    public final OrionFlex copy(@Nullable Boolean available, @NotNull String[] segments, @Nullable Boolean preexistingPlan, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @Nullable LocalTime enrollmentStartTime, @Nullable String displayEnrollmentStartTime, @NotNull ProductStatusInfoDomainModel statusInfo, @Nullable OrionFlexPreexistingPlanData preexistingPlanData, @Nullable Boolean canModify, @Nullable Boolean canRedeem) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
        return new OrionFlex(available, segments, preexistingPlan, nextAvailableTime, displayNextAvailableTime, enrollmentStartTime, displayEnrollmentStartTime, statusInfo, preexistingPlanData, canModify, canRedeem);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlex)) {
            return false;
        }
        OrionFlex orionFlex = (OrionFlex) other;
        return Intrinsics.areEqual(this.available, orionFlex.available) && Intrinsics.areEqual(this.segments, orionFlex.segments) && Intrinsics.areEqual(this.preexistingPlan, orionFlex.preexistingPlan) && Intrinsics.areEqual(this.nextAvailableTime, orionFlex.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, orionFlex.displayNextAvailableTime) && Intrinsics.areEqual(this.enrollmentStartTime, orionFlex.enrollmentStartTime) && Intrinsics.areEqual(this.displayEnrollmentStartTime, orionFlex.displayEnrollmentStartTime) && Intrinsics.areEqual(this.statusInfo, orionFlex.statusInfo) && Intrinsics.areEqual(this.preexistingPlanData, orionFlex.preexistingPlanData) && Intrinsics.areEqual(this.canModify, orionFlex.canModify) && Intrinsics.areEqual(this.canRedeem, orionFlex.canRedeem);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    public final Boolean getCanRedeem() {
        return this.canRedeem;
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

    @Nullable
    public final OrionFlexPreexistingPlanData getPreexistingPlanData() {
        return this.preexistingPlanData;
    }

    @NotNull
    public final String[] getSegments() {
        return this.segments;
    }

    @NotNull
    public final ProductStatusInfoDomainModel getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + Arrays.hashCode(this.segments)) * 31;
        Boolean bool2 = this.preexistingPlan;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalTime localTime = this.nextAvailableTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.displayNextAvailableTime;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime2 = this.enrollmentStartTime;
        int iHashCode5 = (iHashCode4 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str2 = this.displayEnrollmentStartTime;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.statusInfo.hashCode()) * 31;
        OrionFlexPreexistingPlanData orionFlexPreexistingPlanData = this.preexistingPlanData;
        int iHashCode7 = (iHashCode6 + (orionFlexPreexistingPlanData == null ? 0 : orionFlexPreexistingPlanData.hashCode())) * 31;
        Boolean bool3 = this.canModify;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.canRedeem;
        return iHashCode8 + (bool4 != null ? bool4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionFlex(available=" + this.available + ", segments=" + Arrays.toString(this.segments) + ", preexistingPlan=" + this.preexistingPlan + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", enrollmentStartTime=" + this.enrollmentStartTime + ", displayEnrollmentStartTime=" + this.displayEnrollmentStartTime + ", statusInfo=" + this.statusInfo + ", preexistingPlanData=" + this.preexistingPlanData + ", canModify=" + this.canModify + ", canRedeem=" + this.canRedeem + ")";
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
        dest.writeStringArray(this.segments);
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
        OrionFlexPreexistingPlanData orionFlexPreexistingPlanData = this.preexistingPlanData;
        if (orionFlexPreexistingPlanData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFlexPreexistingPlanData.writeToParcel(dest, flags);
        }
        Boolean bool3 = this.canModify;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.canRedeem;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }
}
