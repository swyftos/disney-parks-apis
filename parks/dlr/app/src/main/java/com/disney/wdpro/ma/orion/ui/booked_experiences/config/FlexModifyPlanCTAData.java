package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\tHÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010C\u001a\u00020\u0014HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0014HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010H\u001a\u00020\u001bHÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J·\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0005HÆ\u0001J\u0006\u0010K\u001a\u00020\rJ\u0013\u0010L\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020\rHÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001J\u0016\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "Landroid/os/Parcelable;", "flex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "experienceName", "", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "section", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "currentItemIndex", "", "currentExperienceIndex", "availableTime", "Ljava/time/LocalTime;", "ctaRowData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "originalPlanId", "waitTime", "isWDW", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "pamModifyExperienceData", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "moduleTitle", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IILjava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;ZLjava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;Ljava/lang/String;)V", "getFlex", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "getExperienceName", "()Ljava/lang/String;", "getExperienceId", "getSection", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getCurrentItemIndex", "()I", "getCurrentExperienceIndex", "getAvailableTime", "()Ljava/time/LocalTime;", "getCtaRowData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/HalfStackCTARowData;", "getShowCloseIcon", "()Z", "getOriginalPlanId", "getWaitTime", "getFlexSelectionNavigation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "getPamModifyExperienceData", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "getModuleTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FlexModifyPlanCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<FlexModifyPlanCTAData> CREATOR = new Creator();

    @NotNull
    private final LocalTime availableTime;

    @Nullable
    private final HalfStackCTARowData ctaRowData;
    private final int currentExperienceIndex;
    private final int currentItemIndex;

    @NotNull
    private final String experienceId;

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
    private final String originalPlanId;

    @NotNull
    private final OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience pamModifyExperienceData;

    @NotNull
    private final OrionParkUiModel park;

    @NotNull
    private final String section;
    private final boolean showCloseIcon;

    @NotNull
    private final String waitTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FlexModifyPlanCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlexModifyPlanCTAData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionFlex parcelable = parcel.readParcelable(FlexModifyPlanCTAData.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            OrionParkUiModel parcelable2 = parcel.readParcelable(FlexModifyPlanCTAData.class.getClassLoader());
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            HalfStackCTARowData halfStackCTARowDataCreateFromParcel = parcel.readInt() == 0 ? null : HalfStackCTARowData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                z2 = false;
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new FlexModifyPlanCTAData(parcelable, string, string2, string3, parcelable2, orionFacilityInfoCreateFromParcel, i, i2, localTime, halfStackCTARowDataCreateFromParcel, z, string4, string5, z2, parcel.readInt() != 0 ? OrionExperiences.FlexSelectionNavigationState.valueOf(parcel.readString()) : null, OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlexModifyPlanCTAData[] newArray(int i) {
            return new FlexModifyPlanCTAData[i];
        }
    }

    public FlexModifyPlanCTAData(@NotNull OrionFlex orionFlex, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull OrionParkUiModel orionParkUiModel, @NotNull OrionFacilityInfo orionFacilityInfo, int i, int i2, @NotNull LocalTime localTime, @Nullable HalfStackCTARowData halfStackCTARowData, boolean z, @NotNull String str4, @NotNull String str5, boolean z2, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState, @NotNull OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience modifyBundleExperience, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(orionFlex, "flex");
        Intrinsics.checkNotNullParameter(str, "experienceName");
        Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
        Intrinsics.checkNotNullParameter(str3, "section");
        Intrinsics.checkNotNullParameter(orionParkUiModel, "park");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(localTime, "availableTime");
        Intrinsics.checkNotNullParameter(str4, "originalPlanId");
        Intrinsics.checkNotNullParameter(str5, "waitTime");
        Intrinsics.checkNotNullParameter(modifyBundleExperience, "pamModifyExperienceData");
        Intrinsics.checkNotNullParameter(str6, "moduleTitle");
        this.flex = orionFlex;
        this.experienceName = str;
        this.experienceId = str2;
        this.section = str3;
        this.park = orionParkUiModel;
        this.facilityInfo = orionFacilityInfo;
        this.currentItemIndex = i;
        this.currentExperienceIndex = i2;
        this.availableTime = localTime;
        this.ctaRowData = halfStackCTARowData;
        this.showCloseIcon = z;
        this.originalPlanId = str4;
        this.waitTime = str5;
        this.isWDW = z2;
        this.flexSelectionNavigation = flexSelectionNavigationState;
        this.pamModifyExperienceData = modifyBundleExperience;
        this.moduleTitle = str6;
    }

    public static /* synthetic */ FlexModifyPlanCTAData copy$default(FlexModifyPlanCTAData flexModifyPlanCTAData, OrionFlex orionFlex, String str, String str2, String str3, OrionParkUiModel orionParkUiModel, OrionFacilityInfo orionFacilityInfo, int i, int i2, LocalTime localTime, HalfStackCTARowData halfStackCTARowData, boolean z, String str4, String str5, boolean z2, OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState, OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience modifyBundleExperience, String str6, int i3, Object obj) {
        String str7;
        OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience modifyBundleExperience2;
        OrionFlex orionFlex2 = (i3 & 1) != 0 ? flexModifyPlanCTAData.flex : orionFlex;
        String str8 = (i3 & 2) != 0 ? flexModifyPlanCTAData.experienceName : str;
        String str9 = (i3 & 4) != 0 ? flexModifyPlanCTAData.experienceId : str2;
        String str10 = (i3 & 8) != 0 ? flexModifyPlanCTAData.section : str3;
        OrionParkUiModel orionParkUiModel2 = (i3 & 16) != 0 ? flexModifyPlanCTAData.park : orionParkUiModel;
        OrionFacilityInfo orionFacilityInfo2 = (i3 & 32) != 0 ? flexModifyPlanCTAData.facilityInfo : orionFacilityInfo;
        int i4 = (i3 & 64) != 0 ? flexModifyPlanCTAData.currentItemIndex : i;
        int i5 = (i3 & 128) != 0 ? flexModifyPlanCTAData.currentExperienceIndex : i2;
        LocalTime localTime2 = (i3 & 256) != 0 ? flexModifyPlanCTAData.availableTime : localTime;
        HalfStackCTARowData halfStackCTARowData2 = (i3 & 512) != 0 ? flexModifyPlanCTAData.ctaRowData : halfStackCTARowData;
        boolean z3 = (i3 & 1024) != 0 ? flexModifyPlanCTAData.showCloseIcon : z;
        String str11 = (i3 & 2048) != 0 ? flexModifyPlanCTAData.originalPlanId : str4;
        String str12 = (i3 & 4096) != 0 ? flexModifyPlanCTAData.waitTime : str5;
        boolean z4 = (i3 & 8192) != 0 ? flexModifyPlanCTAData.isWDW : z2;
        OrionFlex orionFlex3 = orionFlex2;
        OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState2 = (i3 & 16384) != 0 ? flexModifyPlanCTAData.flexSelectionNavigation : flexSelectionNavigationState;
        OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience modifyBundleExperience3 = (i3 & 32768) != 0 ? flexModifyPlanCTAData.pamModifyExperienceData : modifyBundleExperience;
        if ((i3 & 65536) != 0) {
            modifyBundleExperience2 = modifyBundleExperience3;
            str7 = flexModifyPlanCTAData.moduleTitle;
        } else {
            str7 = str6;
            modifyBundleExperience2 = modifyBundleExperience3;
        }
        return flexModifyPlanCTAData.copy(orionFlex3, str8, str9, str10, orionParkUiModel2, orionFacilityInfo2, i4, i5, localTime2, halfStackCTARowData2, z3, str11, str12, z4, flexSelectionNavigationState2, modifyBundleExperience2, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFlex getFlex() {
        return this.flex;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final HalfStackCTARowData getCtaRowData() {
        return this.ctaRowData;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOriginalPlanId() {
        return this.originalPlanId;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsWDW() {
        return this.isWDW;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final OrionExperiences.FlexSelectionNavigationState getFlexSelectionNavigation() {
        return this.flexSelectionNavigation;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience getPamModifyExperienceData() {
        return this.pamModifyExperienceData;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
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
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentItemIndex() {
        return this.currentItemIndex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @NotNull
    public final FlexModifyPlanCTAData copy(@NotNull OrionFlex flex, @NotNull String experienceName, @NotNull String experienceId, @NotNull String section, @NotNull OrionParkUiModel park, @NotNull OrionFacilityInfo facilityInfo, int currentItemIndex, int currentExperienceIndex, @NotNull LocalTime availableTime, @Nullable HalfStackCTARowData ctaRowData, boolean showCloseIcon, @NotNull String originalPlanId, @NotNull String waitTime, boolean isWDW, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation, @NotNull OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience pamModifyExperienceData, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(experienceId, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(availableTime, "availableTime");
        Intrinsics.checkNotNullParameter(originalPlanId, "originalPlanId");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(pamModifyExperienceData, "pamModifyExperienceData");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        return new FlexModifyPlanCTAData(flex, experienceName, experienceId, section, park, facilityInfo, currentItemIndex, currentExperienceIndex, availableTime, ctaRowData, showCloseIcon, originalPlanId, waitTime, isWDW, flexSelectionNavigation, pamModifyExperienceData, moduleTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexModifyPlanCTAData)) {
            return false;
        }
        FlexModifyPlanCTAData flexModifyPlanCTAData = (FlexModifyPlanCTAData) other;
        return Intrinsics.areEqual(this.flex, flexModifyPlanCTAData.flex) && Intrinsics.areEqual(this.experienceName, flexModifyPlanCTAData.experienceName) && Intrinsics.areEqual(this.experienceId, flexModifyPlanCTAData.experienceId) && Intrinsics.areEqual(this.section, flexModifyPlanCTAData.section) && Intrinsics.areEqual(this.park, flexModifyPlanCTAData.park) && Intrinsics.areEqual(this.facilityInfo, flexModifyPlanCTAData.facilityInfo) && this.currentItemIndex == flexModifyPlanCTAData.currentItemIndex && this.currentExperienceIndex == flexModifyPlanCTAData.currentExperienceIndex && Intrinsics.areEqual(this.availableTime, flexModifyPlanCTAData.availableTime) && Intrinsics.areEqual(this.ctaRowData, flexModifyPlanCTAData.ctaRowData) && this.showCloseIcon == flexModifyPlanCTAData.showCloseIcon && Intrinsics.areEqual(this.originalPlanId, flexModifyPlanCTAData.originalPlanId) && Intrinsics.areEqual(this.waitTime, flexModifyPlanCTAData.waitTime) && this.isWDW == flexModifyPlanCTAData.isWDW && this.flexSelectionNavigation == flexModifyPlanCTAData.flexSelectionNavigation && Intrinsics.areEqual(this.pamModifyExperienceData, flexModifyPlanCTAData.pamModifyExperienceData) && Intrinsics.areEqual(this.moduleTitle, flexModifyPlanCTAData.moduleTitle);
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
    public final String getExperienceId() {
        return this.experienceId;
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
    public final String getOriginalPlanId() {
        return this.originalPlanId;
    }

    @NotNull
    public final OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience getPamModifyExperienceData() {
        return this.pamModifyExperienceData;
    }

    @NotNull
    public final OrionParkUiModel getPark() {
        return this.park;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @NotNull
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.flex.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.section.hashCode()) * 31) + this.park.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + Integer.hashCode(this.currentItemIndex)) * 31) + Integer.hashCode(this.currentExperienceIndex)) * 31) + this.availableTime.hashCode()) * 31;
        HalfStackCTARowData halfStackCTARowData = this.ctaRowData;
        int iHashCode2 = (((((((((iHashCode + (halfStackCTARowData == null ? 0 : halfStackCTARowData.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31) + this.originalPlanId.hashCode()) * 31) + this.waitTime.hashCode()) * 31) + Boolean.hashCode(this.isWDW)) * 31;
        OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState = this.flexSelectionNavigation;
        return ((((iHashCode2 + (flexSelectionNavigationState != null ? flexSelectionNavigationState.hashCode() : 0)) * 31) + this.pamModifyExperienceData.hashCode()) * 31) + this.moduleTitle.hashCode();
    }

    public final boolean isWDW() {
        return this.isWDW;
    }

    @NotNull
    public String toString() {
        return "FlexModifyPlanCTAData(flex=" + this.flex + ", experienceName=" + this.experienceName + ", experienceId=" + this.experienceId + ", section=" + this.section + ", park=" + this.park + ", facilityInfo=" + this.facilityInfo + ", currentItemIndex=" + this.currentItemIndex + ", currentExperienceIndex=" + this.currentExperienceIndex + ", availableTime=" + this.availableTime + ", ctaRowData=" + this.ctaRowData + ", showCloseIcon=" + this.showCloseIcon + ", originalPlanId=" + this.originalPlanId + ", waitTime=" + this.waitTime + ", isWDW=" + this.isWDW + ", flexSelectionNavigation=" + this.flexSelectionNavigation + ", pamModifyExperienceData=" + this.pamModifyExperienceData + ", moduleTitle=" + this.moduleTitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.flex, flags);
        dest.writeString(this.experienceName);
        dest.writeString(this.experienceId);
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
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        dest.writeString(this.originalPlanId);
        dest.writeString(this.waitTime);
        dest.writeInt(this.isWDW ? 1 : 0);
        OrionExperiences.FlexSelectionNavigationState flexSelectionNavigationState = this.flexSelectionNavigation;
        if (flexSelectionNavigationState == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(flexSelectionNavigationState.name());
        }
        this.pamModifyExperienceData.writeToParcel(dest, flags);
        dest.writeString(this.moduleTitle);
    }
}
