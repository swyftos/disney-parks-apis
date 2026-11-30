package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003Jw\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/MARedemptionInfo;", "", "entitlementType", "Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/RedemptionEntitlementType;", "experienceName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "parkName", "", "facilityId", "facilityType", "startTime", "Ljava/time/LocalTime;", "endTime", "experienceImgUrl", "arrivalDisplayText", "guests", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/MARedemptionGuest;", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/RedemptionEntitlementType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEntitlementType", "()Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/RedemptionEntitlementType;", "getExperienceName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getParkName", "()Ljava/lang/String;", "getFacilityId", "getFacilityType", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getExperienceImgUrl", "getArrivalDisplayText", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MARedemptionInfo {

    @NotNull
    private final String arrivalDisplayText;

    @Nullable
    private final LocalTime endTime;

    @NotNull
    private final RedemptionEntitlementType entitlementType;

    @NotNull
    private final String experienceImgUrl;

    @NotNull
    private final TextWithAccessibility experienceName;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityType;

    @NotNull
    private final List<MARedemptionGuest> guests;

    @NotNull
    private final String parkName;

    @Nullable
    private final LocalTime startTime;

    public MARedemptionInfo(@NotNull RedemptionEntitlementType redemptionEntitlementType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable LocalTime localTime, @Nullable LocalTime localTime2, @NotNull String str4, @NotNull String str5, @NotNull List<MARedemptionGuest> list) {
        Intrinsics.checkNotNullParameter(redemptionEntitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "experienceName");
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        Intrinsics.checkNotNullParameter(str3, "facilityType");
        Intrinsics.checkNotNullParameter(str4, "experienceImgUrl");
        Intrinsics.checkNotNullParameter(str5, "arrivalDisplayText");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.entitlementType = redemptionEntitlementType;
        this.experienceName = textWithAccessibility;
        this.parkName = str;
        this.facilityId = str2;
        this.facilityType = str3;
        this.startTime = localTime;
        this.endTime = localTime2;
        this.experienceImgUrl = str4;
        this.arrivalDisplayText = str5;
        this.guests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MARedemptionInfo copy$default(MARedemptionInfo mARedemptionInfo, RedemptionEntitlementType redemptionEntitlementType, TextWithAccessibility textWithAccessibility, String str, String str2, String str3, LocalTime localTime, LocalTime localTime2, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            redemptionEntitlementType = mARedemptionInfo.entitlementType;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mARedemptionInfo.experienceName;
        }
        if ((i & 4) != 0) {
            str = mARedemptionInfo.parkName;
        }
        if ((i & 8) != 0) {
            str2 = mARedemptionInfo.facilityId;
        }
        if ((i & 16) != 0) {
            str3 = mARedemptionInfo.facilityType;
        }
        if ((i & 32) != 0) {
            localTime = mARedemptionInfo.startTime;
        }
        if ((i & 64) != 0) {
            localTime2 = mARedemptionInfo.endTime;
        }
        if ((i & 128) != 0) {
            str4 = mARedemptionInfo.experienceImgUrl;
        }
        if ((i & 256) != 0) {
            str5 = mARedemptionInfo.arrivalDisplayText;
        }
        if ((i & 512) != 0) {
            list = mARedemptionInfo.guests;
        }
        String str6 = str5;
        List list2 = list;
        LocalTime localTime3 = localTime2;
        String str7 = str4;
        String str8 = str3;
        LocalTime localTime4 = localTime;
        return mARedemptionInfo.copy(redemptionEntitlementType, textWithAccessibility, str, str2, str8, localTime4, localTime3, str7, str6, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RedemptionEntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    public final List<MARedemptionGuest> component10() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getExperienceName() {
        return this.experienceName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExperienceImgUrl() {
        return this.experienceImgUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getArrivalDisplayText() {
        return this.arrivalDisplayText;
    }

    @NotNull
    public final MARedemptionInfo copy(@NotNull RedemptionEntitlementType entitlementType, @NotNull TextWithAccessibility experienceName, @NotNull String parkName, @NotNull String facilityId, @NotNull String facilityType, @Nullable LocalTime startTime, @Nullable LocalTime endTime, @NotNull String experienceImgUrl, @NotNull String arrivalDisplayText, @NotNull List<MARedemptionGuest> guests) {
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(experienceImgUrl, "experienceImgUrl");
        Intrinsics.checkNotNullParameter(arrivalDisplayText, "arrivalDisplayText");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new MARedemptionInfo(entitlementType, experienceName, parkName, facilityId, facilityType, startTime, endTime, experienceImgUrl, arrivalDisplayText, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MARedemptionInfo)) {
            return false;
        }
        MARedemptionInfo mARedemptionInfo = (MARedemptionInfo) other;
        return this.entitlementType == mARedemptionInfo.entitlementType && Intrinsics.areEqual(this.experienceName, mARedemptionInfo.experienceName) && Intrinsics.areEqual(this.parkName, mARedemptionInfo.parkName) && Intrinsics.areEqual(this.facilityId, mARedemptionInfo.facilityId) && Intrinsics.areEqual(this.facilityType, mARedemptionInfo.facilityType) && Intrinsics.areEqual(this.startTime, mARedemptionInfo.startTime) && Intrinsics.areEqual(this.endTime, mARedemptionInfo.endTime) && Intrinsics.areEqual(this.experienceImgUrl, mARedemptionInfo.experienceImgUrl) && Intrinsics.areEqual(this.arrivalDisplayText, mARedemptionInfo.arrivalDisplayText) && Intrinsics.areEqual(this.guests, mARedemptionInfo.guests);
    }

    @NotNull
    public final String getArrivalDisplayText() {
        return this.arrivalDisplayText;
    }

    @Nullable
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final RedemptionEntitlementType getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    public final String getExperienceImgUrl() {
        return this.experienceImgUrl;
    }

    @NotNull
    public final TextWithAccessibility getExperienceName() {
        return this.experienceName;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    public final List<MARedemptionGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.entitlementType.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode()) * 31;
        LocalTime localTime = this.startTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        return ((((((iHashCode2 + (localTime2 != null ? localTime2.hashCode() : 0)) * 31) + this.experienceImgUrl.hashCode()) * 31) + this.arrivalDisplayText.hashCode()) * 31) + this.guests.hashCode();
    }

    @NotNull
    public String toString() {
        return "MARedemptionInfo(entitlementType=" + this.entitlementType + ", experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", experienceImgUrl=" + this.experienceImgUrl + ", arrivalDisplayText=" + this.arrivalDisplayText + ", guests=" + this.guests + ")";
    }
}
