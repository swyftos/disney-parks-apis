package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneCancelCTAData;", "Landroid/os/Parcelable;", "entitlementId", "", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;)V", "getEntitlementId", "()Ljava/lang/String;", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IndividualLightningLaneCancelCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<IndividualLightningLaneCancelCTAData> CREATOR = new Creator();

    @NotNull
    private final HalfStackCTARowData ctaRowData;

    @NotNull
    private final String entitlementId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IndividualLightningLaneCancelCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndividualLightningLaneCancelCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IndividualLightningLaneCancelCTAData(parcel.readString(), HalfStackCTARowData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndividualLightningLaneCancelCTAData[] newArray(int i) {
            return new IndividualLightningLaneCancelCTAData[i];
        }
    }

    public IndividualLightningLaneCancelCTAData(@NotNull String str, @NotNull HalfStackCTARowData halfStackCTARowData) {
        Intrinsics.checkNotNullParameter(str, "entitlementId");
        Intrinsics.checkNotNullParameter(halfStackCTARowData, "ctaRowData");
        this.entitlementId = str;
        this.ctaRowData = halfStackCTARowData;
    }

    public static /* synthetic */ IndividualLightningLaneCancelCTAData copy$default(IndividualLightningLaneCancelCTAData individualLightningLaneCancelCTAData, String str, HalfStackCTARowData halfStackCTARowData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = individualLightningLaneCancelCTAData.entitlementId;
        }
        if ((i & 2) != 0) {
            halfStackCTARowData = individualLightningLaneCancelCTAData.ctaRowData;
        }
        return individualLightningLaneCancelCTAData.copy(str, halfStackCTARowData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final IndividualLightningLaneCancelCTAData copy(@NotNull String entitlementId, @NotNull HalfStackCTARowData ctaRowData) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        Intrinsics.checkNotNullParameter(ctaRowData, "ctaRowData");
        return new IndividualLightningLaneCancelCTAData(entitlementId, ctaRowData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndividualLightningLaneCancelCTAData)) {
            return false;
        }
        IndividualLightningLaneCancelCTAData individualLightningLaneCancelCTAData = (IndividualLightningLaneCancelCTAData) other;
        return Intrinsics.areEqual(this.entitlementId, individualLightningLaneCancelCTAData.entitlementId) && Intrinsics.areEqual(this.ctaRowData, individualLightningLaneCancelCTAData.ctaRowData);
    }

    @NotNull
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    public int hashCode() {
        return (this.entitlementId.hashCode() * 31) + this.ctaRowData.hashCode();
    }

    @NotNull
    public String toString() {
        return "IndividualLightningLaneCancelCTAData(entitlementId=" + this.entitlementId + ", ctaRowData=" + this.ctaRowData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.entitlementId);
        this.ctaRowData.writeToParcel(dest, flags);
    }
}
