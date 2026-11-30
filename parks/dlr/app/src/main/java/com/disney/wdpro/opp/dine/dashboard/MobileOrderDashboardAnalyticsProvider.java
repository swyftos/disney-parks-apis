package com.disney.wdpro.opp.dine.dashboard;

import com.disney.wdpro.analytics.m;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.disney.wdpro.support.recyclerview.d;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Singleton
public class MobileOrderDashboardAnalyticsProvider implements d<MyOrderRecyclerModel> {
    @Inject
    public MobileOrderDashboardAnalyticsProvider() {
    }

    public m getCardAnalyticsModel(MyOrderRecyclerModel myOrderRecyclerModel) {
        if (myOrderRecyclerModel == null) {
            return null;
        }
        String analyticsStatusOfOrder = OppOrderUtils.getAnalyticsStatusOfOrder(myOrderRecyclerModel);
        return new m.a("MobileOrderTap_" + analyticsStatusOfOrder).c("confirmation", myOrderRecyclerModel.getOrderId()).c("link.category", "Dashboard").c(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, myOrderRecyclerModel.getName()).c("&&products", myOrderRecyclerModel.getProductAnalyticsString()).c(OrionCommonAnalyticsConstants.KEY_STATUS, analyticsStatusOfOrder).d();
    }
}
