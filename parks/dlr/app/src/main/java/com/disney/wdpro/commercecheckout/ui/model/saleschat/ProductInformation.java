package com.disney.wdpro.commercecheckout.ui.model.saleschat;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dash.dao.f0;
import hy.c;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/ProductInformation;", "", c.CATEGORY, "", f0.NAME_PROPERTY, AnalyticsContextData.KEY_PRICE, "Ljava/math/BigDecimal;", "sku", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getName", "getPrice", "()Ljava/math/BigDecimal;", "getSku", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductInformation {

    @NotNull
    private final String category;

    @NotNull
    private final String name;

    @NotNull
    private final BigDecimal price;

    @NotNull
    private final String sku;

    public ProductInformation(@NotNull String str, @NotNull String str2, @NotNull BigDecimal bigDecimal, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, c.CATEGORY);
        Intrinsics.checkNotNullParameter(str2, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(bigDecimal, AnalyticsContextData.KEY_PRICE);
        Intrinsics.checkNotNullParameter(str3, "sku");
        this.category = str;
        this.name = str2;
        this.price = bigDecimal;
        this.sku = str3;
    }

    public static /* synthetic */ ProductInformation copy$default(ProductInformation productInformation, String str, String str2, BigDecimal bigDecimal, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productInformation.category;
        }
        if ((i & 2) != 0) {
            str2 = productInformation.name;
        }
        if ((i & 4) != 0) {
            bigDecimal = productInformation.price;
        }
        if ((i & 8) != 0) {
            str3 = productInformation.sku;
        }
        return productInformation.copy(str, str2, bigDecimal, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final ProductInformation copy(@NotNull String category, @NotNull String name, @NotNull BigDecimal price, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(category, c.CATEGORY);
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        Intrinsics.checkNotNullParameter(sku, "sku");
        return new ProductInformation(category, name, price, sku);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInformation)) {
            return false;
        }
        ProductInformation productInformation = (ProductInformation) other;
        return Intrinsics.areEqual(this.category, productInformation.category) && Intrinsics.areEqual(this.name, productInformation.name) && Intrinsics.areEqual(this.price, productInformation.price) && Intrinsics.areEqual(this.sku, productInformation.sku);
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final BigDecimal getPrice() {
        return this.price;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        return (((((this.category.hashCode() * 31) + this.name.hashCode()) * 31) + this.price.hashCode()) * 31) + this.sku.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductInformation(category=" + this.category + ", name=" + this.name + ", price=" + this.price + ", sku=" + this.sku + ")";
    }
}
