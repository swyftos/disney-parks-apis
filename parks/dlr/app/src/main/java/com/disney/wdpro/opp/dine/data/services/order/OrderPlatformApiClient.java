package com.disney.wdpro.opp.dine.data.services.order;

import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.PlaceOrderInfoWrapper;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNVenueWrapper;
import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface OrderPlatformApiClient {
    p<OppOrder> cancelOrder(String str);

    p<Cart.Total> fetchCartTotal(Facility facility, Cart cart);

    p<List<Facility>> fetchFacilities();

    p<Facility> fetchFacilityAndMenu(String str, String str2, String str3, String str4);

    p<Facility> fetchFacilityById(String str);

    p<OppOrder> fetchOrder(String str);

    p<List<OppOrder>> fetchOrders();

    p<List<OppOrder>> fetchOrdersForUser(String str);

    p<MenuProduct> fetchUpsellItem(Facility facility, Cart cart, boolean z);

    p<List<VNVenueWrapper>> fetchVenues();

    p<OppOrder> placeOrder(Facility facility, Cart cart, PlaceOrderInfoWrapper placeOrderInfoWrapper);

    void setCurrentVenue(VNVenueWrapper vNVenueWrapper);

    p<OppOrder> updateOrderStatusToPreparing(OppOrder oppOrder);
}
