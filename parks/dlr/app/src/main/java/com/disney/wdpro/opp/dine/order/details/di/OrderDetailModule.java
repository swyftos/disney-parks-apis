package com.disney.wdpro.opp.dine.order.details.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorderImpl;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter;
import com.disney.wdpro.opp.dine.order.details.OrderDetailPresenterImpl;
import javax.inject.Named;
import jp.c;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class OrderDetailModule {
    public static final String ORDER_DETAIL_VN_EVENT_RECORDER = "ORDER_DETAIL_VN_EVENT_RECORDER";

    public MobileOrderOrderDetailEventRecorder provideMobileOrderOrderDetailEventRecorder(MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl) {
        return mobileOrderOrderDetailEventRecorderImpl;
    }

    @Named(ORDER_DETAIL_VN_EVENT_RECORDER)
    public MobileOrderVnEventRecorder provideMobileOrderOrderVnEventRecorder(MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return mobileOrderVnEventRecorderImpl;
    }

    OrderDetailPresenter provideOrderDetailPresenter(OrderDetailPresenterImpl orderDetailPresenterImpl) {
        return orderDetailPresenterImpl;
    }

    public c provideParkContextService(ParkContextServiceImpl parkContextServiceImpl) {
        return parkContextServiceImpl;
    }
}
