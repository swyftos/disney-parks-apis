package com.disney.wdpro.ma.orion.ui.experiences.navigation;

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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001J\u0006\u0010%\u001a\u00020\u0005J\u0013\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToExperienceDetailsData;", "Landroid/os/Parcelable;", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "currentExperienceIndex", "", "section", "", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "isModification", "", "moduleTitle", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;ZLjava/lang/String;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "getCurrentExperienceIndex", "()I", "getSection", "()Ljava/lang/String;", "getPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "()Z", "getModuleTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigateToExperienceDetailsData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<NavigateToExperienceDetailsData> CREATOR = new Creator();
    private final int currentExperienceIndex;

    @NotNull
    private final OrionExperience experience;

    @NotNull
    private final OrionFacilityInfo facilityInfo;
    private final boolean isModification;

    @NotNull
    private final String moduleTitle;

    @NotNull
    private final OrionParkUiModel park;

    @NotNull
    private final String section;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NavigateToExperienceDetailsData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToExperienceDetailsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NavigateToExperienceDetailsData(parcel.readParcelable(NavigateToExperienceDetailsData.class.getClassLoader()), parcel.readInt(), parcel.readString(), parcel.readParcelable(NavigateToExperienceDetailsData.class.getClassLoader()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToExperienceDetailsData[] newArray(int i) {
            return new NavigateToExperienceDetailsData[i];
        }
    }

    public NavigateToExperienceDetailsData(@NotNull OrionExperience orionExperience, int i, @NotNull String str, @NotNull OrionParkUiModel orionParkUiModel, @NotNull OrionFacilityInfo orionFacilityInfo, boolean z, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(orionExperience, "experience");
        Intrinsics.checkNotNullParameter(str, "section");
        Intrinsics.checkNotNullParameter(orionParkUiModel, "park");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str2, "moduleTitle");
        this.experience = orionExperience;
        this.currentExperienceIndex = i;
        this.section = str;
        this.park = orionParkUiModel;
        this.facilityInfo = orionFacilityInfo;
        this.isModification = z;
        this.moduleTitle = str2;
    }

    public static /* synthetic */ NavigateToExperienceDetailsData copy$default(NavigateToExperienceDetailsData navigateToExperienceDetailsData, OrionExperience orionExperience, int i, String str, OrionParkUiModel orionParkUiModel, OrionFacilityInfo orionFacilityInfo, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            orionExperience = navigateToExperienceDetailsData.experience;
        }
        if ((i2 & 2) != 0) {
            i = navigateToExperienceDetailsData.currentExperienceIndex;
        }
        if ((i2 & 4) != 0) {
            str = navigateToExperienceDetailsData.section;
        }
        if ((i2 & 8) != 0) {
            orionParkUiModel = navigateToExperienceDetailsData.park;
        }
        if ((i2 & 16) != 0) {
            orionFacilityInfo = navigateToExperienceDetailsData.facilityInfo;
        }
        if ((i2 & 32) != 0) {
            z = navigateToExperienceDetailsData.isModification;
        }
        if ((i2 & 64) != 0) {
            str2 = navigateToExperienceDetailsData.moduleTitle;
        }
        boolean z2 = z;
        String str3 = str2;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        String str4 = str;
        return navigateToExperienceDetailsData.copy(orionExperience, i, str4, orionParkUiModel, orionFacilityInfo2, z2, str3);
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsModification() {
        return this.isModification;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    @NotNull
    public final NavigateToExperienceDetailsData copy(@NotNull OrionExperience experience, int currentExperienceIndex, @NotNull String section, @NotNull OrionParkUiModel park, @NotNull OrionFacilityInfo facilityInfo, boolean isModification, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        return new NavigateToExperienceDetailsData(experience, currentExperienceIndex, section, park, facilityInfo, isModification, moduleTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToExperienceDetailsData)) {
            return false;
        }
        NavigateToExperienceDetailsData navigateToExperienceDetailsData = (NavigateToExperienceDetailsData) other;
        return Intrinsics.areEqual(this.experience, navigateToExperienceDetailsData.experience) && this.currentExperienceIndex == navigateToExperienceDetailsData.currentExperienceIndex && Intrinsics.areEqual(this.section, navigateToExperienceDetailsData.section) && Intrinsics.areEqual(this.park, navigateToExperienceDetailsData.park) && Intrinsics.areEqual(this.facilityInfo, navigateToExperienceDetailsData.facilityInfo) && this.isModification == navigateToExperienceDetailsData.isModification && Intrinsics.areEqual(this.moduleTitle, navigateToExperienceDetailsData.moduleTitle);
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
    public final String getModuleTitle() {
        return this.moduleTitle;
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
        return (((((((((((this.experience.hashCode() * 31) + Integer.hashCode(this.currentExperienceIndex)) * 31) + this.section.hashCode()) * 31) + this.park.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + Boolean.hashCode(this.isModification)) * 31) + this.moduleTitle.hashCode();
    }

    public final boolean isModification() {
        return this.isModification;
    }

    @NotNull
    public String toString() {
        return "NavigateToExperienceDetailsData(experience=" + this.experience + ", currentExperienceIndex=" + this.currentExperienceIndex + ", section=" + this.section + ", park=" + this.park + ", facilityInfo=" + this.facilityInfo + ", isModification=" + this.isModification + ", moduleTitle=" + this.moduleTitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.experience, flags);
        dest.writeInt(this.currentExperienceIndex);
        dest.writeString(this.section);
        dest.writeParcelable(this.park, flags);
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeInt(this.isModification ? 1 : 0);
        dest.writeString(this.moduleTitle);
    }
}
