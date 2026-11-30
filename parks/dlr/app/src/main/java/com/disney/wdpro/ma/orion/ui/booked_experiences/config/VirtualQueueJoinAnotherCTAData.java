package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueueGroupingIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "Landroid/os/Parcelable;", "groupingId", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "deepLink", "", "planningPartyPreselection", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;Ljava/lang/String;Ljava/lang/String;)V", "getGroupingId", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "getDeepLink", "()Ljava/lang/String;", "getPlanningPartyPreselection", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VirtualQueueJoinAnotherCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<VirtualQueueJoinAnotherCTAData> CREATOR = new Creator();

    @NotNull
    private final HalfStackCTARowData ctaRowData;

    @NotNull
    private final String deepLink;

    @NotNull
    private final OrionVirtualQueueGroupingIdentifier groupingId;

    @NotNull
    private final String planningPartyPreselection;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VirtualQueueJoinAnotherCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VirtualQueueJoinAnotherCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VirtualQueueJoinAnotherCTAData(parcel.readParcelable(VirtualQueueJoinAnotherCTAData.class.getClassLoader()), HalfStackCTARowData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VirtualQueueJoinAnotherCTAData[] newArray(int i) {
            return new VirtualQueueJoinAnotherCTAData[i];
        }
    }

    public VirtualQueueJoinAnotherCTAData(@NotNull OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier, @NotNull HalfStackCTARowData halfStackCTARowData, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(orionVirtualQueueGroupingIdentifier, "groupingId");
        Intrinsics.checkNotNullParameter(halfStackCTARowData, "ctaRowData");
        Intrinsics.checkNotNullParameter(str, "deepLink");
        Intrinsics.checkNotNullParameter(str2, "planningPartyPreselection");
        this.groupingId = orionVirtualQueueGroupingIdentifier;
        this.ctaRowData = halfStackCTARowData;
        this.deepLink = str;
        this.planningPartyPreselection = str2;
    }

    public static /* synthetic */ VirtualQueueJoinAnotherCTAData copy$default(VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData, OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier, HalfStackCTARowData halfStackCTARowData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            orionVirtualQueueGroupingIdentifier = virtualQueueJoinAnotherCTAData.groupingId;
        }
        if ((i & 2) != 0) {
            halfStackCTARowData = virtualQueueJoinAnotherCTAData.ctaRowData;
        }
        if ((i & 4) != 0) {
            str = virtualQueueJoinAnotherCTAData.deepLink;
        }
        if ((i & 8) != 0) {
            str2 = virtualQueueJoinAnotherCTAData.planningPartyPreselection;
        }
        return virtualQueueJoinAnotherCTAData.copy(orionVirtualQueueGroupingIdentifier, halfStackCTARowData, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionVirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    @NotNull
    public final VirtualQueueJoinAnotherCTAData copy(@NotNull OrionVirtualQueueGroupingIdentifier groupingId, @NotNull HalfStackCTARowData ctaRowData, @NotNull String deepLink, @NotNull String planningPartyPreselection) {
        Intrinsics.checkNotNullParameter(groupingId, "groupingId");
        Intrinsics.checkNotNullParameter(ctaRowData, "ctaRowData");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(planningPartyPreselection, "planningPartyPreselection");
        return new VirtualQueueJoinAnotherCTAData(groupingId, ctaRowData, deepLink, planningPartyPreselection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueueJoinAnotherCTAData)) {
            return false;
        }
        VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData = (VirtualQueueJoinAnotherCTAData) other;
        return Intrinsics.areEqual(this.groupingId, virtualQueueJoinAnotherCTAData.groupingId) && Intrinsics.areEqual(this.ctaRowData, virtualQueueJoinAnotherCTAData.ctaRowData) && Intrinsics.areEqual(this.deepLink, virtualQueueJoinAnotherCTAData.deepLink) && Intrinsics.areEqual(this.planningPartyPreselection, virtualQueueJoinAnotherCTAData.planningPartyPreselection);
    }

    @NotNull
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public final OrionVirtualQueueGroupingIdentifier getGroupingId() {
        return this.groupingId;
    }

    @NotNull
    public final String getPlanningPartyPreselection() {
        return this.planningPartyPreselection;
    }

    public int hashCode() {
        return (((((this.groupingId.hashCode() * 31) + this.ctaRowData.hashCode()) * 31) + this.deepLink.hashCode()) * 31) + this.planningPartyPreselection.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualQueueJoinAnotherCTAData(groupingId=" + this.groupingId + ", ctaRowData=" + this.ctaRowData + ", deepLink=" + this.deepLink + ", planningPartyPreselection=" + this.planningPartyPreselection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.groupingId, flags);
        this.ctaRowData.writeToParcel(dest, flags);
        dest.writeString(this.deepLink);
        dest.writeString(this.planningPartyPreselection);
    }
}
