package com.disney.wdpro.ma.orion.ui.dead_end;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jm\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0006\u0010,\u001a\u00020-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020-HÖ\u0001J\t\u00103\u001a\u00020\u0007HÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndNavData;", "Landroid/os/Parcelable;", "navScreenType", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "userEligibilityType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "parkName", "", "attractionName", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/Set;Ljava/util/Set;Ljava/time/LocalTime;)V", "getNavScreenType", "()Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "getUserEligibilityType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "setUserEligibilityType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;)V", "getParkName", "()Ljava/lang/String;", "getAttractionName", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getAvailTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDeadEndNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionDeadEndNavData> CREATOR = new Creator();

    @Nullable
    private final String attractionName;

    @Nullable
    private final LocalTime availTime;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;

    @Nullable
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final Set<OrionGuestModel> ineligibleGuests;

    @NotNull
    private final OrionNavigationScreenType navScreenType;

    @Nullable
    private final String parkName;

    @NotNull
    private OrionUserEligibility.Type userEligibilityType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionDeadEndNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionDeadEndNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionNavigationScreenType orionNavigationScreenTypeCreateFromParcel = OrionNavigationScreenType.CREATOR.createFromParcel(parcel);
            OrionUserEligibility.Type parcelable = parcel.readParcelable(OrionDeadEndNavData.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashSet2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new OrionDeadEndNavData(orionNavigationScreenTypeCreateFromParcel, parcelable, string, string2, orionFacilityInfoCreateFromParcel, linkedHashSet, linkedHashSet2, (LocalTime) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionDeadEndNavData[] newArray(int i) {
            return new OrionDeadEndNavData[i];
        }
    }

    public OrionDeadEndNavData(@NotNull OrionNavigationScreenType orionNavigationScreenType, @NotNull OrionUserEligibility.Type type, @Nullable String str, @Nullable String str2, @Nullable OrionFacilityInfo orionFacilityInfo, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable LocalTime localTime) {
        Intrinsics.checkNotNullParameter(orionNavigationScreenType, "navScreenType");
        Intrinsics.checkNotNullParameter(type, "userEligibilityType");
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
        this.navScreenType = orionNavigationScreenType;
        this.userEligibilityType = type;
        this.parkName = str;
        this.attractionName = str2;
        this.facilityInfo = orionFacilityInfo;
        this.eligibleGuests = set;
        this.ineligibleGuests = set2;
        this.availTime = localTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionDeadEndNavData copy$default(OrionDeadEndNavData orionDeadEndNavData, OrionNavigationScreenType orionNavigationScreenType, OrionUserEligibility.Type type, String str, String str2, OrionFacilityInfo orionFacilityInfo, Set set, Set set2, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            orionNavigationScreenType = orionDeadEndNavData.navScreenType;
        }
        if ((i & 2) != 0) {
            type = orionDeadEndNavData.userEligibilityType;
        }
        if ((i & 4) != 0) {
            str = orionDeadEndNavData.parkName;
        }
        if ((i & 8) != 0) {
            str2 = orionDeadEndNavData.attractionName;
        }
        if ((i & 16) != 0) {
            orionFacilityInfo = orionDeadEndNavData.facilityInfo;
        }
        if ((i & 32) != 0) {
            set = orionDeadEndNavData.eligibleGuests;
        }
        if ((i & 64) != 0) {
            set2 = orionDeadEndNavData.ineligibleGuests;
        }
        if ((i & 128) != 0) {
            localTime = orionDeadEndNavData.availTime;
        }
        Set set3 = set2;
        LocalTime localTime2 = localTime;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        Set set4 = set;
        return orionDeadEndNavData.copy(orionNavigationScreenType, type, str, str2, orionFacilityInfo2, set4, set3, localTime2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionNavigationScreenType getNavScreenType() {
        return this.navScreenType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionUserEligibility.Type getUserEligibilityType() {
        return this.userEligibilityType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final Set<OrionGuestModel> component6() {
        return this.eligibleGuests;
    }

    @NotNull
    public final Set<OrionGuestModel> component7() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @NotNull
    public final OrionDeadEndNavData copy(@NotNull OrionNavigationScreenType navScreenType, @NotNull OrionUserEligibility.Type userEligibilityType, @Nullable String parkName, @Nullable String attractionName, @Nullable OrionFacilityInfo facilityInfo, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable LocalTime availTime) {
        Intrinsics.checkNotNullParameter(navScreenType, "navScreenType");
        Intrinsics.checkNotNullParameter(userEligibilityType, "userEligibilityType");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        return new OrionDeadEndNavData(navScreenType, userEligibilityType, parkName, attractionName, facilityInfo, eligibleGuests, ineligibleGuests, availTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDeadEndNavData)) {
            return false;
        }
        OrionDeadEndNavData orionDeadEndNavData = (OrionDeadEndNavData) other;
        return this.navScreenType == orionDeadEndNavData.navScreenType && this.userEligibilityType == orionDeadEndNavData.userEligibilityType && Intrinsics.areEqual(this.parkName, orionDeadEndNavData.parkName) && Intrinsics.areEqual(this.attractionName, orionDeadEndNavData.attractionName) && Intrinsics.areEqual(this.facilityInfo, orionDeadEndNavData.facilityInfo) && Intrinsics.areEqual(this.eligibleGuests, orionDeadEndNavData.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionDeadEndNavData.ineligibleGuests) && Intrinsics.areEqual(this.availTime, orionDeadEndNavData.availTime);
    }

    @Nullable
    public final String getAttractionName() {
        return this.attractionName;
    }

    @Nullable
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @NotNull
    public final Set<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @Nullable
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final Set<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final OrionNavigationScreenType getNavScreenType() {
        return this.navScreenType;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final OrionUserEligibility.Type getUserEligibilityType() {
        return this.userEligibilityType;
    }

    public int hashCode() {
        int iHashCode = ((this.navScreenType.hashCode() * 31) + this.userEligibilityType.hashCode()) * 31;
        String str = this.parkName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.attractionName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        int iHashCode4 = (((((iHashCode3 + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31;
        LocalTime localTime = this.availTime;
        return iHashCode4 + (localTime != null ? localTime.hashCode() : 0);
    }

    public final void setUserEligibilityType(@NotNull OrionUserEligibility.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.userEligibilityType = type;
    }

    @NotNull
    public String toString() {
        return "OrionDeadEndNavData(navScreenType=" + this.navScreenType + ", userEligibilityType=" + this.userEligibilityType + ", parkName=" + this.parkName + ", attractionName=" + this.attractionName + ", facilityInfo=" + this.facilityInfo + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", availTime=" + this.availTime + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.navScreenType.writeToParcel(dest, flags);
        dest.writeParcelable(this.userEligibilityType, flags);
        dest.writeString(this.parkName);
        dest.writeString(this.attractionName);
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        if (orionFacilityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFacilityInfo.writeToParcel(dest, flags);
        }
        Set<OrionGuestModel> set = this.eligibleGuests;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it = set.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        Set<OrionGuestModel> set2 = this.ineligibleGuests;
        dest.writeInt(set2.size());
        Iterator<OrionGuestModel> it2 = set2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.availTime);
    }

    public /* synthetic */ OrionDeadEndNavData(OrionNavigationScreenType orionNavigationScreenType, OrionUserEligibility.Type type, String str, String str2, OrionFacilityInfo orionFacilityInfo, Set set, Set set2, LocalTime localTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionNavigationScreenType, type, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : orionFacilityInfo, set, set2, (i & 128) != 0 ? null : localTime);
    }
}
