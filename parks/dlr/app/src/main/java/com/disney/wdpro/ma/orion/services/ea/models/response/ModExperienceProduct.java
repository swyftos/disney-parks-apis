package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001@B\u0099\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¼\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u000f\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001b¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "park", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct$Park;", "parkId", "facilityId", "facilityType", "isMustDo", "nextAvailableTime", "guestsBooked", "", "bookedStartTime", "bookedEndTime", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct$Park;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvailable", "getPark", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct$Park;", "getParkId", "getFacilityId", "getFacilityType", "getNextAvailableTime", "getGuestsBooked", "()Ljava/util/List;", "getBookedStartTime", "getBookedEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct$Park;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct;", "equals", "other", "hashCode", "", "toString", "Park", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModExperienceProduct {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String bookedEndTime;

    @Nullable
    private final String bookedStartTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String facilityType;

    @Nullable
    private final List<String> guestsBooked;

    @Nullable
    private final Boolean isMustDo;

    @Nullable
    private final String nextAvailableTime;

    @Nullable
    private final Park park;

    @Nullable
    private final String parkId;

    @Nullable
    private final Float price;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    @Nullable
    private final Boolean requiresPayment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModExperienceProduct$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Park {
        MAGIC_KINGDOM,
        EPCOT,
        HOLLYWOOD_STUDIOS,
        ANIMAL_KINGDOM,
        DISNEYLAND,
        CALIFORNIA_ADVENTURE_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Park> getEntries() {
            return $ENTRIES;
        }
    }

    public ModExperienceProduct(@Nullable Float f, @Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Park park, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool3, @Nullable String str6, @Nullable List<String> list, @Nullable String str7, @Nullable String str8) {
        this.price = f;
        this.productId = str;
        this.productContentId = str2;
        this.requiresPayment = bool;
        this.available = bool2;
        this.park = park;
        this.parkId = str3;
        this.facilityId = str4;
        this.facilityType = str5;
        this.isMustDo = bool3;
        this.nextAvailableTime = str6;
        this.guestsBooked = list;
        this.bookedStartTime = str7;
        this.bookedEndTime = str8;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final List<String> component12() {
        return this.guestsBooked;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBookedStartTime() {
        return this.bookedStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBookedEndTime() {
        return this.bookedEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Park getPark() {
        return this.park;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    public final ModExperienceProduct copy(@Nullable Float price, @Nullable String productId, @Nullable String productContentId, @Nullable Boolean requiresPayment, @Nullable Boolean available, @Nullable Park park, @Nullable String parkId, @Nullable String facilityId, @Nullable String facilityType, @Nullable Boolean isMustDo, @Nullable String nextAvailableTime, @Nullable List<String> guestsBooked, @Nullable String bookedStartTime, @Nullable String bookedEndTime) {
        return new ModExperienceProduct(price, productId, productContentId, requiresPayment, available, park, parkId, facilityId, facilityType, isMustDo, nextAvailableTime, guestsBooked, bookedStartTime, bookedEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModExperienceProduct)) {
            return false;
        }
        ModExperienceProduct modExperienceProduct = (ModExperienceProduct) other;
        return Intrinsics.areEqual(this.price, modExperienceProduct.price) && Intrinsics.areEqual(this.productId, modExperienceProduct.productId) && Intrinsics.areEqual(this.productContentId, modExperienceProduct.productContentId) && Intrinsics.areEqual(this.requiresPayment, modExperienceProduct.requiresPayment) && Intrinsics.areEqual(this.available, modExperienceProduct.available) && this.park == modExperienceProduct.park && Intrinsics.areEqual(this.parkId, modExperienceProduct.parkId) && Intrinsics.areEqual(this.facilityId, modExperienceProduct.facilityId) && Intrinsics.areEqual(this.facilityType, modExperienceProduct.facilityType) && Intrinsics.areEqual(this.isMustDo, modExperienceProduct.isMustDo) && Intrinsics.areEqual(this.nextAvailableTime, modExperienceProduct.nextAvailableTime) && Intrinsics.areEqual(this.guestsBooked, modExperienceProduct.guestsBooked) && Intrinsics.areEqual(this.bookedStartTime, modExperienceProduct.bookedStartTime) && Intrinsics.areEqual(this.bookedEndTime, modExperienceProduct.bookedEndTime);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getBookedEndTime() {
        return this.bookedEndTime;
    }

    @Nullable
    public final String getBookedStartTime() {
        return this.bookedStartTime;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    public final List<String> getGuestsBooked() {
        return this.guestsBooked;
    }

    @Nullable
    public final String getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    public final Park getPark() {
        return this.park;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final Float getPrice() {
        return this.price;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final Boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    public int hashCode() {
        Float f = this.price;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productContentId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.requiresPayment;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.available;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Park park = this.park;
        int iHashCode6 = (iHashCode5 + (park == null ? 0 : park.hashCode())) * 31;
        String str3 = this.parkId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facilityId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.facilityType;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool3 = this.isMustDo;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str6 = this.nextAvailableTime;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.guestsBooked;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.bookedStartTime;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bookedEndTime;
        return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
    }

    @Nullable
    public final Boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "ModExperienceProduct(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", park=" + this.park + ", parkId=" + this.parkId + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", isMustDo=" + this.isMustDo + ", nextAvailableTime=" + this.nextAvailableTime + ", guestsBooked=" + this.guestsBooked + ", bookedStartTime=" + this.bookedStartTime + ", bookedEndTime=" + this.bookedEndTime + ")";
    }
}
