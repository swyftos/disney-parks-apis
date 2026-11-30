package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import android.content.Context;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.google.common.base.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "<init>", "()V", "vh", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrdersCardAccessibilityDA implements com.disney.wdpro.commons.adapter.a<MyOrdersCardViewHolder, MyOrderRecyclerModel> {
    public static final int $stable = 0;

    /* JADX WARN: Code duplicated, block: B:46:0x010b  */
    public void onBindViewHolderAccessibility(@NotNull MyOrdersCardViewHolder vh, @NotNull MyOrderRecyclerModel recyclerModel) {
        String mainButtonCtaDisplayText;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        Context context = ((RecyclerView.g0) vh).itemView.getContext();
        OppOrder oppOrder = recyclerModel.getOppOrder();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.a(R.string.opp_dine_my_orders_card_mobile_title);
        if ((oppOrder != null ? Integer.valueOf(oppOrder.getOrderState()) : null) != null && !OppDineUtils.isUpcomingOrderState(oppOrder.getOrderState()) && !recyclerModel.getIsFromDashboard()) {
            dVar.m(recyclerModel.getDateWithFormat());
        }
        boolean z = true;
        if ((oppOrder != null ? oppOrder.getOppOrderArrivalWindow() : null) != null && oppOrder.getOrderState() == 1) {
            dVar.k(R.string.opp_dine_accessibility_arrive_prefix).m(oppOrder.getOppOrderArrivalWindow().getStartDateTime()).k(R.string.opp_dine_accessibility_and).m(oppOrder.getOppOrderArrivalWindow().getEndDateTime());
        }
        dVar.m(recyclerModel.getName()).m(recyclerModel.getLocationParkResort()).m(recyclerModel.getLocationLandArea());
        if (oppOrder == null || oppOrder.getOrderState() != 3) {
            dVar.m(recyclerModel.getPrimaryStatus());
            dVar.m(recyclerModel.getSecondaryStatus());
        } else {
            dVar.m(context.getString(R.string.opp_dine_accessibility_order_number_format, OppOrderUtils.getOrderNumber(oppOrder))).a(R.string.opp_dine_accessibility_ready_for_pickup).m(oppOrder.getSecondaryStatus());
        }
        if (recyclerModel.getShowMainButton()) {
            Button button = (Button) ((RecyclerView.g0) vh).itemView.findViewById(R.id.opp_dine_my_orders_card_main_button);
            OrderArrivalWindowModel arrivalWindowModel = recyclerModel.getArrivalWindowModel();
            int state = recyclerModel.getState();
            if (state == 2 && (mainButtonCtaDisplayText = recyclerModel.getMainButtonCtaDisplayText()) != null && mainButtonCtaDisplayText.length() != 0) {
                z = false;
            } else if (state != 2 && state != 3) {
                if (recyclerModel.hasArrivalWindow()) {
                    if (!(arrivalWindowModel != null ? arrivalWindowModel.isInactive() : false)) {
                        if (!(arrivalWindowModel != null ? arrivalWindowModel.isExpired() : false)) {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                button.setContentDescription(context.getString(R.string.opp_dine_order_view_order_details_text));
            } else {
                String mainButtonCtaDisplayText2 = recyclerModel.getMainButtonCtaDisplayText();
                if (!y.b(mainButtonCtaDisplayText2)) {
                    button.setContentDescription(mainButtonCtaDisplayText2);
                } else if (recyclerModel.getOppOrder() != null) {
                    String callToActionText = recyclerModel.getOppOrder().getCallToActionText();
                    Intrinsics.checkNotNullExpressionValue(callToActionText, "getCallToActionText(...)");
                    if (!y.b(callToActionText.toString())) {
                        button.setContentDescription(callToActionText);
                    }
                }
            }
        }
        dVar.a(R.string.opp_dine_accessibility_order_card_hint);
        vh.getCard().setContentDescription(dVar.toString());
    }
}
