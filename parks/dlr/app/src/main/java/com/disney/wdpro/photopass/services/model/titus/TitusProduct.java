package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusProduct;", "", "productId", "", "productCode", "contentId", "price", "", "pricePerGuest", "complimentary", "", "suspended", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFZZLjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductCode", "getContentId", "getPrice", "()F", "getPricePerGuest", "getComplimentary", "()Z", "getSuspended", "getCurrency", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusProduct {
    private final boolean complimentary;

    @NotNull
    private final String contentId;

    @NotNull
    private final String currency;
    private final float price;
    private final float pricePerGuest;

    @NotNull
    private final String productCode;

    @NotNull
    private final String productId;
    private final boolean suspended;

    public TitusProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, float f, float f2, boolean z, boolean z2, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productCode");
        Intrinsics.checkNotNullParameter(str3, "contentId");
        Intrinsics.checkNotNullParameter(str4, "currency");
        this.productId = str;
        this.productCode = str2;
        this.contentId = str3;
        this.price = f;
        this.pricePerGuest = f2;
        this.complimentary = z;
        this.suspended = z2;
        this.currency = str4;
    }

    public static /* synthetic */ TitusProduct copy$default(TitusProduct titusProduct, String str, String str2, String str3, float f, float f2, boolean z, boolean z2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusProduct.productId;
        }
        if ((i & 2) != 0) {
            str2 = titusProduct.productCode;
        }
        if ((i & 4) != 0) {
            str3 = titusProduct.contentId;
        }
        if ((i & 8) != 0) {
            f = titusProduct.price;
        }
        if ((i & 16) != 0) {
            f2 = titusProduct.pricePerGuest;
        }
        if ((i & 32) != 0) {
            z = titusProduct.complimentary;
        }
        if ((i & 64) != 0) {
            z2 = titusProduct.suspended;
        }
        if ((i & 128) != 0) {
            str4 = titusProduct.currency;
        }
        boolean z3 = z2;
        String str5 = str4;
        float f3 = f2;
        boolean z4 = z;
        return titusProduct.copy(str, str2, str3, f, f3, z4, z3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPricePerGuest() {
        return this.pricePerGuest;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getComplimentary() {
        return this.complimentary;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final TitusProduct copy(@NotNull String productId, @NotNull String productCode, @NotNull String contentId, float price, float pricePerGuest, boolean complimentary, boolean suspended, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new TitusProduct(productId, productCode, contentId, price, pricePerGuest, complimentary, suspended, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusProduct)) {
            return false;
        }
        TitusProduct titusProduct = (TitusProduct) other;
        return Intrinsics.areEqual(this.productId, titusProduct.productId) && Intrinsics.areEqual(this.productCode, titusProduct.productCode) && Intrinsics.areEqual(this.contentId, titusProduct.contentId) && Float.compare(this.price, titusProduct.price) == 0 && Float.compare(this.pricePerGuest, titusProduct.pricePerGuest) == 0 && this.complimentary == titusProduct.complimentary && this.suspended == titusProduct.suspended && Intrinsics.areEqual(this.currency, titusProduct.currency);
    }

    public final boolean getComplimentary() {
        return this.complimentary;
    }

    @NotNull
    public final String getContentId() {
        return this.contentId;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final float getPrice() {
        return this.price;
    }

    public final float getPricePerGuest() {
        return this.pricePerGuest;
    }

    @NotNull
    public final String getProductCode() {
        return this.productCode;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getSuspended() {
        return this.suspended;
    }

    public int hashCode() {
        return (((((((((((((this.productId.hashCode() * 31) + this.productCode.hashCode()) * 31) + this.contentId.hashCode()) * 31) + Float.hashCode(this.price)) * 31) + Float.hashCode(this.pricePerGuest)) * 31) + Boolean.hashCode(this.complimentary)) * 31) + Boolean.hashCode(this.suspended)) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusProduct(productId=" + this.productId + ", productCode=" + this.productCode + ", contentId=" + this.contentId + ", price=" + this.price + ", pricePerGuest=" + this.pricePerGuest + ", complimentary=" + this.complimentary + ", suspended=" + this.suspended + ", currency=" + this.currency + ")";
    }
}
