package com.disney.wdpro.opp.dine.mvvm.cart.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/ProductModifier;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "product", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getProduct", "()Ljava/lang/String;", "getName", "getPrice", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPriceInDollars", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getPriceInCents", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/ProductModifier;", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductModifier {
    public static final int $stable = 0;

    @NotNull
    private final String name;

    @Nullable
    private final Integer price;

    @NotNull
    private final String product;

    public ProductModifier(@NotNull String str, @NotNull String str2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, "product");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.product = str;
        this.name = str2;
        this.price = num;
    }

    public static /* synthetic */ ProductModifier copy$default(ProductModifier productModifier, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productModifier.product;
        }
        if ((i & 2) != 0) {
            str2 = productModifier.name;
        }
        if ((i & 4) != 0) {
            num = productModifier.price;
        }
        return productModifier.copy(str, str2, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPrice() {
        return this.price;
    }

    @NotNull
    public final ProductModifier copy(@NotNull String product, @NotNull String name, @Nullable Integer price) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ProductModifier(product, name, price);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductModifier)) {
            return false;
        }
        ProductModifier productModifier = (ProductModifier) other;
        return Intrinsics.areEqual(this.product, productModifier.product) && Intrinsics.areEqual(this.name, productModifier.name) && Intrinsics.areEqual(this.price, productModifier.price);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Integer getPrice() {
        return this.price;
    }

    public final int getPriceInCents() {
        Integer num = this.price;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final double getPriceInDollars() {
        Integer num = this.price;
        if (num != null) {
            return ((double) num.intValue()) / 100.0d;
        }
        return 0.0d;
    }

    @NotNull
    public final String getProduct() {
        return this.product;
    }

    public int hashCode() {
        int iHashCode = ((this.product.hashCode() * 31) + this.name.hashCode()) * 31;
        Integer num = this.price;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductModifier(product=" + this.product + ", name=" + this.name + ", price=" + this.price + ")";
    }

    public /* synthetic */ ProductModifier(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, str2, num);
    }
}
