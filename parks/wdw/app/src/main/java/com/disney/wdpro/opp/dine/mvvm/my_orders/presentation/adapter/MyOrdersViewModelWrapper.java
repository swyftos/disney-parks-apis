package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrdersGroupByStatusRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.NewOrderButtonRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderListEmptyRecyclerModel;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "emptyRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;", "newOrderButtonRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;)V", "getEmptyRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderListEmptyRecyclerModel;", "getNewOrderButtonRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", "myOrdersGroupHashMap", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrdersGroupByStatusRecyclerModel;", "Lkotlin/collections/HashMap;", "addMyOrdersGroupByStatusRecyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "recyclerModel", "groups", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getGroups", "()Ljava/util/Collection;", "getMyOrdersGroupByStatusRecyclerModel", "groupType", "isEmpty", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrdersViewModelWrapper {
    public static final int $stable = 8;

    @NotNull
    private final OrderListEmptyRecyclerModel emptyRecyclerModel;

    @NotNull
    private final HashMap<Integer, MyOrdersGroupByStatusRecyclerModel> myOrdersGroupHashMap;

    @NotNull
    private final NewOrderButtonRecyclerModel newOrderButtonRecyclerModel;

    public MyOrdersViewModelWrapper(@NotNull OrderListEmptyRecyclerModel orderListEmptyRecyclerModel, @NotNull NewOrderButtonRecyclerModel newOrderButtonRecyclerModel) {
        Intrinsics.checkNotNullParameter(orderListEmptyRecyclerModel, "emptyRecyclerModel");
        Intrinsics.checkNotNullParameter(newOrderButtonRecyclerModel, "newOrderButtonRecyclerModel");
        this.emptyRecyclerModel = orderListEmptyRecyclerModel;
        this.newOrderButtonRecyclerModel = newOrderButtonRecyclerModel;
        this.myOrdersGroupHashMap = new LinkedHashMap();
    }

    public final void addMyOrdersGroupByStatusRecyclerModel(@NotNull MyOrdersGroupByStatusRecyclerModel recyclerModel) {
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        this.myOrdersGroupHashMap.put(Integer.valueOf(recyclerModel.getOrdersGroup()), recyclerModel);
    }

    @NotNull
    public final OrderListEmptyRecyclerModel getEmptyRecyclerModel() {
        return this.emptyRecyclerModel;
    }

    @NotNull
    public final Collection<MyOrdersGroupByStatusRecyclerModel> getGroups() {
        Collection<MyOrdersGroupByStatusRecyclerModel> collectionValues = this.myOrdersGroupHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Nullable
    public final MyOrdersGroupByStatusRecyclerModel getMyOrdersGroupByStatusRecyclerModel(int groupType) {
        return this.myOrdersGroupHashMap.get(Integer.valueOf(groupType));
    }

    @NotNull
    public final NewOrderButtonRecyclerModel getNewOrderButtonRecyclerModel() {
        return this.newOrderButtonRecyclerModel;
    }

    public final boolean isEmpty() {
        return this.myOrdersGroupHashMap.isEmpty();
    }
}
