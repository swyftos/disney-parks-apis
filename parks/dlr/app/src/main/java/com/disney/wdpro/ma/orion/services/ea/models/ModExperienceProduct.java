package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001=B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J£\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00108\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001a¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ModExperienceProduct;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "park", "Lcom/disney/wdpro/ma/orion/services/ea/models/ModExperienceProduct$Park;", "parkId", "facilityId", "facilityType", "isMustDo", "nextAvailableTime", "guestsBooked", "", "bookedStartTime", "bookedEndTime", "<init>", "(FLjava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/ma/orion/services/ea/models/ModExperienceProduct$Park;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPrice", "()F", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Z", "getAvailable", "getPark", "()Lcom/disney/wdpro/ma/orion/services/ea/models/ModExperienceProduct$Park;", "getParkId", "getFacilityId", "getFacilityType", "getNextAvailableTime", "getGuestsBooked", "()Ljava/util/List;", "getBookedStartTime", "getBookedEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "Park", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModExperienceProduct {
    private final boolean available;

    @Nullable
    private final String bookedEndTime;

    @Nullable
    private final String bookedStartTime;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityType;

    @Nullable
    private final List<String> guestsBooked;
    private final boolean isMustDo;

    @Nullable
    private final String nextAvailableTime;

    @NotNull
    private final Park park;

    @NotNull
    private final String parkId;
    private final float price;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productId;
    private final boolean requiresPayment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ModExperienceProduct$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ModExperienceProduct(float f, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull Park park, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z3, @Nullable String str6, @Nullable List<String> list, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(str3, "parkId");
        Intrinsics.checkNotNullParameter(str4, "facilityId");
        Intrinsics.checkNotNullParameter(str5, "facilityType");
        this.price = f;
        this.productId = str;
        this.productContentId = str2;
        this.requiresPayment = z;
        this.available = z2;
        this.park = park;
        this.parkId = str3;
        this.facilityId = str4;
        this.facilityType = str5;
        this.isMustDo = z3;
        this.nextAvailableTime = str6;
        this.guestsBooked = list;
        this.bookedStartTime = str7;
        this.bookedEndTime = str8;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsMustDo() {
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

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Park getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    public final ModExperienceProduct copy(float price, @NotNull String productId, @NotNull String productContentId, boolean requiresPayment, boolean available, @NotNull Park park, @NotNull String parkId, @NotNull String facilityId, @NotNull String facilityType, boolean isMustDo, @Nullable String nextAvailableTime, @Nullable List<String> guestsBooked, @Nullable String bookedStartTime, @Nullable String bookedEndTime) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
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
        return Float.compare(this.price, modExperienceProduct.price) == 0 && Intrinsics.areEqual(this.productId, modExperienceProduct.productId) && Intrinsics.areEqual(this.productContentId, modExperienceProduct.productContentId) && this.requiresPayment == modExperienceProduct.requiresPayment && this.available == modExperienceProduct.available && this.park == modExperienceProduct.park && Intrinsics.areEqual(this.parkId, modExperienceProduct.parkId) && Intrinsics.areEqual(this.facilityId, modExperienceProduct.facilityId) && Intrinsics.areEqual(this.facilityType, modExperienceProduct.facilityType) && this.isMustDo == modExperienceProduct.isMustDo && Intrinsics.areEqual(this.nextAvailableTime, modExperienceProduct.nextAvailableTime) && Intrinsics.areEqual(this.guestsBooked, modExperienceProduct.guestsBooked) && Intrinsics.areEqual(this.bookedStartTime, modExperienceProduct.bookedStartTime) && Intrinsics.areEqual(this.bookedEndTime, modExperienceProduct.bookedEndTime);
    }

    public final boolean getAvailable() {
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

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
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

    @NotNull
    public final Park getPark() {
        return this.park;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public final float getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Float.hashCode(this.price) * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31) + Boolean.hashCode(this.requiresPayment)) * 31) + Boolean.hashCode(this.available)) * 31) + this.park.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode()) * 31) + Boolean.hashCode(this.isMustDo)) * 31;
        String str = this.nextAvailableTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.guestsBooked;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.bookedStartTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookedEndTime;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "ModExperienceProduct(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", park=" + this.park + ", parkId=" + this.parkId + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", isMustDo=" + this.isMustDo + ", nextAvailableTime=" + this.nextAvailableTime + ", guestsBooked=" + this.guestsBooked + ", bookedStartTime=" + this.bookedStartTime + ", bookedEndTime=" + this.bookedEndTime + ")";
    }
}
