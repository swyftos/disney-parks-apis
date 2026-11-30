package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProduct;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp.d;
import mp.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/MyOrdersScreenAnalyticsManager;", "", "Lmp/w;", "myOrdersScreenAnalytics", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "timeFormatter", "<init>", "(Lmp/w;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "", "Lkp/d;", "buildAnalyticsProductList", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)Ljava/util/List;", MooPath.PATH_PLACE_ORDER, "Lmp/w$a;", "getTileForOrderStateAction", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)Lmp/w$a;", "", "totalVisibleOrders", "activeOrders", "", "activeOrdersLocations", "", "trackStateMyOrders", "(IILjava/util/List;)V", "trackActionOrderFood", "()V", "trackActionOrderTile", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "trackActionImHere", "Lmp/w;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyOrdersScreenAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyOrdersScreenAnalyticsManager.kt\ncom/disney/wdpro/opp/dine/analytics/MyOrdersScreenAnalyticsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1563#2:129\n1634#2,3:130\n*S KotlinDebug\n*F\n+ 1 MyOrdersScreenAnalyticsManager.kt\ncom/disney/wdpro/opp/dine/analytics/MyOrdersScreenAnalyticsManager\n*L\n80#1:129\n80#1:130,3\n*E\n"})
public final class MyOrdersScreenAnalyticsManager {
    public static final int $stable = 8;

    @NotNull
    private final w myOrdersScreenAnalytics;

    @NotNull
    private final OppTimeFormatter timeFormatter;

    @Inject
    public MyOrdersScreenAnalyticsManager(@NotNull w wVar, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(wVar, "myOrdersScreenAnalytics");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "timeFormatter");
        this.myOrdersScreenAnalytics = wVar;
        this.timeFormatter = oppTimeFormatter;
    }

    private final List<d> buildAnalyticsProductList(OppOrder oppOrder) {
        String str;
        boolean zIsAlcohol;
        int i;
        String str2;
        int i2;
        Iterable orderProductList = oppOrder.getOrderProductList();
        if (orderProductList == null) {
            orderProductList = CollectionsKt.emptyList();
        }
        Iterable<OrderProduct> iterable = orderProductList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (OrderProduct orderProduct : iterable) {
            if (orderProduct != null) {
                String id = orderProduct.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String menuProductId = orderProduct.getMenuProductId();
                Intrinsics.checkNotNullExpressionValue(menuProductId, "getMenuProductId(...)");
                int quantity = orderProduct.getQuantity();
                int productBasePrice = orderProduct.getProductBasePrice();
                zIsAlcohol = orderProduct.isAlcohol();
                str = id;
                i2 = productBasePrice;
                i = quantity;
                str2 = menuProductId;
            } else {
                str = "";
                zIsAlcohol = false;
                i = 0;
                str2 = str;
                i2 = 0;
            }
            arrayList.add(new d(str, str2, i, new com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.d(i2), Boolean.valueOf(zIsAlcohol), d.a.Regular));
        }
        return arrayList;
    }

    private final w.a getTileForOrderStateAction(OppOrder order) {
        w.a aVar;
        switch (order.getOrderState()) {
            case 1:
            case 2:
            case 3:
                OppOrderArrivalWindow oppOrderArrivalWindow = order.getOppOrderArrivalWindow();
                if (oppOrderArrivalWindow != null) {
                    OrderArrivalWindowModel orderArrivalWindowModelBuildArrivalWindowModel = OppOrderUtils.buildArrivalWindowModel(oppOrderArrivalWindow, this.timeFormatter);
                    if (orderArrivalWindowModelBuildArrivalWindowModel.isExpired()) {
                        aVar = w.a.Expired;
                    } else {
                        aVar = orderArrivalWindowModelBuildArrivalWindowModel.isInactive() ? w.a.Inactive : w.a.Other;
                    }
                    if (aVar != null) {
                        return aVar;
                    }
                }
                return w.a.Upcoming;
            case 4:
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
            default:
                return w.a.Past;
            case OppOrderState.CANCELLED /* 6 */:
                return w.a.Cancelled;
            case OppOrderState.REFUNDED /* 7 */:
            case 8:
            case OppOrderState.REFUND_FAILED /* 9 */:
                return w.a.Refunded;
        }
    }

    public final void trackActionImHere(@Nullable OppOrder oppOrder) {
        if (oppOrder == null) {
            return;
        }
        w wVar = this.myOrdersScreenAnalytics;
        String standName = oppOrder.getStandName();
        Intrinsics.checkNotNullExpressionValue(standName, "getStandName(...)");
        String orderNumber = OppOrderUtils.getOrderNumber(oppOrder);
        Intrinsics.checkNotNullExpressionValue(orderNumber, "getOrderNumber(...)");
        wVar.g(new w.b(standName, orderNumber, buildAnalyticsProductList(oppOrder)));
    }

    public final void trackActionOrderFood() {
        this.myOrdersScreenAnalytics.f();
    }

    public final void trackActionOrderTile(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        this.myOrdersScreenAnalytics.j(new w.d(getTileForOrderStateAction(oppOrder), (String) null, 2, (DefaultConstructorMarker) null));
    }

    public final void trackStateMyOrders(int totalVisibleOrders, int activeOrders, @NotNull List<String> activeOrdersLocations) {
        Intrinsics.checkNotNullParameter(activeOrdersLocations, "activeOrdersLocations");
        this.myOrdersScreenAnalytics.h(new w.c(activeOrdersLocations, totalVisibleOrders, activeOrders));
    }
}
