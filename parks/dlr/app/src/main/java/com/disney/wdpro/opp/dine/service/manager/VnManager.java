package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiException;
import com.disney.wdpro.opp.dine.data.services.order.TimeoutException;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.PlaceOrderInfoWrapper;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNVenueWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface VnManager {

    public static class CancelOrderEvent extends ErrorResponseEvent<OppOrder> {
    }

    public static class CartTotalEvent extends ErrorResponseEvent<Cart.Total> {
    }

    public static class CartUpsellEvent extends ErrorResponseEvent<MenuProduct> {
    }

    public static class FetchFacilitiesEvent extends t<List<Facility>> {
    }

    public static class FetchFacilityEvent extends ErrorResponseEvent<Facility> {
    }

    public static class FetchOrderEvent extends ErrorResponseEvent<OppOrder> {
    }

    public static class FetchOrdersEvent extends ErrorResponseEvent<List<OppOrder>> {
    }

    public static class FetchVenuesEvent extends ErrorResponseEvent<List<VNVenueWrapper>> {
    }

    public interface InitializationCallback {
        void onError(int i);

        void onSuccess();
    }

    public static class OrderEvent extends ErrorResponseEvent<OppOrder> {
        public boolean isServerError() {
            return getThrowable() instanceof OrderPlatformApiException;
        }

        public boolean isTimeout() {
            return getThrowable() instanceof TimeoutException;
        }
    }

    public static class OrderStatusToPreparingEvent extends ErrorResponseEvent<OppOrder> {
    }

    public static class SetVenueEvent extends t {
    }

    boolean addListener(VnWebSocketListener vnWebSocketListener);

    @UIEvent
    CancelOrderEvent cancelOrder(String str);

    @UIEvent
    CartTotalEvent fetchCartTotal(Facility facility, Cart cart);

    @UIEvent
    CartUpsellEvent fetchCartUpsell(Facility facility, Cart cart, boolean z);

    @UIEvent
    FetchFacilitiesEvent fetchFacilities();

    @UIEvent
    FetchFacilityEvent fetchFacilityById(String str);

    @UIEvent
    FetchOrderEvent fetchOrder(String str);

    @UIEvent
    FetchOrdersEvent fetchOrders();

    List<OppOrder> fetchOrdersSync();

    FetchOrdersEvent fetchOrdersSynchronously();

    @UIEvent
    FetchVenuesEvent fetchVenues();

    int getOrderListStatus();

    void initPlatform(String str, InitializationCallback initializationCallback);

    boolean isInitialized();

    void onUserLogout();

    void pauseVNPlatform();

    @UIEvent
    OrderEvent placeOrder(Facility facility, Cart cart, PlaceOrderInfoWrapper placeOrderInfoWrapper);

    void removeListener(VnWebSocketListener vnWebSocketListener);

    void resumeVNPlatform();

    @UIEvent
    SetVenueEvent setCurrentVenue(VNVenueWrapper vNVenueWrapper);

    @UIEvent
    OrderStatusToPreparingEvent updateOrderStatusToPreparing(OppOrder oppOrder);
}
