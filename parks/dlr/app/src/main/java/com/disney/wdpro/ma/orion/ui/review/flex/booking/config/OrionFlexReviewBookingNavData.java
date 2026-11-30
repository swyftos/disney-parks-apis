package com.disney.wdpro.ma.orion.ui.review.flex.booking.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0014HÆ\u0003J\u0091\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u000206HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000206R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010'¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/config/OrionFlexReviewBookingNavData;", "Landroid/os/Parcelable;", "activeGuestId", "", "eligibleParty", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleParty", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "parkId", "parkName", "originalAttractionName", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "completionDeeplink", "geniePlusCompletionDeepLink", "isOnboarded", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Z)V", "getActiveGuestId", "()Ljava/lang/String;", "getEligibleParty", "()Ljava/util/Set;", "getIneligibleParty", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getParkId", "getParkName", "getOriginalAttractionName", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getCompletionDeeplink", "getGeniePlusCompletionDeepLink", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexReviewBookingNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexReviewBookingNavData> CREATOR = new Creator();

    @NotNull
    private final String activeGuestId;

    @NotNull
    private final LocalTime availTime;

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final Set<OrionGuestModel> eligibleParty;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @Nullable
    private final String geniePlusCompletionDeepLink;

    @NotNull
    private final Set<OrionGuestModel> ineligibleParty;
    private final boolean isOnboarded;

    @NotNull
    private final String originalAttractionName;

    @NotNull
    private final String parkId;

    @NotNull
    private final String parkName;

    @NotNull
    private final OrionProductType productType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexReviewBookingNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexReviewBookingNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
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
            return new OrionFlexReviewBookingNavData(string, linkedHashSet, linkedHashSet2, OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), OrionProductType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexReviewBookingNavData[] newArray(int i) {
            return new OrionFlexReviewBookingNavData[i];
        }
    }

    public OrionFlexReviewBookingNavData(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull OrionProductType orionProductType, @Nullable String str5, @Nullable String str6, boolean z) {
        Intrinsics.checkNotNullParameter(str, "activeGuestId");
        Intrinsics.checkNotNullParameter(set, "eligibleParty");
        Intrinsics.checkNotNullParameter(set2, "ineligibleParty");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(str2, "parkId");
        Intrinsics.checkNotNullParameter(str3, "parkName");
        Intrinsics.checkNotNullParameter(str4, "originalAttractionName");
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        this.activeGuestId = str;
        this.eligibleParty = set;
        this.ineligibleParty = set2;
        this.facilityInfo = orionFacilityInfo;
        this.availTime = localTime;
        this.parkId = str2;
        this.parkName = str3;
        this.originalAttractionName = str4;
        this.productType = orionProductType;
        this.completionDeeplink = str5;
        this.geniePlusCompletionDeepLink = str6;
        this.isOnboarded = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexReviewBookingNavData copy$default(OrionFlexReviewBookingNavData orionFlexReviewBookingNavData, String str, Set set, Set set2, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str2, String str3, String str4, OrionProductType orionProductType, String str5, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexReviewBookingNavData.activeGuestId;
        }
        if ((i & 2) != 0) {
            set = orionFlexReviewBookingNavData.eligibleParty;
        }
        if ((i & 4) != 0) {
            set2 = orionFlexReviewBookingNavData.ineligibleParty;
        }
        if ((i & 8) != 0) {
            orionFacilityInfo = orionFlexReviewBookingNavData.facilityInfo;
        }
        if ((i & 16) != 0) {
            localTime = orionFlexReviewBookingNavData.availTime;
        }
        if ((i & 32) != 0) {
            str2 = orionFlexReviewBookingNavData.parkId;
        }
        if ((i & 64) != 0) {
            str3 = orionFlexReviewBookingNavData.parkName;
        }
        if ((i & 128) != 0) {
            str4 = orionFlexReviewBookingNavData.originalAttractionName;
        }
        if ((i & 256) != 0) {
            orionProductType = orionFlexReviewBookingNavData.productType;
        }
        if ((i & 512) != 0) {
            str5 = orionFlexReviewBookingNavData.completionDeeplink;
        }
        if ((i & 1024) != 0) {
            str6 = orionFlexReviewBookingNavData.geniePlusCompletionDeepLink;
        }
        if ((i & 2048) != 0) {
            z = orionFlexReviewBookingNavData.isOnboarded;
        }
        String str7 = str6;
        boolean z2 = z;
        OrionProductType orionProductType2 = orionProductType;
        String str8 = str5;
        String str9 = str3;
        String str10 = str4;
        LocalTime localTime2 = localTime;
        String str11 = str2;
        return orionFlexReviewBookingNavData.copy(str, set, set2, orionFacilityInfo, localTime2, str11, str9, str10, orionProductType2, str8, str7, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGeniePlusCompletionDeepLink() {
        return this.geniePlusCompletionDeepLink;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public final Set<OrionGuestModel> component2() {
        return this.eligibleParty;
    }

    @NotNull
    public final Set<OrionGuestModel> component3() {
        return this.ineligibleParty;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOriginalAttractionName() {
        return this.originalAttractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final OrionFlexReviewBookingNavData copy(@NotNull String activeGuestId, @NotNull Set<OrionGuestModel> eligibleParty, @NotNull Set<OrionGuestModel> ineligibleParty, @NotNull OrionFacilityInfo facilityInfo, @NotNull LocalTime availTime, @NotNull String parkId, @NotNull String parkName, @NotNull String originalAttractionName, @NotNull OrionProductType productType, @Nullable String completionDeeplink, @Nullable String geniePlusCompletionDeepLink, boolean isOnboarded) {
        Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
        Intrinsics.checkNotNullParameter(eligibleParty, "eligibleParty");
        Intrinsics.checkNotNullParameter(ineligibleParty, "ineligibleParty");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(originalAttractionName, "originalAttractionName");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        return new OrionFlexReviewBookingNavData(activeGuestId, eligibleParty, ineligibleParty, facilityInfo, availTime, parkId, parkName, originalAttractionName, productType, completionDeeplink, geniePlusCompletionDeepLink, isOnboarded);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexReviewBookingNavData)) {
            return false;
        }
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData = (OrionFlexReviewBookingNavData) other;
        return Intrinsics.areEqual(this.activeGuestId, orionFlexReviewBookingNavData.activeGuestId) && Intrinsics.areEqual(this.eligibleParty, orionFlexReviewBookingNavData.eligibleParty) && Intrinsics.areEqual(this.ineligibleParty, orionFlexReviewBookingNavData.ineligibleParty) && Intrinsics.areEqual(this.facilityInfo, orionFlexReviewBookingNavData.facilityInfo) && Intrinsics.areEqual(this.availTime, orionFlexReviewBookingNavData.availTime) && Intrinsics.areEqual(this.parkId, orionFlexReviewBookingNavData.parkId) && Intrinsics.areEqual(this.parkName, orionFlexReviewBookingNavData.parkName) && Intrinsics.areEqual(this.originalAttractionName, orionFlexReviewBookingNavData.originalAttractionName) && this.productType == orionFlexReviewBookingNavData.productType && Intrinsics.areEqual(this.completionDeeplink, orionFlexReviewBookingNavData.completionDeeplink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, orionFlexReviewBookingNavData.geniePlusCompletionDeepLink) && this.isOnboarded == orionFlexReviewBookingNavData.isOnboarded;
    }

    @NotNull
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @NotNull
    public final LocalTime getAvailTime() {
        return this.availTime;
    }

    @Nullable
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final Set<OrionGuestModel> getEligibleParty() {
        return this.eligibleParty;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final String getGeniePlusCompletionDeepLink() {
        return this.geniePlusCompletionDeepLink;
    }

    @NotNull
    public final Set<OrionGuestModel> getIneligibleParty() {
        return this.ineligibleParty;
    }

    @NotNull
    public final String getOriginalAttractionName() {
        return this.originalAttractionName;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final OrionProductType getProductType() {
        return this.productType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.activeGuestId.hashCode() * 31) + this.eligibleParty.hashCode()) * 31) + this.ineligibleParty.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.availTime.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.originalAttractionName.hashCode()) * 31) + this.productType.hashCode()) * 31;
        String str = this.completionDeeplink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.geniePlusCompletionDeepLink;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOnboarded);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "OrionFlexReviewBookingNavData(activeGuestId=" + this.activeGuestId + ", eligibleParty=" + this.eligibleParty + ", ineligibleParty=" + this.ineligibleParty + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", parkId=" + this.parkId + ", parkName=" + this.parkName + ", originalAttractionName=" + this.originalAttractionName + ", productType=" + this.productType + ", completionDeeplink=" + this.completionDeeplink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.activeGuestId);
        Set<OrionGuestModel> set = this.eligibleParty;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it = set.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        Set<OrionGuestModel> set2 = this.ineligibleParty;
        dest.writeInt(set2.size());
        Iterator<OrionGuestModel> it2 = set2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeSerializable(this.availTime);
        dest.writeString(this.parkId);
        dest.writeString(this.parkName);
        dest.writeString(this.originalAttractionName);
        dest.writeString(this.productType.name());
        dest.writeString(this.completionDeeplink);
        dest.writeString(this.geniePlusCompletionDeepLink);
        dest.writeInt(this.isOnboarded ? 1 : 0);
    }
}
