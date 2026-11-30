package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010:\u001a\u00020\u0013HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010<\u001a\u00020\u0017HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u008f\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0005HÆ\u0001J\u0006\u0010?\u001a\u00020\fJ\u0013\u0010@\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020\fHÖ\u0001J\t\u0010D\u001a\u00020\u0005HÖ\u0001J\u0016\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001e¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "Landroid/os/Parcelable;", "flex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "experienceName", "", "section", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "currentItemIndex", "", "currentExperienceIndex", "availableTime", "Ljava/time/LocalTime;", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "isWDW", "", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "pamRollingData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "moduleTitle", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IILjava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;Ljava/lang/String;)V", "getFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "getExperienceName", "()Ljava/lang/String;", "getSection", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCurrentItemIndex", "()I", "getCurrentExperienceIndex", "getAvailableTime", "()Ljava/time/LocalTime;", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "()Z", "getFlexSelectionNavigation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "getPamRollingData", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "getModuleTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FlexBookingCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<FlexBookingCTAData> CREATOR = new Creator();

    @NotNull
    private final LocalTime availableTime;

    @Nullable
    private final HalfStackCTARowData ctaRowData;
    private final int currentExperienceIndex;
    private final int currentItemIndex;

    @NotNull
    private final String experienceName;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final OrionFlex flex;

    @Nullable
    private final OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation;
    private final boolean isWDW;

    @NotNull
    private final String moduleTitle;

    @NotNull
    private final OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection pamRollingData;

    @NotNull
    private final OrionParkUiModel park;

    @NotNull
    private final String section;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FlexBookingCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlexBookingCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlexBookingCTAData(parcel.readParcelable(FlexBookingCTAData.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readParcelable(FlexBookingCTAData.class.getClassLoader()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt(), (LocalTime) parcel.readSerializable(), parcel.readInt() == 0 ? null : HalfStackCTARowData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0 ? OrionExperiences.FlexSelectionNavigationState.valueOf(parcel.readString()) : null, OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlexBookingCTAData[] newArray(int i) {
            return new FlexBookingCTAData[i];
        }
    }

    public FlexBookingCTAData(@NotNull OrionFlex orionFlex, @NotNull String str, @NotNull String str2, @NotNull OrionParkUiModel orionParkUiModel, @NotNull OrionFacilityInfo orionFacilityInfo, int i, int i2, @NotNull LocalTime localTime, @Nullable HalfStackCTARowData halfStackCTARowData, boolean z, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState, @NotNull OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection rollingExperienceSelection, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(orionFlex, "flex");
        Intrinsics.checkNotNullParameter(str, "experienceName");
        Intrinsics.checkNotNullParameter(str2, "section");
        Intrinsics.checkNotNullParameter(orionParkUiModel, "park");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(localTime, "availableTime");
        Intrinsics.checkNotNullParameter(rollingExperienceSelection, "pamRollingData");
        Intrinsics.checkNotNullParameter(str3, "moduleTitle");
        this.flex = orionFlex;
        this.experienceName = str;
        this.section = str2;
        this.park = orionParkUiModel;
        this.facilityInfo = orionFacilityInfo;
        this.currentItemIndex = i;
        this.currentExperienceIndex = i2;
        this.availableTime = localTime;
        this.ctaRowData = halfStackCTARowData;
        this.isWDW = z;
        this.flexSelectionNavigation = flexSelectionNavigationState;
        this.pamRollingData = rollingExperienceSelection;
        this.moduleTitle = str3;
    }

    public static /* synthetic */ FlexBookingCTAData copy$default(FlexBookingCTAData flexBookingCTAData, OrionFlex orionFlex, String str, String str2, OrionParkUiModel orionParkUiModel, OrionFacilityInfo orionFacilityInfo, int i, int i2, LocalTime localTime, HalfStackCTARowData halfStackCTARowData, boolean z, OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState, OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection rollingExperienceSelection, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            orionFlex = flexBookingCTAData.flex;
        }
        return flexBookingCTAData.copy(orionFlex, (i3 & 2) != 0 ? flexBookingCTAData.experienceName : str, (i3 & 4) != 0 ? flexBookingCTAData.section : str2, (i3 & 8) != 0 ? flexBookingCTAData.park : orionParkUiModel, (i3 & 16) != 0 ? flexBookingCTAData.facilityInfo : orionFacilityInfo, (i3 & 32) != 0 ? flexBookingCTAData.currentItemIndex : i, (i3 & 64) != 0 ? flexBookingCTAData.currentExperienceIndex : i2, (i3 & 128) != 0 ? flexBookingCTAData.availableTime : localTime, (i3 & 256) != 0 ? flexBookingCTAData.ctaRowData : halfStackCTARowData, (i3 & 512) != 0 ? flexBookingCTAData.isWDW : z, (i3 & 1024) != 0 ? flexBookingCTAData.flexSelectionNavigation : flexSelectionNavigationState, (i3 & 2048) != 0 ? flexBookingCTAData.pamRollingData : rollingExperienceSelection, (i3 & 4096) != 0 ? flexBookingCTAData.moduleTitle : str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFlex getFlex() {
        return this.flex;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsWDW() {
        return this.isWDW;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionExperiences.FlexSelectionNavigationState getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection getPamRollingData() {
        return this.pamRollingData;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceName() {
        return this.experienceName;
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCurrentItemIndex() {
        return this.currentItemIndex;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    @NotNull
    public final FlexBookingCTAData copy(@NotNull OrionFlex flex, @NotNull String experienceName, @NotNull String section, @NotNull OrionParkUiModel park, @NotNull OrionFacilityInfo facilityInfo, int currentItemIndex, int currentExperienceIndex, @NotNull LocalTime availableTime, @Nullable HalfStackCTARowData ctaRowData, boolean isWDW, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation, @NotNull OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection pamRollingData, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(availableTime, "availableTime");
        Intrinsics.checkNotNullParameter(pamRollingData, "pamRollingData");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        return new FlexBookingCTAData(flex, experienceName, section, park, facilityInfo, currentItemIndex, currentExperienceIndex, availableTime, ctaRowData, isWDW, flexSelectionNavigation, pamRollingData, moduleTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexBookingCTAData)) {
            return false;
        }
        FlexBookingCTAData flexBookingCTAData = (FlexBookingCTAData) other;
        return Intrinsics.areEqual(this.flex, flexBookingCTAData.flex) && Intrinsics.areEqual(this.experienceName, flexBookingCTAData.experienceName) && Intrinsics.areEqual(this.section, flexBookingCTAData.section) && Intrinsics.areEqual(this.park, flexBookingCTAData.park) && Intrinsics.areEqual(this.facilityInfo, flexBookingCTAData.facilityInfo) && this.currentItemIndex == flexBookingCTAData.currentItemIndex && this.currentExperienceIndex == flexBookingCTAData.currentExperienceIndex && Intrinsics.areEqual(this.availableTime, flexBookingCTAData.availableTime) && Intrinsics.areEqual(this.ctaRowData, flexBookingCTAData.ctaRowData) && this.isWDW == flexBookingCTAData.isWDW && this.flexSelectionNavigation == flexBookingCTAData.flexSelectionNavigation && Intrinsics.areEqual(this.pamRollingData, flexBookingCTAData.pamRollingData) && Intrinsics.areEqual(this.moduleTitle, flexBookingCTAData.moduleTitle);
    }

    @NotNull
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @Nullable
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    public final int getCurrentItemIndex() {
        return this.currentItemIndex;
    }

    @NotNull
    public final String getExperienceName() {
        return this.experienceName;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final OrionFlex getFlex() {
        return this.flex;
    }

    @Nullable
    public final OrionExperiences.FlexSelectionNavigationState getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    @NotNull
    public final OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection getPamRollingData() {
        return this.pamRollingData;
    }

    @NotNull
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.flex.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.section.hashCode()) * 31) + this.park.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + Integer.hashCode(this.currentItemIndex)) * 31) + Integer.hashCode(this.currentExperienceIndex)) * 31) + this.availableTime.hashCode()) * 31;
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        int iHashCode2 = (((iHashCode + (halfStackCTARowData == null ? 0 : halfStackCTARowData.hashCode())) * 31) + Boolean.hashCode(this.isWDW)) * 31;
        OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState = this.flexSelectionNavigation;
        return ((((iHashCode2 + (flexSelectionNavigationState != null ? flexSelectionNavigationState.hashCode() : 0)) * 31) + this.pamRollingData.hashCode()) * 31) + this.moduleTitle.hashCode();
    }

    public final boolean isWDW() {
        return this.isWDW;
    }

    @NotNull
    public String toString() {
        return "FlexBookingCTAData(flex=" + this.flex + ", experienceName=" + this.experienceName + ", section=" + this.section + ", park=" + this.park + ", facilityInfo=" + this.facilityInfo + ", currentItemIndex=" + this.currentItemIndex + ", currentExperienceIndex=" + this.currentExperienceIndex + ", availableTime=" + this.availableTime + ", ctaRowData=" + this.ctaRowData + ", isWDW=" + this.isWDW + ", flexSelectionNavigation=" + this.flexSelectionNavigation + ", pamRollingData=" + this.pamRollingData + ", moduleTitle=" + this.moduleTitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.flex, flags);
        dest.writeString(this.experienceName);
        dest.writeString(this.section);
        dest.writeParcelable(this.park, flags);
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeInt(this.currentItemIndex);
        dest.writeInt(this.currentExperienceIndex);
        dest.writeSerializable(this.availableTime);
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        if (halfStackCTARowData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            halfStackCTARowData.writeToParcel(dest, flags);
        }
        dest.writeInt(this.isWDW ? 1 : 0);
        OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState = this.flexSelectionNavigation;
        if (flexSelectionNavigationState == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(flexSelectionNavigationState.name());
        }
        this.pamRollingData.writeToParcel(dest, flags);
        dest.writeString(this.moduleTitle);
    }
}
