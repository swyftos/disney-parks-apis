package com.disney.wdpro.commercecheckout.ui.model.saleschat;

import com.disney.wdpro.dine.util.DineCrashHelper;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/CartInformation;", "", "numItems", "", "products", "", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Product;", "total", "Ljava/math/BigDecimal;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "currency", "<init>", "(ILjava/util/List;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;)V", "getNumItems", "()I", "getProducts", "()Ljava/util/List;", "getTotal", "()Ljava/math/BigDecimal;", "getType", "()Ljava/lang/String;", "getCurrency", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CartInformation {

    @NotNull
    private final String currency;
    private final int numItems;

    @NotNull
    private final List<Product> products;

    @NotNull
    private final BigDecimal total;

    @NotNull
    private final String type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CartInformation(int i, @NotNull List<Product> list, @NotNull BigDecimal bigDecimal) {
        this(i, list, bigDecimal, null, null, 24, null);
        Intrinsics.checkNotNullParameter(list, "products");
        Intrinsics.checkNotNullParameter(bigDecimal, "total");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartInformation copy$default(CartInformation cartInformation, int i, List list, BigDecimal bigDecimal, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cartInformation.numItems;
        }
        if ((i2 & 2) != 0) {
            list = cartInformation.products;
        }
        if ((i2 & 4) != 0) {
            bigDecimal = cartInformation.total;
        }
        if ((i2 & 8) != 0) {
            str = cartInformation.type;
        }
        if ((i2 & 16) != 0) {
            str2 = cartInformation.currency;
        }
        String str3 = str2;
        BigDecimal bigDecimal2 = bigDecimal;
        return cartInformation.copy(i, list, bigDecimal2, str, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumItems() {
        return this.numItems;
    }

    @NotNull
    public final List<Product> component2() {
        return this.products;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BigDecimal getTotal() {
        return this.total;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final CartInformation copy(int numItems, @NotNull List<Product> products, @NotNull BigDecimal total, @NotNull String type, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new CartInformation(numItems, products, total, type, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartInformation)) {
            return false;
        }
        CartInformation cartInformation = (CartInformation) other;
        return this.numItems == cartInformation.numItems && Intrinsics.areEqual(this.products, cartInformation.products) && Intrinsics.areEqual(this.total, cartInformation.total) && Intrinsics.areEqual(this.type, cartInformation.type) && Intrinsics.areEqual(this.currency, cartInformation.currency);
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final int getNumItems() {
        return this.numItems;
    }

    @NotNull
    public final List<Product> getProducts() {
        return this.products;
    }

    @NotNull
    public final BigDecimal getTotal() {
        return this.total;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.numItems) * 31) + this.products.hashCode()) * 31) + this.total.hashCode()) * 31) + this.type.hashCode()) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "CartInformation(numItems=" + this.numItems + ", products=" + this.products + ", total=" + this.total + ", type=" + this.type + ", currency=" + this.currency + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CartInformation(int i, @NotNull List<Product> list, @NotNull BigDecimal bigDecimal, @NotNull String str) {
        this(i, list, bigDecimal, str, null, 16, null);
        Intrinsics.checkNotNullParameter(list, "products");
        Intrinsics.checkNotNullParameter(bigDecimal, "total");
        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
    }

    @JvmOverloads
    public CartInformation(int i, @NotNull List<Product> list, @NotNull BigDecimal bigDecimal, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "products");
        Intrinsics.checkNotNullParameter(bigDecimal, "total");
        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(str2, "currency");
        this.numItems = i;
        this.products = list;
        this.total = bigDecimal;
        this.type = str;
        this.currency = str2;
    }

    public /* synthetic */ CartInformation(int i, List list, BigDecimal bigDecimal, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, bigDecimal, (i2 & 8) != 0 ? "cart" : str, (i2 & 16) != 0 ? "USD" : str2);
    }
}
