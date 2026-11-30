package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000eHÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct;", "", "price", "", "productId", "", "productContentId", "requiresPayment", "", "available", "park", "Lcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct$Park;", "parkId", "experienceSelectionLimit", "", "<init>", "(FLjava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct$Park;Ljava/lang/String;I)V", "getPrice", "()F", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getRequiresPayment", "()Z", "getAvailable", "getPark", "()Lcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct$Park;", "getParkId", "getExperienceSelectionLimit", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "Park", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BundleExperienceProduct {
    private final boolean available;
    private final int experienceSelectionLimit;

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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/BundleExperienceProduct$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public BundleExperienceProduct(float f, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull Park park, @NotNull String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(str3, "parkId");
        this.price = f;
        this.productId = str;
        this.productContentId = str2;
        this.requiresPayment = z;
        this.available = z2;
        this.park = park;
        this.parkId = str3;
        this.experienceSelectionLimit = i;
    }

    public static /* synthetic */ BundleExperienceProduct copy$default(BundleExperienceProduct bundleExperienceProduct, float f, String str, String str2, boolean z, boolean z2, Park park, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = bundleExperienceProduct.price;
        }
        if ((i2 & 2) != 0) {
            str = bundleExperienceProduct.productId;
        }
        if ((i2 & 4) != 0) {
            str2 = bundleExperienceProduct.productContentId;
        }
        if ((i2 & 8) != 0) {
            z = bundleExperienceProduct.requiresPayment;
        }
        if ((i2 & 16) != 0) {
            z2 = bundleExperienceProduct.available;
        }
        if ((i2 & 32) != 0) {
            park = bundleExperienceProduct.park;
        }
        if ((i2 & 64) != 0) {
            str3 = bundleExperienceProduct.parkId;
        }
        if ((i2 & 128) != 0) {
            i = bundleExperienceProduct.experienceSelectionLimit;
        }
        String str4 = str3;
        int i3 = i;
        boolean z3 = z2;
        Park park2 = park;
        return bundleExperienceProduct.copy(f, str, str2, z, z3, park2, str4, i3);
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

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getExperienceSelectionLimit() {
        return this.experienceSelectionLimit;
    }

    @NotNull
    public final BundleExperienceProduct copy(float price, @NotNull String productId, @NotNull String productContentId, boolean requiresPayment, boolean available, @NotNull Park park, @NotNull String parkId, int experienceSelectionLimit) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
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
        return Float.compare(this.price, bundleExperienceProduct.price) == 0 && Intrinsics.areEqual(this.productId, bundleExperienceProduct.productId) && Intrinsics.areEqual(this.productContentId, bundleExperienceProduct.productContentId) && this.requiresPayment == bundleExperienceProduct.requiresPayment && this.available == bundleExperienceProduct.available && this.park == bundleExperienceProduct.park && Intrinsics.areEqual(this.parkId, bundleExperienceProduct.parkId) && this.experienceSelectionLimit == bundleExperienceProduct.experienceSelectionLimit;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final int getExperienceSelectionLimit() {
        return this.experienceSelectionLimit;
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
        return (((((((((((((Float.hashCode(this.price) * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31) + Boolean.hashCode(this.requiresPayment)) * 31) + Boolean.hashCode(this.available)) * 31) + this.park.hashCode()) * 31) + this.parkId.hashCode()) * 31) + Integer.hashCode(this.experienceSelectionLimit);
    }

    @NotNull
    public String toString() {
        return "BundleExperienceProduct(price=" + this.price + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", requiresPayment=" + this.requiresPayment + ", available=" + this.available + ", park=" + this.park + ", parkId=" + this.parkId + ", experienceSelectionLimit=" + this.experienceSelectionLimit + ")";
    }
}
