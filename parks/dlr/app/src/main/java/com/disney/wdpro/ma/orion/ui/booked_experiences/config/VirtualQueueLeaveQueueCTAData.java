package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "Landroid/os/Parcelable;", "queueId", "", "positionIdHash", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;)V", "getQueueId", "()Ljava/lang/String;", "getPositionIdHash", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VirtualQueueLeaveQueueCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<VirtualQueueLeaveQueueCTAData> CREATOR = new Creator();

    @Nullable
    private final HalfStackCTARowData ctaRowData;

    @Nullable
    private final String positionIdHash;

    @Nullable
    private final String queueId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VirtualQueueLeaveQueueCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VirtualQueueLeaveQueueCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VirtualQueueLeaveQueueCTAData(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : HalfStackCTARowData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VirtualQueueLeaveQueueCTAData[] newArray(int i) {
            return new VirtualQueueLeaveQueueCTAData[i];
        }
    }

    public VirtualQueueLeaveQueueCTAData(@Nullable String str, @Nullable String str2, @Nullable HalfStackCTARowData halfStackCTARowData) {
        this.queueId = str;
        this.positionIdHash = str2;
        this.ctaRowData = halfStackCTARowData;
    }

    public static /* synthetic */ VirtualQueueLeaveQueueCTAData copy$default(VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData, String str, String str2, HalfStackCTARowData halfStackCTARowData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = virtualQueueLeaveQueueCTAData.queueId;
        }
        if ((i & 2) != 0) {
            str2 = virtualQueueLeaveQueueCTAData.positionIdHash;
        }
        if ((i & 4) != 0) {
            halfStackCTARowData = virtualQueueLeaveQueueCTAData.ctaRowData;
        }
        return virtualQueueLeaveQueueCTAData.copy(str, str2, halfStackCTARowData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final VirtualQueueLeaveQueueCTAData copy(@Nullable String queueId, @Nullable String positionIdHash, @Nullable HalfStackCTARowData ctaRowData) {
        return new VirtualQueueLeaveQueueCTAData(queueId, positionIdHash, ctaRowData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueueLeaveQueueCTAData)) {
            return false;
        }
        VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData = (VirtualQueueLeaveQueueCTAData) other;
        return Intrinsics.areEqual(this.queueId, virtualQueueLeaveQueueCTAData.queueId) && Intrinsics.areEqual(this.positionIdHash, virtualQueueLeaveQueueCTAData.positionIdHash) && Intrinsics.areEqual(this.ctaRowData, virtualQueueLeaveQueueCTAData.ctaRowData);
    }

    @Nullable
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @Nullable
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    public int hashCode() {
        String str = this.queueId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.positionIdHash;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        return iHashCode2 + (halfStackCTARowData != null ? halfStackCTARowData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualQueueLeaveQueueCTAData(queueId=" + this.queueId + ", positionIdHash=" + this.positionIdHash + ", ctaRowData=" + this.ctaRowData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.queueId);
        dest.writeString(this.positionIdHash);
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        if (halfStackCTARowData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            halfStackCTARowData.writeToParcel(dest, flags);
        }
    }
}
