package com.disney.wdpro.ma.orion.ui.review.purchase.individual.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0012HÆ\u0003J\u0089\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0006\u00101\u001a\u000202J\u0013\u00103\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000202HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000202R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/config/OrionReviewSelectionNavData;", "Landroid/os/Parcelable;", "activeGuestId", "", "productId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "attractionName", "parkName", "parkId", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "canChangeParty", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Z)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getAttractionName", "getParkName", "getParkId", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getCanChangeParty", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewSelectionNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionReviewSelectionNavData> CREATOR = new Creator();

    @NotNull
    private final String activeGuestId;

    @NotNull
    private final String attractionName;

    @NotNull
    private final LocalTime availTime;
    private final boolean canChangeParty;

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;

    @Nullable
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final Set<OrionGuestModel> ineligibleGuests;

    @Nullable
    private final String parkId;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionReviewSelectionNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionReviewSelectionNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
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
            return new OrionReviewSelectionNavData(string, string2, orionFacilityInfoCreateFromParcel, localTime, string3, string4, string5, string6, linkedHashSet, linkedHashSet2, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionReviewSelectionNavData[] newArray(int i) {
            return new OrionReviewSelectionNavData[i];
        }
    }

    public OrionReviewSelectionNavData(@NotNull String str, @NotNull String str2, @Nullable OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "activeGuestId");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(str4, "attractionName");
        Intrinsics.checkNotNullParameter(str5, "parkName");
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
        this.activeGuestId = str;
        this.productId = str2;
        this.facilityInfo = orionFacilityInfo;
        this.availTime = localTime;
        this.completionDeepLink = str3;
        this.attractionName = str4;
        this.parkName = str5;
        this.parkId = str6;
        this.eligibleGuests = set;
        this.ineligibleGuests = set2;
        this.canChangeParty = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewSelectionNavData copy$default(OrionReviewSelectionNavData orionReviewSelectionNavData, String str, String str2, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str3, String str4, String str5, String str6, Set set, Set set2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionReviewSelectionNavData.activeGuestId;
        }
        if ((i & 2) != 0) {
            str2 = orionReviewSelectionNavData.productId;
        }
        if ((i & 4) != 0) {
            orionFacilityInfo = orionReviewSelectionNavData.facilityInfo;
        }
        if ((i & 8) != 0) {
            localTime = orionReviewSelectionNavData.availTime;
        }
        if ((i & 16) != 0) {
            str3 = orionReviewSelectionNavData.completionDeepLink;
        }
        if ((i & 32) != 0) {
            str4 = orionReviewSelectionNavData.attractionName;
        }
        if ((i & 64) != 0) {
            str5 = orionReviewSelectionNavData.parkName;
        }
        if ((i & 128) != 0) {
            str6 = orionReviewSelectionNavData.parkId;
        }
        if ((i & 256) != 0) {
            set = orionReviewSelectionNavData.eligibleGuests;
        }
        if ((i & 512) != 0) {
            set2 = orionReviewSelectionNavData.ineligibleGuests;
        }
        if ((i & 1024) != 0) {
            z = orionReviewSelectionNavData.canChangeParty;
        }
        Set set3 = set2;
        boolean z2 = z;
        String str7 = str6;
        Set set4 = set;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        return orionReviewSelectionNavData.copy(str, str2, orionFacilityInfo2, localTime, str10, str8, str9, str7, set4, set3, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @NotNull
    public final Set<OrionGuestModel> component10() {
        return this.ineligibleGuests;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getCanChangeParty() {
        return this.canChangeParty;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final Set<OrionGuestModel> component9() {
        return this.eligibleGuests;
    }

    @NotNull
    public final OrionReviewSelectionNavData copy(@NotNull String activeGuestId, @NotNull String productId, @Nullable OrionFacilityInfo facilityInfo, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @NotNull String attractionName, @NotNull String parkName, @Nullable String parkId, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, boolean canChangeParty) {
        Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        return new OrionReviewSelectionNavData(activeGuestId, productId, facilityInfo, availTime, completionDeepLink, attractionName, parkName, parkId, eligibleGuests, ineligibleGuests, canChangeParty);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewSelectionNavData)) {
            return false;
        }
        OrionReviewSelectionNavData orionReviewSelectionNavData = (OrionReviewSelectionNavData) other;
        return Intrinsics.areEqual(this.activeGuestId, orionReviewSelectionNavData.activeGuestId) && Intrinsics.areEqual(this.productId, orionReviewSelectionNavData.productId) && Intrinsics.areEqual(this.facilityInfo, orionReviewSelectionNavData.facilityInfo) && Intrinsics.areEqual(this.availTime, orionReviewSelectionNavData.availTime) && Intrinsics.areEqual(this.completionDeepLink, orionReviewSelectionNavData.completionDeepLink) && Intrinsics.areEqual(this.attractionName, orionReviewSelectionNavData.attractionName) && Intrinsics.areEqual(this.parkName, orionReviewSelectionNavData.parkName) && Intrinsics.areEqual(this.parkId, orionReviewSelectionNavData.parkId) && Intrinsics.areEqual(this.eligibleGuests, orionReviewSelectionNavData.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionReviewSelectionNavData.ineligibleGuests) && this.canChangeParty == orionReviewSelectionNavData.canChangeParty;
    }

    @NotNull
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    public final boolean getCanChangeParty() {
        return this.canChangeParty;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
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

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int iHashCode = ((this.activeGuestId.hashCode() * 31) + this.productId.hashCode()) * 31;
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        int iHashCode2 = (((iHashCode + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31) + this.availTime.hashCode()) * 31;
        String str = this.completionDeepLink;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31;
        String str2 = this.parkId;
        return ((((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + Boolean.hashCode(this.canChangeParty);
    }

    @NotNull
    public String toString() {
        return "OrionReviewSelectionNavData(activeGuestId=" + this.activeGuestId + ", productId=" + this.productId + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", canChangeParty=" + this.canChangeParty + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.activeGuestId);
        dest.writeString(this.productId);
        OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
        if (orionFacilityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFacilityInfo.writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.availTime);
        dest.writeString(this.completionDeepLink);
        dest.writeString(this.attractionName);
        dest.writeString(this.parkName);
        dest.writeString(this.parkId);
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
        dest.writeInt(this.canChangeParty ? 1 : 0);
    }
}
