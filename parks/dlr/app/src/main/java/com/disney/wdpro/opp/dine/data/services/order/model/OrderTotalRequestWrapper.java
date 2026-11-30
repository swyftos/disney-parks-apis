package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalRequestPromo;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b)\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0091\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010!R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017¨\u0006<"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.URL_PARAM_SWID, "", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "orderTotalRequestPromo", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo;", ServicesConstants.APP_SESSION_ID, ServicesConstants.GUEST_META_DATA, "Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;", ServicesConstants.DINING_PLAN_ONLY, "", "paymentTypesList", "", ServicesConstants.PRODUCT_TYPE, ServicesConstants.PAYMENT_METHODS_COVER_FULL_BALANCE, ServicesConstants.OFFER_ID, "emailVerified", "lastModified", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;ZLjava/util/List;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "setSwid", "(Ljava/lang/String;)V", "getCart", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "getOrderTotalRequestPromo", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalRequestPromo;", "getAppSessionId", "getGuestMetadata", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;", "()Z", "getPaymentTypesList", "()Ljava/util/List;", "getProductType", "getPaymentMethodsCoverFullBalance", "getOfferId", "getEmailVerified", "getLastModified", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderTotalRequestWrapper implements OppSerializable {
    public static final int $stable = 8;

    @Nullable
    private final String appSessionId;

    @Nullable
    private final Cart cart;
    private final boolean emailVerified;

    @Nullable
    private final GuestMetadata guestMetadata;
    private final boolean isDiningPlanOnly;

    @NotNull
    private final String lastModified;

    @NotNull
    private final String offerId;

    @Nullable
    private final OrderTotalRequestPromo orderTotalRequestPromo;
    private final boolean paymentMethodsCoverFullBalance;

    @Nullable
    private final List<String> paymentTypesList;

    @NotNull
    private final String productType;

    @NotNull
    private String swid;

    public OrderTotalRequestWrapper(@NotNull String str, @Nullable Cart cart, @Nullable OrderTotalRequestPromo orderTotalRequestPromo, @Nullable String str2, @Nullable GuestMetadata guestMetadata, boolean z, @Nullable List<String> list, @NotNull String str3, boolean z2, @NotNull String str4, boolean z3, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.URL_PARAM_SWID);
        Intrinsics.checkNotNullParameter(str3, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(str4, ServicesConstants.OFFER_ID);
        Intrinsics.checkNotNullParameter(str5, "lastModified");
        this.swid = str;
        this.cart = cart;
        this.orderTotalRequestPromo = orderTotalRequestPromo;
        this.appSessionId = str2;
        this.guestMetadata = guestMetadata;
        this.isDiningPlanOnly = z;
        this.paymentTypesList = list;
        this.productType = str3;
        this.paymentMethodsCoverFullBalance = z2;
        this.offerId = str4;
        this.emailVerified = z3;
        this.lastModified = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderTotalRequestWrapper copy$default(OrderTotalRequestWrapper orderTotalRequestWrapper, String str, Cart cart, OrderTotalRequestPromo orderTotalRequestPromo, String str2, GuestMetadata guestMetadata, boolean z, List list, String str3, boolean z2, String str4, boolean z3, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderTotalRequestWrapper.swid;
        }
        if ((i & 2) != 0) {
            cart = orderTotalRequestWrapper.cart;
        }
        if ((i & 4) != 0) {
            orderTotalRequestPromo = orderTotalRequestWrapper.orderTotalRequestPromo;
        }
        if ((i & 8) != 0) {
            str2 = orderTotalRequestWrapper.appSessionId;
        }
        if ((i & 16) != 0) {
            guestMetadata = orderTotalRequestWrapper.guestMetadata;
        }
        if ((i & 32) != 0) {
            z = orderTotalRequestWrapper.isDiningPlanOnly;
        }
        if ((i & 64) != 0) {
            list = orderTotalRequestWrapper.paymentTypesList;
        }
        if ((i & 128) != 0) {
            str3 = orderTotalRequestWrapper.productType;
        }
        if ((i & 256) != 0) {
            z2 = orderTotalRequestWrapper.paymentMethodsCoverFullBalance;
        }
        if ((i & 512) != 0) {
            str4 = orderTotalRequestWrapper.offerId;
        }
        if ((i & 1024) != 0) {
            z3 = orderTotalRequestWrapper.emailVerified;
        }
        if ((i & 2048) != 0) {
            str5 = orderTotalRequestWrapper.lastModified;
        }
        boolean z4 = z3;
        String str6 = str5;
        boolean z5 = z2;
        String str7 = str4;
        List list2 = list;
        String str8 = str3;
        GuestMetadata guestMetadata2 = guestMetadata;
        boolean z6 = z;
        return orderTotalRequestWrapper.copy(str, cart, orderTotalRequestPromo, str2, guestMetadata2, z6, list2, str8, z5, str7, z4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getEmailVerified() {
        return this.emailVerified;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLastModified() {
        return this.lastModified;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Cart getCart() {
        return this.cart;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrderTotalRequestPromo getOrderTotalRequestPromo() {
        return this.orderTotalRequestPromo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GuestMetadata getGuestMetadata() {
        return this.guestMetadata;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDiningPlanOnly() {
        return this.isDiningPlanOnly;
    }

    @Nullable
    public final List<String> component7() {
        return this.paymentTypesList;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPaymentMethodsCoverFullBalance() {
        return this.paymentMethodsCoverFullBalance;
    }

    @NotNull
    public final OrderTotalRequestWrapper copy(@NotNull String swid, @Nullable Cart cart, @Nullable OrderTotalRequestPromo orderTotalRequestPromo, @Nullable String appSessionId, @Nullable GuestMetadata guestMetadata, boolean isDiningPlanOnly, @Nullable List<String> paymentTypesList, @NotNull String productType, boolean paymentMethodsCoverFullBalance, @NotNull String offerId, boolean emailVerified, @NotNull String lastModified) {
        Intrinsics.checkNotNullParameter(swid, ServicesConstants.URL_PARAM_SWID);
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(offerId, ServicesConstants.OFFER_ID);
        Intrinsics.checkNotNullParameter(lastModified, "lastModified");
        return new OrderTotalRequestWrapper(swid, cart, orderTotalRequestPromo, appSessionId, guestMetadata, isDiningPlanOnly, paymentTypesList, productType, paymentMethodsCoverFullBalance, offerId, emailVerified, lastModified);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTotalRequestWrapper)) {
            return false;
        }
        OrderTotalRequestWrapper orderTotalRequestWrapper = (OrderTotalRequestWrapper) other;
        return Intrinsics.areEqual(this.swid, orderTotalRequestWrapper.swid) && Intrinsics.areEqual(this.cart, orderTotalRequestWrapper.cart) && Intrinsics.areEqual(this.orderTotalRequestPromo, orderTotalRequestWrapper.orderTotalRequestPromo) && Intrinsics.areEqual(this.appSessionId, orderTotalRequestWrapper.appSessionId) && Intrinsics.areEqual(this.guestMetadata, orderTotalRequestWrapper.guestMetadata) && this.isDiningPlanOnly == orderTotalRequestWrapper.isDiningPlanOnly && Intrinsics.areEqual(this.paymentTypesList, orderTotalRequestWrapper.paymentTypesList) && Intrinsics.areEqual(this.productType, orderTotalRequestWrapper.productType) && this.paymentMethodsCoverFullBalance == orderTotalRequestWrapper.paymentMethodsCoverFullBalance && Intrinsics.areEqual(this.offerId, orderTotalRequestWrapper.offerId) && this.emailVerified == orderTotalRequestWrapper.emailVerified && Intrinsics.areEqual(this.lastModified, orderTotalRequestWrapper.lastModified);
    }

    @Nullable
    public final String getAppSessionId() {
        return this.appSessionId;
    }

    @Nullable
    public final Cart getCart() {
        return this.cart;
    }

    public final boolean getEmailVerified() {
        return this.emailVerified;
    }

    @Nullable
    public final GuestMetadata getGuestMetadata() {
        return this.guestMetadata;
    }

    @NotNull
    public final String getLastModified() {
        return this.lastModified;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final OrderTotalRequestPromo getOrderTotalRequestPromo() {
        return this.orderTotalRequestPromo;
    }

    public final boolean getPaymentMethodsCoverFullBalance() {
        return this.paymentMethodsCoverFullBalance;
    }

    @Nullable
    public final List<String> getPaymentTypesList() {
        return this.paymentTypesList;
    }

    @NotNull
    public final String getProductType() {
        return this.productType;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        int iHashCode = this.swid.hashCode() * 31;
        Cart cart = this.cart;
        int iHashCode2 = (iHashCode + (cart == null ? 0 : cart.hashCode())) * 31;
        OrderTotalRequestPromo orderTotalRequestPromo = this.orderTotalRequestPromo;
        int iHashCode3 = (iHashCode2 + (orderTotalRequestPromo == null ? 0 : orderTotalRequestPromo.hashCode())) * 31;
        String str = this.appSessionId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        GuestMetadata guestMetadata = this.guestMetadata;
        int iHashCode5 = (((iHashCode4 + (guestMetadata == null ? 0 : guestMetadata.hashCode())) * 31) + Boolean.hashCode(this.isDiningPlanOnly)) * 31;
        List<String> list = this.paymentTypesList;
        return ((((((((((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + this.productType.hashCode()) * 31) + Boolean.hashCode(this.paymentMethodsCoverFullBalance)) * 31) + this.offerId.hashCode()) * 31) + Boolean.hashCode(this.emailVerified)) * 31) + this.lastModified.hashCode();
    }

    public final boolean isDiningPlanOnly() {
        return this.isDiningPlanOnly;
    }

    public final void setSwid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    @NotNull
    public String toString() {
        return "OrderTotalRequestWrapper(swid=" + this.swid + ", cart=" + this.cart + ", orderTotalRequestPromo=" + this.orderTotalRequestPromo + ", appSessionId=" + this.appSessionId + ", guestMetadata=" + this.guestMetadata + ", isDiningPlanOnly=" + this.isDiningPlanOnly + ", paymentTypesList=" + this.paymentTypesList + ", productType=" + this.productType + ", paymentMethodsCoverFullBalance=" + this.paymentMethodsCoverFullBalance + ", offerId=" + this.offerId + ", emailVerified=" + this.emailVerified + ", lastModified=" + this.lastModified + ")";
    }

    public /* synthetic */ OrderTotalRequestWrapper(String str, Cart cart, OrderTotalRequestPromo orderTotalRequestPromo, String str2, GuestMetadata guestMetadata, boolean z, List list, String str3, boolean z2, String str4, boolean z3, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : cart, (i & 4) != 0 ? null : orderTotalRequestPromo, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : guestMetadata, z, (i & 64) != 0 ? null : list, (i & 128) != 0 ? "" : str3, (i & 256) != 0 ? false : z2, str4, z3, str5);
    }
}
