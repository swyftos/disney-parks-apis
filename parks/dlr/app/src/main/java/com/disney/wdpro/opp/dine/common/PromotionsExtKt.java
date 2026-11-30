package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderPromotion;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalPromoDetails;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u0004\u0018\u00010\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0006\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DISCOUNT_REDEMPTION_METHOD", OppStringUtils.EMPTY_STRING, "isDiscount", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/OrderTotalPromoDetails;", "promoCodeOrName", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrderPromotion;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PromotionsExtKt {

    @NotNull
    private static final String DISCOUNT_REDEMPTION_METHOD = "auto";

    public static final boolean isDiscount(@Nullable OrderTotalPromoDetails orderTotalPromoDetails) {
        if (orderTotalPromoDetails != null) {
            return Intrinsics.areEqual(DISCOUNT_REDEMPTION_METHOD, orderTotalPromoDetails.getRedemptionMethod());
        }
        return false;
    }

    @NotNull
    public static final String promoCodeOrName(@Nullable OrderTotalPromoDetails orderTotalPromoDetails) {
        if (orderTotalPromoDetails == null) {
            return OppStringUtils.EMPTY_STRING;
        }
        String name = isDiscount(orderTotalPromoDetails) ? orderTotalPromoDetails.getName() : orderTotalPromoDetails.getPromoCode();
        return name == null ? OppStringUtils.EMPTY_STRING : name;
    }

    @NotNull
    public static final String promoCodeOrName(@Nullable PromoDetails promoDetails) {
        String name;
        if (promoDetails != null) {
            if (promoDetails.getPromoCode() != null && !Intrinsics.areEqual(promoDetails.getPromoCode(), "null")) {
                name = promoDetails.getPromoCode();
            } else {
                name = promoDetails.getName();
            }
            return name == null ? OppStringUtils.EMPTY_STRING : name;
        }
        return OppStringUtils.EMPTY_STRING;
    }

    @NotNull
    public static final String promoCodeOrName(@NotNull OppOrderPromotion oppOrderPromotion) {
        String promoCode;
        String str;
        Intrinsics.checkNotNullParameter(oppOrderPromotion, "<this>");
        if (Intrinsics.areEqual(oppOrderPromotion.getRedemptionMethod(), DISCOUNT_REDEMPTION_METHOD)) {
            promoCode = oppOrderPromotion.getName();
            str = "getName(...)";
        } else {
            promoCode = oppOrderPromotion.getPromoCode();
            str = "getPromoCode(...)";
        }
        Intrinsics.checkNotNullExpressionValue(promoCode, str);
        return promoCode;
    }
}
