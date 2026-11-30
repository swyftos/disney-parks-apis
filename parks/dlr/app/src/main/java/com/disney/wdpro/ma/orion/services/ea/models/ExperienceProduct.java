package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001-BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceProduct;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "park", "Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceProduct$Park;", "parkId", "facilityId", "facilityType", "<init>", "(FLjava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/ma/orion/services/ea/models/ExperienceProduct$Park;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrice", "()F", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Z", "getAvailable", "getPark", "()Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceProduct$Park;", "getParkId", "getFacilityId", "getFacilityType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Park", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceProduct {
    private final boolean available;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityType;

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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceProduct$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ExperienceProduct(float f, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull Park park, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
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
    }

    public static /* synthetic */ ExperienceProduct copy$default(ExperienceProduct experienceProduct, float f, String str, String str2, boolean z, boolean z2, Park park, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            f = experienceProduct.price;
        }
        if ((i & 2) != 0) {
            str = experienceProduct.productId;
        }
        if ((i & 4) != 0) {
            str2 = experienceProduct.productContentId;
        }
        if ((i & 8) != 0) {
            z = experienceProduct.requiresPayment;
        }
        if ((i & 16) != 0) {
            z2 = experienceProduct.available;
        }
        if ((i & 32) != 0) {
            park = experienceProduct.park;
        }
        if ((i & 64) != 0) {
            str3 = experienceProduct.parkId;
        }
        if ((i & 128) != 0) {
            str4 = experienceProduct.facilityId;
        }
        if ((i & 256) != 0) {
            str5 = experienceProduct.facilityType;
        }
        String str6 = str4;
        String str7 = str5;
        Park park2 = park;
        String str8 = str3;
        boolean z3 = z2;
        String str9 = str2;
        return experienceProduct.copy(f, str, str9, z, z3, park2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPrice() {
        return this.price;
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
    public final ExperienceProduct copy(float price, @NotNull String productId, @NotNull String productContentId, boolean requiresPayment, boolean available, @NotNull Park park, @NotNull String parkId, @NotNull String facilityId, @NotNull String facilityType) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        return new ExperienceProduct(price, productId, productContentId, requiresPayment, available, park, parkId, facilityId, facilityType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceProduct)) {
            return false;
        }
        ExperienceProduct experienceProduct = (ExperienceProduct) other;
        return Float.compare(this.price, experienceProduct.price) == 0 && Intrinsics.areEqual(this.productId, experienceProduct.productId) && Intrinsics.areEqual(this.productContentId, experienceProduct.productContentId) && this.requiresPayment == experienceProduct.requiresPayment && this.available == experienceProduct.available && this.park == experienceProduct.park && Intrinsics.areEqual(this.parkId, experienceProduct.parkId) && Intrinsics.areEqual(this.facilityId, experienceProduct.facilityId) && Intrinsics.areEqual(this.facilityType, experienceProduct.facilityType);
    }

    public final boolean getAvailable() {
        return this.available;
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
        return (((((((((((((((Float.hashCode(this.price) * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31) + Boolean.hashCode(this.requiresPayment)) * 31) + Boolean.hashCode(this.available)) * 31) + this.park.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperienceProduct(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", park=" + this.park + ", parkId=" + this.parkId + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ")";
    }
}
