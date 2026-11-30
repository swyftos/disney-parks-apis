package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderFoodPodExtKt;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.entity.ProcessMyOrdersResult;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerCopyModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrdersGroupByStatusRecyclerModel;
import com.disney.wdpro.opp.dine.util.KOppTimeUtilsKt;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrderList", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/entity/ProcessMyOrdersResult;", "processOrderList", "(Ljava/util/List;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/entity/ProcessMyOrdersResult;", "oppOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isFoodPodOrderForList", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)Z", "shouldHideStatusProgressBar", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "createMyOrderRecyclerCopyModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "orders", "invoke", "Ljava/util/Optional;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "mapOppOrderToRecyclerModel", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)Ljava/util/Optional;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProcessMyOrdersUseCaseImpl implements ProcessMyOrdersUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final x time;

    @Inject
    public ProcessMyOrdersUseCaseImpl(@NotNull OppTimeFormatter oppTimeFormatter, @NotNull x xVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.oppTimeFormatter = oppTimeFormatter;
        this.time = xVar;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final MyOrderRecyclerCopyModel createMyOrderRecyclerCopyModel() {
        return new MyOrderRecyclerCopyModel(this.copyProvider.getOrderListItemHeader(), this.copyProvider.getOrderListItemHeaderIcon(), this.copyProvider.getOrderListItemArriveBetween(), this.copyProvider.getOrderListItemArrivalExpired(), this.copyProvider.getOrderListItemImHereCta(), this.copyProvider.getOrderListItemViewMyOrderDetailsCta());
    }

    private final boolean isFoodPodOrderForList(OppOrder oppOrder) {
        return OppOrderFoodPodExtKt.isFoodPodOrder(oppOrder) || this.copyProvider.isFoodPodLocationDemoEnabled();
    }

    private final ProcessMyOrdersResult processOrderList(List<OppOrder> oppOrderList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (OppOrder oppOrder : oppOrderList) {
            String strE = y.e(oppOrder.getStandName());
            Optional<MyOrderRecyclerModel> optionalMapOppOrderToRecyclerModel = mapOppOrderToRecyclerModel(oppOrder);
            if (optionalMapOppOrderToRecyclerModel.isPresent()) {
                if (OppOrderUtils.getOrderGroupType(oppOrder.getOrderState()) == 0) {
                    MyOrderRecyclerModel myOrderRecyclerModel = optionalMapOppOrderToRecyclerModel.get();
                    Intrinsics.checkNotNullExpressionValue(myOrderRecyclerModel, "get(...)");
                    arrayList.add(myOrderRecyclerModel);
                    Intrinsics.checkNotNull(strE);
                    arrayList3.add(strE);
                } else {
                    MyOrderRecyclerModel myOrderRecyclerModel2 = optionalMapOppOrderToRecyclerModel.get();
                    Intrinsics.checkNotNullExpressionValue(myOrderRecyclerModel2, "get(...)");
                    arrayList2.add(myOrderRecyclerModel2);
                }
            }
        }
        return new ProcessMyOrdersResult(new MyOrdersGroupByStatusRecyclerModel(0, arrayList, this.copyProvider.getOrderListHeaderGroupUpcoming()), new MyOrdersGroupByStatusRecyclerModel(1, arrayList2, this.copyProvider.getOrderListHeaderGroupPast()), arrayList.size(), arrayList2.size(), arrayList3);
    }

    private final boolean shouldHideStatusProgressBar(OppOrder oppOrder) {
        return isFoodPodOrderForList(oppOrder);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCase
    @NotNull
    public ProcessMyOrdersResult invoke(@NotNull List<OppOrder> orders) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        return processOrderList(orders);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCase
    @NotNull
    public Optional<MyOrderRecyclerModel> mapOppOrderToRecyclerModel(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        if (!OppOrderUtils.isOrderNeedsToBeDisplayed(oppOrder)) {
            Optional<MyOrderRecyclerModel> optionalEmpty = Optional.empty();
            Intrinsics.checkNotNullExpressionValue(optionalEmpty, "empty(...)");
            return optionalEmpty;
        }
        MyOrderRecyclerModel.Builder status = new MyOrderRecyclerModel.Builder().setName(oppOrder.getStandName()).setLocationLandArea(oppOrder.getStandAncestorLocationLandArea()).setLocationParkResort(oppOrder.getStandAncestorLocationParkResort()).setStatus(oppOrder.getOrderState(), oppOrder.getPrimaryStatus(), oppOrder.getSecondaryStatus());
        Date dateCreated = oppOrder.getDateCreated();
        Intrinsics.checkNotNullExpressionValue(dateCreated, "getDateCreated(...)");
        Optional<MyOrderRecyclerModel> optionalOf = Optional.of(status.setDate(dateCreated).setFormattedDate(KOppTimeUtilsKt.getOrderRecyclerDateFormat(this.time).format(oppOrder.getDateCreated())).setOppOrder(oppOrder).setArrivalWindowTimeBrickModel(OppOrderUtils.buildArrivalWindowModel(oppOrder.getOppOrderArrivalWindow(), this.oppTimeFormatter)).setCopyModel(createMyOrderRecyclerCopyModel()).setHideStatusProgressBar(shouldHideStatusProgressBar(oppOrder)).build());
        Intrinsics.checkNotNullExpressionValue(optionalOf, "of(...)");
        return optionalOf;
    }
}
