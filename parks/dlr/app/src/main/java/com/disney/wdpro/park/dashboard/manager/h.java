package com.disney.wdpro.park.dashboard.manager;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/dashboard/manager/h;", "", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrderArrivalWindow;", "arrivalWindow", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "a", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrderArrivalWindow;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    public static final int $stable = 0;

    @Inject
    public h() {
    }

    @NotNull
    public final OrderArrivalWindowModel a(@NotNull OppOrderArrivalWindow arrivalWindow, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(arrivalWindow, "arrivalWindow");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        OrderArrivalWindowModel orderArrivalWindowModelBuildArrivalWindowModel = OppOrderUtils.buildArrivalWindowModel(arrivalWindow, oppTimeFormatter);
        Intrinsics.checkNotNullExpressionValue(orderArrivalWindowModelBuildArrivalWindowModel, "buildArrivalWindowModel(...)");
        return orderArrivalWindowModelBuildArrivalWindowModel;
    }
}
