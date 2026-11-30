package com.disney.wdpro.ma.orion.ui.experiences.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010%\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b%\u0010\u0014J\u0010\u0010&\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010'\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0010\u0010(\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010 Jt\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b+\u0010 J\u0010\u0010,\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b,\u0010\u0014J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010 R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b8\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010\u0014R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b=\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b>\u0010\u0014R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b?\u0010 R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b@\u0010 ¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToStandByDetailsData;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "standByWait", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "experienceName", "parkName", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "standByState", "", "partySize", "currentExperienceIndex", "currentItemIndex", "section", "moduleTitle", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;IIILjava/lang/String;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "component2", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "component3", "()Ljava/lang/String;", "component4", "component5", "()Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;IIILjava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToStandByDetailsData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "getStandByWait", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getFacilityInfo", "Ljava/lang/String;", "getExperienceName", "getParkName", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "getStandByState", "I", "getPartySize", "getCurrentExperienceIndex", "getCurrentItemIndex", "getSection", "getModuleTitle", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigateToStandByDetailsData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<NavigateToStandByDetailsData> CREATOR = new Creator();
    private final int currentExperienceIndex;
    private final int currentItemIndex;

    @NotNull
    private final String experienceName;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final String moduleTitle;

    @NotNull
    private final String parkName;
    private final int partySize;

    @NotNull
    private final String section;

    @NotNull
    private final OrionStandbyTypeResolver.OrionStandbyType standByState;

    @NotNull
    private final OrionStandbyWait standByWait;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NavigateToStandByDetailsData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToStandByDetailsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NavigateToStandByDetailsData(parcel.readParcelable(NavigateToStandByDetailsData.class.getClassLoader()), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), (OrionStandbyTypeResolver.OrionStandbyType) parcel.readValue(NavigateToStandByDetailsData.class.getClassLoader()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavigateToStandByDetailsData[] newArray(int i) {
            return new NavigateToStandByDetailsData[i];
        }
    }

    public NavigateToStandByDetailsData(@NotNull OrionStandbyWait orionStandbyWait, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, @NotNull OrionStandbyTypeResolver.OrionStandbyType orionStandbyType, int i, int i2, int i3, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(orionStandbyWait, "standByWait");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "experienceName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(orionStandbyType, "standByState");
        Intrinsics.checkNotNullParameter(str3, "section");
        Intrinsics.checkNotNullParameter(str4, "moduleTitle");
        this.standByWait = orionStandbyWait;
        this.facilityInfo = orionFacilityInfo;
        this.experienceName = str;
        this.parkName = str2;
        this.standByState = orionStandbyType;
        this.partySize = i;
        this.currentExperienceIndex = i2;
        this.currentItemIndex = i3;
        this.section = str3;
        this.moduleTitle = str4;
    }

    public static /* synthetic */ NavigateToStandByDetailsData copy$default(NavigateToStandByDetailsData navigateToStandByDetailsData, OrionStandbyWait orionStandbyWait, OrionFacilityInfo orionFacilityInfo, String str, String str2, OrionStandbyTypeResolver.OrionStandbyType orionStandbyType, int i, int i2, int i3, String str3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            orionStandbyWait = navigateToStandByDetailsData.standByWait;
        }
        if ((i4 & 2) != 0) {
            orionFacilityInfo = navigateToStandByDetailsData.facilityInfo;
        }
        if ((i4 & 4) != 0) {
            str = navigateToStandByDetailsData.experienceName;
        }
        if ((i4 & 8) != 0) {
            str2 = navigateToStandByDetailsData.parkName;
        }
        if ((i4 & 16) != 0) {
            orionStandbyType = navigateToStandByDetailsData.standByState;
        }
        if ((i4 & 32) != 0) {
            i = navigateToStandByDetailsData.partySize;
        }
        if ((i4 & 64) != 0) {
            i2 = navigateToStandByDetailsData.currentExperienceIndex;
        }
        if ((i4 & 128) != 0) {
            i3 = navigateToStandByDetailsData.currentItemIndex;
        }
        if ((i4 & 256) != 0) {
            str3 = navigateToStandByDetailsData.section;
        }
        if ((i4 & 512) != 0) {
            str4 = navigateToStandByDetailsData.moduleTitle;
        }
        String str5 = str3;
        String str6 = str4;
        int i5 = i2;
        int i6 = i3;
        OrionStandbyTypeResolver.OrionStandbyType orionStandbyType2 = orionStandbyType;
        int i7 = i;
        return navigateToStandByDetailsData.copy(orionStandbyWait, orionFacilityInfo, str, str2, orionStandbyType2, i7, i5, i6, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionStandbyWait getStandByWait() {
        return this.standByWait;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperienceName() {
        return this.experienceName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionStandbyTypeResolver.OrionStandbyType getStandByState() {
        return this.standByState;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentExperienceIndex() {
        return this.currentExperienceIndex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCurrentItemIndex() {
        return this.currentItemIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    public final NavigateToStandByDetailsData copy(@NotNull OrionStandbyWait standByWait, @NotNull OrionFacilityInfo facilityInfo, @NotNull String experienceName, @NotNull String parkName, @NotNull OrionStandbyTypeResolver.OrionStandbyType standByState, int partySize, int currentExperienceIndex, int currentItemIndex, @NotNull String section, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(standByWait, "standByWait");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(standByState, "standByState");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        return new NavigateToStandByDetailsData(standByWait, facilityInfo, experienceName, parkName, standByState, partySize, currentExperienceIndex, currentItemIndex, section, moduleTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToStandByDetailsData)) {
            return false;
        }
        NavigateToStandByDetailsData navigateToStandByDetailsData = (NavigateToStandByDetailsData) other;
        return Intrinsics.areEqual(this.standByWait, navigateToStandByDetailsData.standByWait) && Intrinsics.areEqual(this.facilityInfo, navigateToStandByDetailsData.facilityInfo) && Intrinsics.areEqual(this.experienceName, navigateToStandByDetailsData.experienceName) && Intrinsics.areEqual(this.parkName, navigateToStandByDetailsData.parkName) && Intrinsics.areEqual(this.standByState, navigateToStandByDetailsData.standByState) && this.partySize == navigateToStandByDetailsData.partySize && this.currentExperienceIndex == navigateToStandByDetailsData.currentExperienceIndex && this.currentItemIndex == navigateToStandByDetailsData.currentItemIndex && Intrinsics.areEqual(this.section, navigateToStandByDetailsData.section) && Intrinsics.areEqual(this.moduleTitle, navigateToStandByDetailsData.moduleTitle);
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
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    @NotNull
    public final OrionStandbyTypeResolver.OrionStandbyType getStandByState() {
        return this.standByState;
    }

    @NotNull
    public final OrionStandbyWait getStandByWait() {
        return this.standByWait;
    }

    public int hashCode() {
        return (((((((((((((((((this.standByWait.hashCode() * 31) + this.facilityInfo.hashCode()) * 31) + this.experienceName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.standByState.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + Integer.hashCode(this.currentExperienceIndex)) * 31) + Integer.hashCode(this.currentItemIndex)) * 31) + this.section.hashCode()) * 31) + this.moduleTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToStandByDetailsData(standByWait=" + this.standByWait + ", facilityInfo=" + this.facilityInfo + ", experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", standByState=" + this.standByState + ", partySize=" + this.partySize + ", currentExperienceIndex=" + this.currentExperienceIndex + ", currentItemIndex=" + this.currentItemIndex + ", section=" + this.section + ", moduleTitle=" + this.moduleTitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.standByWait, flags);
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeString(this.experienceName);
        dest.writeString(this.parkName);
        dest.writeValue(this.standByState);
        dest.writeInt(this.partySize);
        dest.writeInt(this.currentExperienceIndex);
        dest.writeInt(this.currentItemIndex);
        dest.writeString(this.section);
        dest.writeString(this.moduleTitle);
    }
}
