package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.analytics.ext.AnalyticsExtKt;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kp.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", OppStringUtils.EMPTY_STRING, "Lkp/d;", "getAnalyticsProductList", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;)Ljava/util/List;", OppStringUtils.EMPTY_STRING, "getRestaurantName", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;)Ljava/lang/String;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CartExtKt {
    @NotNull
    public static final List<d> getAnalyticsProductList(@NotNull Cart cart) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(cart, "<this>");
        Collection cartEntryList = cart.getCartEntryList();
        if (cartEntryList == null || (listEmptyList = CollectionsKt.toList(cartEntryList)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return AnalyticsExtKt.toAnalyticsProductList(listEmptyList);
    }

    @NotNull
    public static final String getRestaurantName(@NotNull Cart cart) {
        Intrinsics.checkNotNullParameter(cart, "<this>");
        Facility facility = cart.getFacility();
        String name = facility != null ? facility.getName() : null;
        return name == null ? OppStringUtils.EMPTY_STRING : name;
    }
}
