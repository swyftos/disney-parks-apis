package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersHeaderDA;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R0\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u001aj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e8F¢\u0006\u0006\u001a\u0004\b!\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ordersGroup", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "orders", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "titleGroup", "<init>", "(ILjava/util/List;Ljava/lang/String;)V", "getViewType", "()I", WasabiAnalyticsHelper.KEY_ORDER_ID, "getMyOrderRecyclerModel", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "addMyOrderRecyclerModel", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "removeMyOrderRecyclerModel", "I", "getOrdersGroup", "Ljava/lang/String;", "getTitleGroup", "()Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "ordersHashMap", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getOrders", "()Ljava/util/Collection;", "getOrdersInSortedOrder", "ordersInSortedOrder", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrdersGroupByStatusRecyclerModel implements g {
    private final int ordersGroup;

    @NotNull
    private final HashMap<String, MyOrderRecyclerModel> ordersHashMap;

    @NotNull
    private final String titleGroup;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ascendingSortByStatus", "Ljava/util/Comparator;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;", "Lkotlin/Comparator;", "getAscendingSortByStatus", "()Ljava/util/Comparator;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int _get_ascendingSortByStatus_$lambda$0(MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel, MyOrdersGroupByStatusRecyclerModel myOrdersGroupByStatusRecyclerModel2) {
            return myOrdersGroupByStatusRecyclerModel.getOrdersGroup() - myOrdersGroupByStatusRecyclerModel2.getOrdersGroup();
        }

        @NotNull
        public final Comparator<MyOrdersGroupByStatusRecyclerModel> getAscendingSortByStatus() {
            return new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return MyOrdersGroupByStatusRecyclerModel.Companion._get_ascendingSortByStatus_$lambda$0((MyOrdersGroupByStatusRecyclerModel) obj, (MyOrdersGroupByStatusRecyclerModel) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    public MyOrdersGroupByStatusRecyclerModel(int i, @NotNull List<MyOrderRecyclerModel> list, @NotNull String str) {
        String id;
        Intrinsics.checkNotNullParameter(list, "orders");
        Intrinsics.checkNotNullParameter(str, "titleGroup");
        this.ordersGroup = i;
        this.titleGroup = str;
        this.ordersHashMap = new HashMap<>();
        if (CollectionUtils.isNullOrEmpty(list)) {
            return;
        }
        for (MyOrderRecyclerModel myOrderRecyclerModel : list) {
            OppOrder oppOrder = myOrderRecyclerModel.getOppOrder();
            if (oppOrder != null && (id = oppOrder.getId()) != null) {
                this.ordersHashMap.put(id, myOrderRecyclerModel);
            }
        }
    }

    public final void addMyOrderRecyclerModel(@NotNull MyOrderRecyclerModel recyclerModel) {
        String id;
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        OppOrder oppOrder = recyclerModel.getOppOrder();
        if (oppOrder == null || (id = oppOrder.getId()) == null) {
            return;
        }
        this.ordersHashMap.put(id, recyclerModel);
    }

    @Nullable
    public final MyOrderRecyclerModel getMyOrderRecyclerModel(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        return this.ordersHashMap.get(orderId);
    }

    @NotNull
    public final Collection<MyOrderRecyclerModel> getOrders() {
        Collection<MyOrderRecyclerModel> collectionValues = this.ordersHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    public final int getOrdersGroup() {
        return this.ordersGroup;
    }

    @NotNull
    public final Collection<MyOrderRecyclerModel> getOrdersInSortedOrder() {
        ArrayList arrayList = new ArrayList(this.ordersHashMap.values());
        Collections.sort(arrayList, MyOrderRecyclerModel.INSTANCE.getDescendingSortByDate());
        return arrayList;
    }

    @NotNull
    public final String getTitleGroup() {
        return this.titleGroup;
    }

    public int getViewType() {
        return MyOrdersHeaderDA.VIEW_TYPE;
    }

    public final void removeMyOrderRecyclerModel(@NotNull MyOrderRecyclerModel recyclerModel) {
        String id;
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        OppOrder oppOrder = recyclerModel.getOppOrder();
        if (oppOrder == null || (id = oppOrder.getId()) == null) {
            return;
        }
        this.ordersHashMap.remove(id);
    }
}
