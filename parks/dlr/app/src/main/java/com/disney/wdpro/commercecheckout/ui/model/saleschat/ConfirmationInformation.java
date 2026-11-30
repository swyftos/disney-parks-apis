package com.disney.wdpro.commercecheckout.ui.model.saleschat;

import com.disney.wdpro.dine.util.DineCrashHelper;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/ConfirmationInformation;", "", "cart", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Cart;", "orderId", "", "total", "Ljava/math/BigDecimal;", DineCrashHelper.DINE_RESERVATION_TYPE, "currency", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Cart;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;)V", "getCart", "()Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Cart;", "getOrderId", "()Ljava/lang/String;", "getTotal", "()Ljava/math/BigDecimal;", "getType", "getCurrency", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ConfirmationInformation {

    @NotNull
    private final Cart cart;

    @NotNull
    private final String currency;

    @NotNull
    private final String orderId;

    @NotNull
    private final BigDecimal total;

    @NotNull
    private final String type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmationInformation(@NotNull Cart cart, @NotNull String str, @NotNull BigDecimal bigDecimal) {
        this(cart, str, bigDecimal, null, null, 24, null);
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(bigDecimal, "total");
    }

    public static /* synthetic */ ConfirmationInformation copy$default(ConfirmationInformation confirmationInformation, Cart cart, String str, BigDecimal bigDecimal, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            cart = confirmationInformation.cart;
        }
        if ((i & 2) != 0) {
            str = confirmationInformation.orderId;
        }
        if ((i & 4) != 0) {
            bigDecimal = confirmationInformation.total;
        }
        if ((i & 8) != 0) {
            str2 = confirmationInformation.type;
        }
        if ((i & 16) != 0) {
            str3 = confirmationInformation.currency;
        }
        String str4 = str3;
        BigDecimal bigDecimal2 = bigDecimal;
        return confirmationInformation.copy(cart, str, bigDecimal2, str2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Cart getCart() {
        return this.cart;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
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
    public final ConfirmationInformation copy(@NotNull Cart cart, @NotNull String orderId, @NotNull BigDecimal total, @NotNull String type, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new ConfirmationInformation(cart, orderId, total, type, currency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmationInformation)) {
            return false;
        }
        ConfirmationInformation confirmationInformation = (ConfirmationInformation) other;
        return Intrinsics.areEqual(this.cart, confirmationInformation.cart) && Intrinsics.areEqual(this.orderId, confirmationInformation.orderId) && Intrinsics.areEqual(this.total, confirmationInformation.total) && Intrinsics.areEqual(this.type, confirmationInformation.type) && Intrinsics.areEqual(this.currency, confirmationInformation.currency);
    }

    @NotNull
    public final Cart getCart() {
        return this.cart;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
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
        return (((((((this.cart.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.total.hashCode()) * 31) + this.type.hashCode()) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConfirmationInformation(cart=" + this.cart + ", orderId=" + this.orderId + ", total=" + this.total + ", type=" + this.type + ", currency=" + this.currency + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmationInformation(@NotNull Cart cart, @NotNull String str, @NotNull BigDecimal bigDecimal, @NotNull String str2) {
        this(cart, str, bigDecimal, str2, null, 16, null);
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(bigDecimal, "total");
        Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_RESERVATION_TYPE);
    }

    @JvmOverloads
    public ConfirmationInformation(@NotNull Cart cart, @NotNull String str, @NotNull BigDecimal bigDecimal, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(bigDecimal, "total");
        Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_RESERVATION_TYPE);
        Intrinsics.checkNotNullParameter(str3, "currency");
        this.cart = cart;
        this.orderId = str;
        this.total = bigDecimal;
        this.type = str2;
        this.currency = str3;
    }

    public /* synthetic */ ConfirmationInformation(Cart cart, String str, BigDecimal bigDecimal, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cart, str, bigDecimal, (i & 8) != 0 ? "purchase" : str2, (i & 16) != 0 ? "USD" : str3);
    }
}
