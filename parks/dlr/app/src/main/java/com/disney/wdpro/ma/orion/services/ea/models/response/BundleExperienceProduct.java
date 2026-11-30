package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJn\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "park", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct$Park;", "parkId", "experienceSelectionLimit", "", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct$Park;Ljava/lang/String;Ljava/lang/Integer;)V", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvailable", "getPark", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct$Park;", "getParkId", "getExperienceSelectionLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct$Park;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct;", "equals", "other", "hashCode", "toString", "Park", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BundleExperienceProduct {

    @Nullable
    private final Boolean available;

    @Nullable
    private final Integer experienceSelectionLimit;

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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/BundleExperienceProduct$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public BundleExperienceProduct(@Nullable Float f, @Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Park park, @Nullable String str3, @Nullable Integer num) {
        this.price = f;
        this.productId = str;
        this.productContentId = str2;
        this.requiresPayment = bool;
        this.available = bool2;
        this.park = park;
        this.parkId = str3;
        this.experienceSelectionLimit = num;
    }

    public static /* synthetic */ BundleExperienceProduct copy$default(BundleExperienceProduct bundleExperienceProduct, Float f, String str, String str2, Boolean bool, Boolean bool2, Park park, String str3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            f = bundleExperienceProduct.price;
        }
        if ((i & 2) != 0) {
            str = bundleExperienceProduct.productId;
        }
        if ((i & 4) != 0) {
            str2 = bundleExperienceProduct.productContentId;
        }
        if ((i & 8) != 0) {
            bool = bundleExperienceProduct.requiresPayment;
        }
        if ((i & 16) != 0) {
            bool2 = bundleExperienceProduct.available;
        }
        if ((i & 32) != 0) {
            park = bundleExperienceProduct.park;
        }
        if ((i & 64) != 0) {
            str3 = bundleExperienceProduct.parkId;
        }
        if ((i & 128) != 0) {
            num = bundleExperienceProduct.experienceSelectionLimit;
        }
        String str4 = str3;
        Integer num2 = num;
        Boolean bool3 = bool2;
        Park park2 = park;
        return bundleExperienceProduct.copy(f, str, str2, bool, bool3, park2, str4, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getPrice() {
        return this.price;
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
    public final Integer getExperienceSelectionLimit() {
        return this.experienceSelectionLimit;
    }

    @NotNull
    public final BundleExperienceProduct copy(@Nullable Float price, @Nullable String productId, @Nullable String productContentId, @Nullable Boolean requiresPayment, @Nullable Boolean available, @Nullable Park park, @Nullable String parkId, @Nullable Integer experienceSelectionLimit) {
        return new BundleExperienceProduct(price, productId, productContentId, requiresPayment, available, park, parkId, experienceSelectionLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleExperienceProduct)) {
            return false;
        }
        BundleExperienceProduct bundleExperienceProduct = (BundleExperienceProduct) other;
        return Intrinsics.areEqual(this.price, bundleExperienceProduct.price) && Intrinsics.areEqual(this.productId, bundleExperienceProduct.productId) && Intrinsics.areEqual(this.productContentId, bundleExperienceProduct.productContentId) && Intrinsics.areEqual(this.requiresPayment, bundleExperienceProduct.requiresPayment) && Intrinsics.areEqual(this.available, bundleExperienceProduct.available) && this.park == bundleExperienceProduct.park && Intrinsics.areEqual(this.parkId, bundleExperienceProduct.parkId) && Intrinsics.areEqual(this.experienceSelectionLimit, bundleExperienceProduct.experienceSelectionLimit);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final Integer getExperienceSelectionLimit() {
        return this.experienceSelectionLimit;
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
        Integer num = this.experienceSelectionLimit;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BundleExperienceProduct(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", park=" + this.park + ", parkId=" + this.parkId + ", experienceSelectionLimit=" + this.experienceSelectionLimit + ")";
    }
}
