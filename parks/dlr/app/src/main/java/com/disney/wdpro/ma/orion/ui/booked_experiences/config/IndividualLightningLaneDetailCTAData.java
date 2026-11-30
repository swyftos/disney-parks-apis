package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "context", "", "entitlementId", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getContext", "()Ljava/lang/String;", "getEntitlementId", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IndividualLightningLaneDetailCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<IndividualLightningLaneDetailCTAData> CREATOR = new Creator();

    @NotNull
    private final String context;

    @NotNull
    private final HalfStackCTARowData ctaRowData;

    @NotNull
    private final String entitlementId;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IndividualLightningLaneDetailCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndividualLightningLaneDetailCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IndividualLightningLaneDetailCTAData(OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), HalfStackCTARowData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndividualLightningLaneDetailCTAData[] newArray(int i) {
            return new IndividualLightningLaneDetailCTAData[i];
        }
    }

    public IndividualLightningLaneDetailCTAData(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, @NotNull HalfStackCTARowData halfStackCTARowData) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "context");
        Intrinsics.checkNotNullParameter(str2, "entitlementId");
        Intrinsics.checkNotNullParameter(halfStackCTARowData, "ctaRowData");
        this.facilityInfo = orionFacilityInfo;
        this.context = str;
        this.entitlementId = str2;
        this.ctaRowData = halfStackCTARowData;
    }

    public static /* synthetic */ IndividualLightningLaneDetailCTAData copy$default(IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData, OrionFacilityInfo orionFacilityInfo, String str, String str2, HalfStackCTARowData halfStackCTARowData, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = individualLightningLaneDetailCTAData.facilityInfo;
        }
        if ((i & 2) != 0) {
            str = individualLightningLaneDetailCTAData.context;
        }
        if ((i & 4) != 0) {
            str2 = individualLightningLaneDetailCTAData.entitlementId;
        }
        if ((i & 8) != 0) {
            halfStackCTARowData = individualLightningLaneDetailCTAData.ctaRowData;
        }
        return individualLightningLaneDetailCTAData.copy(orionFacilityInfo, str, str2, halfStackCTARowData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final IndividualLightningLaneDetailCTAData copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String context, @NotNull String entitlementId, @NotNull HalfStackCTARowData ctaRowData) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(ctaRowData, "ctaRowData");
        return new IndividualLightningLaneDetailCTAData(facilityInfo, context, entitlementId, ctaRowData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndividualLightningLaneDetailCTAData)) {
            return false;
        }
        IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData = (IndividualLightningLaneDetailCTAData) other;
        return Intrinsics.areEqual(this.facilityInfo, individualLightningLaneDetailCTAData.facilityInfo) && Intrinsics.areEqual(this.context, individualLightningLaneDetailCTAData.context) && Intrinsics.areEqual(this.entitlementId, individualLightningLaneDetailCTAData.entitlementId) && Intrinsics.areEqual(this.ctaRowData, individualLightningLaneDetailCTAData.ctaRowData);
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    public int hashCode() {
        return (((((this.facilityInfo.hashCode() * 31) + this.context.hashCode()) * 31) + this.entitlementId.hashCode()) * 31) + this.ctaRowData.hashCode();
    }

    @NotNull
    public String toString() {
        return "IndividualLightningLaneDetailCTAData(facilityInfo=" + this.facilityInfo + ", context=" + this.context + ", entitlementId=" + this.entitlementId + ", ctaRowData=" + this.ctaRowData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeString(this.context);
        dest.writeString(this.entitlementId);
        this.ctaRowData.writeToParcel(dest, flags);
    }
}
