package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bHÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\"JÔ\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\u000b2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\n\u0010\"R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0016\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b,\u0010\u001bR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\"\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u0017\u0010\"\"\u0004\b.\u0010/¨\u0006F"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", "", "accommodationId", "", SelfEncodeViewModel.ENCODE_STATUS, "", "facilityId", "guestReferences", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestReference;", "isContainsDinePlan", "", "packageDescription", "packagePlanType", "period", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationPeriod;", "profiles", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "profilesInfos", "resortCode", "resortRoomTypeDescription", "roomNumber", "roomTypeCode", "isDmeAccommodation", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationPeriod;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAccommodationId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatus", "()Ljava/lang/String;", "getFacilityId", "getGuestReferences", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPackageDescription", "getPackagePlanType", "getPeriod", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationPeriod;", "getProfiles", "getProfilesInfos", "getResortCode", "getResortRoomTypeDescription", "getRoomNumber", "getRoomTypeCode", "setDmeAccommodation", "(Ljava/lang/Boolean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationPeriod;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Accommodation {
    public static final int $stable = 8;

    @Nullable
    private final Long accommodationId;

    @Nullable
    private final Long facilityId;

    @Nullable
    private final List<GuestReference> guestReferences;

    @SerializedName("containsDinePlan")
    @Nullable
    private final Boolean isContainsDinePlan;

    @SerializedName("dmeAccommodation")
    @Nullable
    private Boolean isDmeAccommodation;

    @Nullable
    private final String packageDescription;

    @Nullable
    private final String packagePlanType;

    @Nullable
    private final AccommodationPeriod period;

    @Nullable
    private final List<AccommodationProfile> profiles;

    @SerializedName("profileInfos")
    @Nullable
    private final List<AccommodationProfile> profilesInfos;

    @Nullable
    private final String resortCode;

    @Nullable
    private final String resortRoomTypeDescription;

    @Nullable
    private final Long roomNumber;

    @Nullable
    private final String roomTypeCode;

    @Nullable
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public Accommodation(@Nullable Long l, @Nullable String str, @Nullable Long l2, @Nullable List<? extends GuestReference> list, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable AccommodationPeriod accommodationPeriod, @Nullable List<? extends AccommodationProfile> list2, @Nullable List<? extends AccommodationProfile> list3, @Nullable String str4, @Nullable String str5, @Nullable Long l3, @Nullable String str6, @Nullable Boolean bool2) {
        this.accommodationId = l;
        this.status = str;
        this.facilityId = l2;
        this.guestReferences = list;
        this.isContainsDinePlan = bool;
        this.packageDescription = str2;
        this.packagePlanType = str3;
        this.period = accommodationPeriod;
        this.profiles = list2;
        this.profilesInfos = list3;
        this.resortCode = str4;
        this.resortRoomTypeDescription = str5;
        this.roomNumber = l3;
        this.roomTypeCode = str6;
        this.isDmeAccommodation = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Accommodation copy$default(Accommodation accommodation, Long l, String str, Long l2, List list, Boolean bool, String str2, String str3, AccommodationPeriod accommodationPeriod, List list2, List list3, String str4, String str5, Long l3, String str6, Boolean bool2, int i, Object obj) {
        if (obj == null) {
            return accommodation.copy((i & 1) != 0 ? accommodation.getAccommodationId() : l, (i & 2) != 0 ? accommodation.getStatus() : str, (i & 4) != 0 ? accommodation.getFacilityId() : l2, (i & 8) != 0 ? accommodation.getGuestReferences() : list, (i & 16) != 0 ? accommodation.getIsContainsDinePlan() : bool, (i & 32) != 0 ? accommodation.getPackageDescription() : str2, (i & 64) != 0 ? accommodation.getPackagePlanType() : str3, (i & Gestures.TYPE_LONG_PRESS) != 0 ? accommodation.getPeriod() : accommodationPeriod, (i & 256) != 0 ? accommodation.getProfiles() : list2, (i & 512) != 0 ? accommodation.getProfilesInfos() : list3, (i & 1024) != 0 ? accommodation.getResortCode() : str4, (i & 2048) != 0 ? accommodation.getResortRoomTypeDescription() : str5, (i & 4096) != 0 ? accommodation.getRoomNumber() : l3, (i & 8192) != 0 ? accommodation.getRoomTypeCode() : str6, (i & 16384) != 0 ? accommodation.getIsDmeAccommodation() : bool2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @Nullable
    public final Long component1() {
        return getAccommodationId();
    }

    @Nullable
    public final List<AccommodationProfile> component10() {
        return getProfilesInfos();
    }

    @Nullable
    public final String component11() {
        return getResortCode();
    }

    @Nullable
    public final String component12() {
        return getResortRoomTypeDescription();
    }

    @Nullable
    public final Long component13() {
        return getRoomNumber();
    }

    @Nullable
    public final String component14() {
        return getRoomTypeCode();
    }

    @Nullable
    public final Boolean component15() {
        return getIsDmeAccommodation();
    }

    @Nullable
    public final String component2() {
        return getStatus();
    }

    @Nullable
    public final Long component3() {
        return getFacilityId();
    }

    @Nullable
    public final List<GuestReference> component4() {
        return getGuestReferences();
    }

    @Nullable
    public final Boolean component5() {
        return getIsContainsDinePlan();
    }

    @Nullable
    public final String component6() {
        return getPackageDescription();
    }

    @Nullable
    public final String component7() {
        return getPackagePlanType();
    }

    @Nullable
    public final AccommodationPeriod component8() {
        return getPeriod();
    }

    @Nullable
    public final List<AccommodationProfile> component9() {
        return getProfiles();
    }

    @NotNull
    public final Accommodation copy(@Nullable Long accommodationId, @Nullable String status, @Nullable Long facilityId, @Nullable List<? extends GuestReference> guestReferences, @Nullable Boolean isContainsDinePlan, @Nullable String packageDescription, @Nullable String packagePlanType, @Nullable AccommodationPeriod period, @Nullable List<? extends AccommodationProfile> profiles, @Nullable List<? extends AccommodationProfile> profilesInfos, @Nullable String resortCode, @Nullable String resortRoomTypeDescription, @Nullable Long roomNumber, @Nullable String roomTypeCode, @Nullable Boolean isDmeAccommodation) {
        return new Accommodation(accommodationId, status, facilityId, guestReferences, isContainsDinePlan, packageDescription, packagePlanType, period, profiles, profilesInfos, resortCode, resortRoomTypeDescription, roomNumber, roomTypeCode, isDmeAccommodation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Accommodation)) {
            return false;
        }
        Accommodation accommodation = (Accommodation) other;
        return Intrinsics.areEqual(getAccommodationId(), accommodation.getAccommodationId()) && Intrinsics.areEqual(getStatus(), accommodation.getStatus()) && Intrinsics.areEqual(getFacilityId(), accommodation.getFacilityId()) && Intrinsics.areEqual(getGuestReferences(), accommodation.getGuestReferences()) && Intrinsics.areEqual(getIsContainsDinePlan(), accommodation.getIsContainsDinePlan()) && Intrinsics.areEqual(getPackageDescription(), accommodation.getPackageDescription()) && Intrinsics.areEqual(getPackagePlanType(), accommodation.getPackagePlanType()) && Intrinsics.areEqual(getPeriod(), accommodation.getPeriod()) && Intrinsics.areEqual(getProfiles(), accommodation.getProfiles()) && Intrinsics.areEqual(getProfilesInfos(), accommodation.getProfilesInfos()) && Intrinsics.areEqual(getResortCode(), accommodation.getResortCode()) && Intrinsics.areEqual(getResortRoomTypeDescription(), accommodation.getResortRoomTypeDescription()) && Intrinsics.areEqual(getRoomNumber(), accommodation.getRoomNumber()) && Intrinsics.areEqual(getRoomTypeCode(), accommodation.getRoomTypeCode()) && Intrinsics.areEqual(getIsDmeAccommodation(), accommodation.getIsDmeAccommodation());
    }

    @Nullable
    public Long getAccommodationId() {
        return this.accommodationId;
    }

    @Nullable
    public Long getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public List<GuestReference> getGuestReferences() {
        return this.guestReferences;
    }

    @Nullable
    public String getPackageDescription() {
        return this.packageDescription;
    }

    @Nullable
    public String getPackagePlanType() {
        return this.packagePlanType;
    }

    @Nullable
    public AccommodationPeriod getPeriod() {
        return this.period;
    }

    @Nullable
    public List<AccommodationProfile> getProfiles() {
        return this.profiles;
    }

    @Nullable
    public List<AccommodationProfile> getProfilesInfos() {
        return this.profilesInfos;
    }

    @Nullable
    public String getResortCode() {
        return this.resortCode;
    }

    @Nullable
    public String getResortRoomTypeDescription() {
        return this.resortRoomTypeDescription;
    }

    @Nullable
    public Long getRoomNumber() {
        return this.roomNumber;
    }

    @Nullable
    public String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    @Nullable
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((getAccommodationId() == null ? 0 : getAccommodationId().hashCode()) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getFacilityId() == null ? 0 : getFacilityId().hashCode())) * 31) + (getGuestReferences() == null ? 0 : getGuestReferences().hashCode())) * 31) + (getIsContainsDinePlan() == null ? 0 : getIsContainsDinePlan().hashCode())) * 31) + (getPackageDescription() == null ? 0 : getPackageDescription().hashCode())) * 31) + (getPackagePlanType() == null ? 0 : getPackagePlanType().hashCode())) * 31) + (getPeriod() == null ? 0 : getPeriod().hashCode())) * 31) + (getProfiles() == null ? 0 : getProfiles().hashCode())) * 31) + (getProfilesInfos() == null ? 0 : getProfilesInfos().hashCode())) * 31) + (getResortCode() == null ? 0 : getResortCode().hashCode())) * 31) + (getResortRoomTypeDescription() == null ? 0 : getResortRoomTypeDescription().hashCode())) * 31) + (getRoomNumber() == null ? 0 : getRoomNumber().hashCode())) * 31) + (getRoomTypeCode() == null ? 0 : getRoomTypeCode().hashCode())) * 31) + (getIsDmeAccommodation() != null ? getIsDmeAccommodation().hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isContainsDinePlan, reason: from getter */
    public Boolean getIsContainsDinePlan() {
        return this.isContainsDinePlan;
    }

    @Nullable
    /* JADX INFO: renamed from: isDmeAccommodation, reason: from getter */
    public Boolean getIsDmeAccommodation() {
        return this.isDmeAccommodation;
    }

    public void setDmeAccommodation(@Nullable Boolean bool) {
        this.isDmeAccommodation = bool;
    }

    @NotNull
    public String toString() {
        return "Accommodation(accommodationId=" + getAccommodationId() + ", status=" + getStatus() + ", facilityId=" + getFacilityId() + ", guestReferences=" + getGuestReferences() + ", isContainsDinePlan=" + getIsContainsDinePlan() + ", packageDescription=" + getPackageDescription() + ", packagePlanType=" + getPackagePlanType() + ", period=" + getPeriod() + ", profiles=" + getProfiles() + ", profilesInfos=" + getProfilesInfos() + ", resortCode=" + getResortCode() + ", resortRoomTypeDescription=" + getResortRoomTypeDescription() + ", roomNumber=" + getRoomNumber() + ", roomTypeCode=" + getRoomTypeCode() + ", isDmeAccommodation=" + getIsDmeAccommodation() + ")";
    }
}
