package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\nHÆ\u0003J\t\u0010:\u001a\u00020\nHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u0011HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010A\u001a\u00020\u0019HÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\u0099\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\nHÆ\u0001J\u0006\u0010D\u001a\u00020\u0005J\u0013\u0010E\u001a\u00020\u00152\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020\u0005HÖ\u0001J\t\u0010I\u001a\u00020\nHÖ\u0001J\u0016\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u001a\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%¨\u0006O"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "Landroid/os/Parcelable;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "currentExperienceIndex", "", "currentItemIndex", "ea", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "section", "", "productId", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "availableTime", "Ljava/time/LocalTime;", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "isWDW", "", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "pamLLData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "moduleTitle", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;IILcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;Ljava/lang/String;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "getCurrentExperienceIndex", "()I", "getCurrentItemIndex", "getEa", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "getSection", "()Ljava/lang/String;", "getProductId", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailableTime", "()Ljava/time/LocalTime;", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "()Z", "getFlexSelectionNavigation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "getPamLLData", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "getModuleTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IndividualLightningLanePurchaseCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<IndividualLightningLanePurchaseCTAData> CREATOR = new Creator();

    @NotNull
    private final LocalTime availableTime;

    @Nullable
    private final HalfStackCTARowData ctaRowData;
    private final int currentExperienceIndex;
    private final int currentItemIndex;

    @NotNull
    private final OrionExpeditedAccess ea;

    @NotNull
    private final OrionExperience experience;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @Nullable
    private final OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation;
    private final boolean isWDW;

    @NotNull
    private final String moduleTitle;

    @NotNull
    private final OrionInternalDeepLinks.Links.Pam.PurchasePass pamLLData;

    @NotNull
    private final OrionParkUiModel park;

    @NotNull
    private final String productId;

    @NotNull
    private final String section;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IndividualLightningLanePurchaseCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndividualLightningLanePurchaseCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IndividualLightningLanePurchaseCTAData(parcel.readParcelable(IndividualLightningLanePurchaseCTAData.class.getClassLoader()), parcel.readInt(), parcel.readInt(), parcel.readParcelable(IndividualLightningLanePurchaseCTAData.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readParcelable(IndividualLightningLanePurchaseCTAData.class.getClassLoader()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), parcel.readInt() == 0 ? null : HalfStackCTARowData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0 ? OrionExperiences.FlexSelectionNavigationState.valueOf(parcel.readString()) : null, OrionInternalDeepLinks.Links.Pam.PurchasePass.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IndividualLightningLanePurchaseCTAData[] newArray(int i) {
            return new IndividualLightningLanePurchaseCTAData[i];
        }
    }

    public IndividualLightningLanePurchaseCTAData(@NotNull OrionExperience orionExperience, int i, int i2, @NotNull OrionExpeditedAccess orionExpeditedAccess, @NotNull String str, @NotNull String str2, @NotNull OrionParkUiModel orionParkUiModel, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime, @Nullable HalfStackCTARowData halfStackCTARowData, boolean z, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState, @NotNull OrionInternalDeepLinks.Links.Pam.PurchasePass purchasePass, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(orionExperience, "experience");
        Intrinsics.checkNotNullParameter(orionExpeditedAccess, "ea");
        Intrinsics.checkNotNullParameter(str, "section");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(orionParkUiModel, "park");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(localTime, "availableTime");
        Intrinsics.checkNotNullParameter(purchasePass, "pamLLData");
        Intrinsics.checkNotNullParameter(str3, "moduleTitle");
        this.experience = orionExperience;
        this.currentExperienceIndex = i;
        this.currentItemIndex = i2;
        this.ea = orionExpeditedAccess;
        this.section = str;
        this.productId = str2;
        this.park = orionParkUiModel;
        this.facilityInfo = orionFacilityInfo;
        this.availableTime = localTime;
        this.ctaRowData = halfStackCTARowData;
        this.isWDW = z;
        this.flexSelectionNavigation = flexSelectionNavigationState;
        this.pamLLData = purchasePass;
        this.moduleTitle = str3;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionExperience getExperience() {
        return this.experience;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsWDW() {
        return this.isWDW;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionExperiences.FlexSelectionNavigationState getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrionInternalDeepLinks.Links.Pam.PurchasePass getPamLLData() {
        return this.pamLLData;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCurrentItemIndex() {
        return this.currentItemIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionExpeditedAccess getEa() {
        return this.ea;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @NotNull
    public final IndividualLightningLanePurchaseCTAData copy(@NotNull OrionExperience experience, int currentExperienceIndex, int currentItemIndex, @NotNull OrionExpeditedAccess ea, @NotNull String section, @NotNull String productId, @NotNull OrionParkUiModel park, @NotNull OrionFacilityInfo facilityInfo, @NotNull LocalTime availableTime, @Nullable HalfStackCTARowData ctaRowData, boolean isWDW, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation, @NotNull OrionInternalDeepLinks.Links.Pam.PurchasePass pamLLData, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(ea, "ea");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(availableTime, "availableTime");
        Intrinsics.checkNotNullParameter(pamLLData, "pamLLData");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        return new IndividualLightningLanePurchaseCTAData(experience, currentExperienceIndex, currentItemIndex, ea, section, productId, park, facilityInfo, availableTime, ctaRowData, isWDW, flexSelectionNavigation, pamLLData, moduleTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndividualLightningLanePurchaseCTAData)) {
            return false;
        }
        IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData = (IndividualLightningLanePurchaseCTAData) other;
        return Intrinsics.areEqual(this.experience, individualLightningLanePurchaseCTAData.experience) && this.currentExperienceIndex == individualLightningLanePurchaseCTAData.currentExperienceIndex && this.currentItemIndex == individualLightningLanePurchaseCTAData.currentItemIndex && Intrinsics.areEqual(this.ea, individualLightningLanePurchaseCTAData.ea) && Intrinsics.areEqual(this.section, individualLightningLanePurchaseCTAData.section) && Intrinsics.areEqual(this.productId, individualLightningLanePurchaseCTAData.productId) && Intrinsics.areEqual(this.park, individualLightningLanePurchaseCTAData.park) && Intrinsics.areEqual(this.facilityInfo, individualLightningLanePurchaseCTAData.facilityInfo) && Intrinsics.areEqual(this.availableTime, individualLightningLanePurchaseCTAData.availableTime) && Intrinsics.areEqual(this.ctaRowData, individualLightningLanePurchaseCTAData.ctaRowData) && this.isWDW == individualLightningLanePurchaseCTAData.isWDW && this.flexSelectionNavigation == individualLightningLanePurchaseCTAData.flexSelectionNavigation && Intrinsics.areEqual(this.pamLLData, individualLightningLanePurchaseCTAData.pamLLData) && Intrinsics.areEqual(this.moduleTitle, individualLightningLanePurchaseCTAData.moduleTitle);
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
    public final OrionExpeditedAccess getEa() {
        return this.ea;
    }

    @NotNull
    public final OrionExperience getExperience() {
        return this.experience;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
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
    public final OrionInternalDeepLinks.Links.Pam.PurchasePass getPamLLData() {
        return this.pamLLData;
    }

    @NotNull
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.experience.hashCode() * 31) + Integer.hashCode(this.currentExperienceIndex)) * 31) + Integer.hashCode(this.currentItemIndex)) * 31) + this.ea.hashCode()) * 31) + this.section.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.park.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.availableTime.hashCode()) * 31;
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        int iHashCode2 = (((iHashCode + (halfStackCTARowData == null ? 0 : halfStackCTARowData.hashCode())) * 31) + Boolean.hashCode(this.isWDW)) * 31;
        OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState = this.flexSelectionNavigation;
        return ((((iHashCode2 + (flexSelectionNavigationState != null ? flexSelectionNavigationState.hashCode() : 0)) * 31) + this.pamLLData.hashCode()) * 31) + this.moduleTitle.hashCode();
    }

    public final boolean isWDW() {
        return this.isWDW;
    }

    @NotNull
    public String toString() {
        return "IndividualLightningLanePurchaseCTAData(experience=" + this.experience + ", currentExperienceIndex=" + this.currentExperienceIndex + ", currentItemIndex=" + this.currentItemIndex + ", ea=" + this.ea + ", section=" + this.section + ", productId=" + this.productId + ", park=" + this.park + ", facilityInfo=" + this.facilityInfo + ", availableTime=" + this.availableTime + ", ctaRowData=" + this.ctaRowData + ", isWDW=" + this.isWDW + ", flexSelectionNavigation=" + this.flexSelectionNavigation + ", pamLLData=" + this.pamLLData + ", moduleTitle=" + this.moduleTitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.experience, flags);
        dest.writeInt(this.currentExperienceIndex);
        dest.writeInt(this.currentItemIndex);
        dest.writeParcelable(this.ea, flags);
        dest.writeString(this.section);
        dest.writeString(this.productId);
        dest.writeParcelable(this.park, flags);
        this.facilityInfo.writeToParcel(dest, flags);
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
        this.pamLLData.writeToParcel(dest, flags);
        dest.writeString(this.moduleTitle);
    }
}
