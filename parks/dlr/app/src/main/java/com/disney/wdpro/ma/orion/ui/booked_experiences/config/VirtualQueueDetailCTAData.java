package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0006\u0010)\u001a\u00020\u0005J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\u0005HÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "Landroid/os/Parcelable;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "currentExperienceIndex", "", "section", "", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "queueId", "positionIdHash", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "getCurrentExperienceIndex", "()I", "getSection", "()Ljava/lang/String;", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getQueueId", "getPositionIdHash", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VirtualQueueDetailCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<VirtualQueueDetailCTAData> CREATOR = new Creator();

    @Nullable
    private final HalfStackCTARowData ctaRowData;
    private final int currentExperienceIndex;

    @NotNull
    private final OrionExperience experience;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final OrionParkUiModel park;

    @Nullable
    private final String positionIdHash;

    @Nullable
    private final String queueId;

    @NotNull
    private final String section;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VirtualQueueDetailCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VirtualQueueDetailCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VirtualQueueDetailCTAData(parcel.readParcelable(VirtualQueueDetailCTAData.class.getClassLoader()), parcel.readInt(), parcel.readString(), parcel.readParcelable(VirtualQueueDetailCTAData.class.getClassLoader()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : HalfStackCTARowData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VirtualQueueDetailCTAData[] newArray(int i) {
            return new VirtualQueueDetailCTAData[i];
        }
    }

    public VirtualQueueDetailCTAData(@NotNull OrionExperience orionExperience, int i, @NotNull String str, @NotNull OrionParkUiModel orionParkUiModel, @NotNull OrionFacilityInfo orionFacilityInfo, @Nullable String str2, @Nullable String str3, @Nullable HalfStackCTARowData halfStackCTARowData) {
        Intrinsics.checkNotNullParameter(orionExperience, "experience");
        Intrinsics.checkNotNullParameter(str, "section");
        Intrinsics.checkNotNullParameter(orionParkUiModel, "park");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        this.experience = orionExperience;
        this.currentExperienceIndex = i;
        this.section = str;
        this.park = orionParkUiModel;
        this.facilityInfo = orionFacilityInfo;
        this.queueId = str2;
        this.positionIdHash = str3;
        this.ctaRowData = halfStackCTARowData;
    }

    public static /* synthetic */ VirtualQueueDetailCTAData copy$default(VirtualQueueDetailCTAData virtualQueueDetailCTAData, OrionExperience orionExperience, int i, String str, OrionParkUiModel orionParkUiModel, OrionFacilityInfo orionFacilityInfo, String str2, String str3, HalfStackCTARowData halfStackCTARowData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            orionExperience = virtualQueueDetailCTAData.experience;
        }
        if ((i2 & 2) != 0) {
            i = virtualQueueDetailCTAData.currentExperienceIndex;
        }
        if ((i2 & 4) != 0) {
            str = virtualQueueDetailCTAData.section;
        }
        if ((i2 & 8) != 0) {
            orionParkUiModel = virtualQueueDetailCTAData.park;
        }
        if ((i2 & 16) != 0) {
            orionFacilityInfo = virtualQueueDetailCTAData.facilityInfo;
        }
        if ((i2 & 32) != 0) {
            str2 = virtualQueueDetailCTAData.queueId;
        }
        if ((i2 & 64) != 0) {
            str3 = virtualQueueDetailCTAData.positionIdHash;
        }
        if ((i2 & 128) != 0) {
            halfStackCTARowData = virtualQueueDetailCTAData.ctaRowData;
        }
        String str4 = str3;
        HalfStackCTARowData halfStackCTARowData2 = halfStackCTARowData;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        String str5 = str2;
        return virtualQueueDetailCTAData.copy(orionExperience, i, str, orionParkUiModel, orionFacilityInfo2, str5, str4, halfStackCTARowData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionExperience getExperience() {
        return this.experience;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final VirtualQueueDetailCTAData copy(@NotNull OrionExperience experience, int currentExperienceIndex, @NotNull String section, @NotNull OrionParkUiModel park, @NotNull OrionFacilityInfo facilityInfo, @Nullable String queueId, @Nullable String positionIdHash, @Nullable HalfStackCTARowData ctaRowData) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        return new VirtualQueueDetailCTAData(experience, currentExperienceIndex, section, park, facilityInfo, queueId, positionIdHash, ctaRowData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueueDetailCTAData)) {
            return false;
        }
        VirtualQueueDetailCTAData virtualQueueDetailCTAData = (VirtualQueueDetailCTAData) other;
        return Intrinsics.areEqual(this.experience, virtualQueueDetailCTAData.experience) && this.currentExperienceIndex == virtualQueueDetailCTAData.currentExperienceIndex && Intrinsics.areEqual(this.section, virtualQueueDetailCTAData.section) && Intrinsics.areEqual(this.park, virtualQueueDetailCTAData.park) && Intrinsics.areEqual(this.facilityInfo, virtualQueueDetailCTAData.facilityInfo) && Intrinsics.areEqual(this.queueId, virtualQueueDetailCTAData.queueId) && Intrinsics.areEqual(this.positionIdHash, virtualQueueDetailCTAData.positionIdHash) && Intrinsics.areEqual(this.ctaRowData, virtualQueueDetailCTAData.ctaRowData);
    }

    @Nullable
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    @NotNull
    public final OrionExperience getExperience() {
        return this.experience;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @Nullable
    public final String getPositionIdHash() {
        return this.positionIdHash;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.experience.hashCode() * 31) + Integer.hashCode(this.currentExperienceIndex)) * 31) + this.section.hashCode()) * 31) + this.park.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31;
        String str = this.queueId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.positionIdHash;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        return iHashCode3 + (halfStackCTARowData != null ? halfStackCTARowData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualQueueDetailCTAData(experience=" + this.experience + ", currentExperienceIndex=" + this.currentExperienceIndex + ", section=" + this.section + ", park=" + this.park + ", facilityInfo=" + this.facilityInfo + ", queueId=" + this.queueId + ", positionIdHash=" + this.positionIdHash + ", ctaRowData=" + this.ctaRowData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.experience, flags);
        dest.writeInt(this.currentExperienceIndex);
        dest.writeString(this.section);
        dest.writeParcelable(this.park, flags);
        this.facilityInfo.writeToParcel(dest, flags);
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
