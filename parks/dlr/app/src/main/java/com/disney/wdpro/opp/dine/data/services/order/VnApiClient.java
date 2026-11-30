package com.disney.wdpro.opp.dine.data.services.order;

import com.disney.wdpro.opp.dine.data.services.order.mappers.VnCart2Mapper;
import com.disney.wdpro.opp.dine.data.services.order.mappers.VnMenuMapper;
import com.disney.wdpro.opp.dine.data.services.order.mappers.VnOrderMapper;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.PlaceOrderInfoWrapper;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNVenueWrapper;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.venuenext.SyncFMCallback;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodDebugLog;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.gson.Gson;
import com.venuenext.vndisneywrapper.FMDataFacade;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnfmdata.data.ProductGroup;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnfmdata.data.cart.Cart2;
import com.venuenext.vnfmdata.data.cart.Total;
import com.venuenext.vnfmdata.utils.Utils;
import com.venuenext.vnlocationservice.venues.Venue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class VnApiClient implements OrderPlatformApiClient {
    private final OppServicesCrashHelper crashHelper;
    private final Gson gson;

    @Inject
    public VnApiClient(Gson gson, OppServicesCrashHelper oppServicesCrashHelper) {
        this.gson = gson;
        this.crashHelper = oppServicesCrashHelper;
    }

    private Stand createStandWithFacilityId(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uuid", str);
            return Stand.fromJSON(jSONObject);
        } catch (JSONException unused) {
            return new Stand();
        }
    }

    private p<Cart2> createVnCartFromCart(Facility facility, Cart cart) {
        Menu vnMenuFromStand;
        Stand vnStand = facility.getVnStand();
        if (vnStand != null && (vnMenuFromStand = VnMenuMapper.getVnMenuFromStand(vnStand)) != null) {
            return p.e(VnCart2Mapper.fillVnCart(FMDataFacade.getInstance().createCart(cart.getOrderUuid(), vnStand, vnMenuFromStand), cart));
        }
        return p.a();
    }

    private Total getTotalFromCart2(Cart2 cart2) {
        SyncFMCallback syncFMCallback = new SyncFMCallback();
        FMDataFacade.getInstance().loadTotal(cart2, syncFMCallback.getFMCallback());
        return (Total) syncFMCallback.getResult();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<OppOrder> cancelOrder(String str) {
        SyncFMCallback syncFMCallback = new SyncFMCallback();
        Order order = FMDataFacade.getInstance().getOrder(str);
        if (order == null) {
            return p.a();
        }
        FMDataFacade.getInstance().cancelOrder(order, syncFMCallback.getFMCallback());
        Order order2 = (Order) syncFMCallback.getResult();
        return order2 == null ? p.a() : p.e(VnOrderMapper.mapVnOrderToOppOrder(order2, this.gson));
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<Cart.Total> fetchCartTotal(Facility facility, Cart cart) {
        Total totalFromCart2;
        p<Cart2> pVarCreateVnCartFromCart = createVnCartFromCart(facility, cart);
        if (pVarCreateVnCartFromCart.d() && (totalFromCart2 = getTotalFromCart2((Cart2) pVarCreateVnCartFromCart.c())) != null) {
            return p.e(VnCart2Mapper.mapVnTotalToCartTotal(totalFromCart2));
        }
        return p.a();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<List<Facility>> fetchFacilities() {
        SyncFMCallback syncFMCallback = new SyncFMCallback();
        FMDataFacade.getInstance().loadStands(syncFMCallback.getFMCallback());
        Stand.List list = (Stand.List) syncFMCallback.getResult();
        return (list == null || list.isEmpty()) ? p.a() : p.e(VnMenuMapper.mapVnStandListToFacilityList(list, this.gson, this.crashHelper));
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<Facility> fetchFacilityAndMenu(String str, String str2, String str3, String str4) {
        SyncFMCallback syncFMCallback = new SyncFMCallback();
        FMDataFacade.getInstance().loadStandMenus(str, str2, str3, str4, syncFMCallback.getFMCallback());
        Stand stand = (Stand) syncFMCallback.getResult();
        return stand == null ? p.a() : p.e(VnMenuMapper.mapVnStandToFacility(stand, this.gson, this.crashHelper));
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<Facility> fetchFacilityById(final String str) {
        p<List<Facility>> pVarFetchFacilities = fetchFacilities();
        return !pVarFetchFacilities.d() ? p.a() : e0.p((Iterable) pVarFetchFacilities.c()).o(new t<Facility>() { // from class: com.disney.wdpro.opp.dine.data.services.order.VnApiClient.1
            public boolean apply(Facility facility) {
                return facility != null && str.equals(facility.getId());
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<OppOrder> fetchOrder(String str) {
        Order order = FMDataFacade.getInstance().getOrder(str);
        if (order == null) {
            if (WasabiFoodPodDebugLog.isCancelTraceForOrder(str)) {
                WasabiFoodPodDebugLog.cancelTrace("cache.fetchOrder.miss", "orderId=" + str);
            }
            return p.a();
        }
        if (WasabiFoodPodDebugLog.isCancelTraceForOrder(str)) {
            WasabiFoodPodDebugLog.cancelTrace("cache.fetchOrder.hit", WasabiFoodPodDebugLog.vnOrderSnapshot(order.getOrderUuid(), Integer.valueOf(order.getOrderState()), order.getStateDescription(), order.getStateInstructions(), order.getDateUpdated()));
        }
        OppOrder oppOrderMapVnOrderToOppOrder = VnOrderMapper.mapVnOrderToOppOrder(order, this.gson);
        if (WasabiFoodPodDebugLog.isCancelTraceForOrder(str)) {
            WasabiFoodPodDebugLog.cancelTrace("cache.fetchOrder.mapped", oppOrderMapVnOrderToOppOrder, "");
        }
        return p.e(oppOrderMapVnOrderToOppOrder);
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<List<OppOrder>> fetchOrders() {
        return fetchOrdersForUser(null);
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<List<OppOrder>> fetchOrdersForUser(String str) {
        Order.List orders = FMDataFacade.getInstance().getOrders();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) orders)) {
            if (WasabiFoodPodDebugLog.isCancelTraceActive()) {
                WasabiFoodPodDebugLog.cancelTrace("cache.fetchOrders", "emptyList");
            }
            return p.e(Collections.EMPTY_LIST);
        }
        List<OppOrder> listMapOrderListToOppOrderList = VnOrderMapper.mapOrderListToOppOrderList(str, orders, this.gson);
        if (WasabiFoodPodDebugLog.isCancelTraceActive()) {
            for (OppOrder oppOrder : listMapOrderListToOppOrderList) {
                if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                    WasabiFoodPodDebugLog.cancelTrace("cache.fetchOrders", WasabiFoodPodDebugLog.orderSnapshot(oppOrder));
                    break;
                }
            }
        }
        return p.e(listMapOrderListToOppOrderList);
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<MenuProduct> fetchUpsellItem(Facility facility, Cart cart, boolean z) {
        String message;
        p<Cart2> pVarCreateVnCartFromCart = createVnCartFromCart(facility, cart);
        if (!pVarCreateVnCartFromCart.d()) {
            throw new IllegalStateException("Unable to fetch cart upsell, VN cart was not build. Failed to build request data.");
        }
        try {
            SyncFMCallback syncFMCallback = new SyncFMCallback();
            FMDataFacade.getInstance().loadRecommendations((Cart2) pVarCreateVnCartFromCart.c(), getListGuestAffiliations(facility), z, syncFMCallback.getFMCallback());
            Utils.Recommendations.Suggestion suggestion = (Utils.Recommendations.Suggestion) syncFMCallback.getResult();
            if (suggestion != null && !CollectionUtils.isNullOrEmpty(suggestion.getItems())) {
                Facility facility2 = cart.getFacility();
                if (facility2 == null) {
                    throw new IllegalStateException("Unable to fetch facility. Facitlity no presented in VN cart. Failed to build request data.");
                }
                Menu vnMenuFromStand = VnMenuMapper.getVnMenuFromStand(facility2.getVnStand());
                if (vnMenuFromStand == null) {
                    throw new IllegalStateException("Unable to fetch Menu. Menu no presented in facility. Failed to build request data.");
                }
                ProductGroup.List productGroups = vnMenuFromStand.getProductGroups(suggestion.getItems());
                if (CollectionUtils.isNullOrEmpty((Collection<?>) productGroups)) {
                    throw new IllegalStateException("Unable to get ProductGroups from menu. vNRecomendations get items is empty. Failed to build request data.");
                }
                MenuProduct menuProductBuildUpsellProduct = VnMenuMapper.buildUpsellProduct((ProductGroup) productGroups.get(0), vnMenuFromStand.getMajorCategories(), facility.getId(), this.crashHelper, this.gson);
                if (menuProductBuildUpsellProduct != null) {
                    return p.e(menuProductBuildUpsellProduct);
                }
                throw new IllegalStateException("An unexpected error occurred while fetching cart upsell");
            }
            return p.a();
        } catch (ServerResponseException e) {
            if (e.getMessage() == null) {
                message = "HTTP error status code: " + e.getHttpStatusCode() + " while fetching cart upsell";
            } else {
                message = e.getMessage();
            }
            throw new IllegalStateException(message, e);
        } catch (Exception e2) {
            throw new IllegalStateException(e2.getMessage() != null ? e2.getMessage() : "An unexpected error occurred while fetching cart upsell", e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<List<VNVenueWrapper>> fetchVenues() {
        Venue.List allVenues = FMDataFacade.getInstance().getAllVenues();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) allVenues)) {
            return p.a();
        }
        ArrayList arrayList = new ArrayList(allVenues.size());
        Iterator it = allVenues.iterator();
        while (it.hasNext()) {
            arrayList.add(new VNVenueWrapper((Venue) it.next()));
        }
        return p.e(arrayList);
    }

    public String[] getListGuestAffiliations(Facility facility) {
        List<String> affiliations = facility.getAffiliations();
        if (CollectionUtils.isNullOrEmpty(affiliations)) {
            return new String[0];
        }
        String[] strArr = new String[affiliations.size()];
        affiliations.toArray(strArr);
        return strArr;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<OppOrder> placeOrder(Facility facility, Cart cart, PlaceOrderInfoWrapper placeOrderInfoWrapper) {
        try {
            p<Cart2> pVarCreateVnCartFromCart = createVnCartFromCart(facility, cart);
            if (!pVarCreateVnCartFromCart.d()) {
                throw new OrderPlatformApiException();
            }
            Cart2 cart2 = (Cart2) pVarCreateVnCartFromCart.c();
            Total totalFromCart2 = getTotalFromCart2(cart2);
            if (totalFromCart2 == null) {
                throw new OrderPlatformApiException();
            }
            cart2.setTotal(totalFromCart2);
            Order order = (Order) new SyncFMCallback().getResult();
            return order == null ? p.a() : p.e(VnOrderMapper.mapVnOrderToOppOrder(order, this.gson));
        } catch (OrderPlatformApiException unused) {
            throw new ServerResponseException(100, null, null);
        }
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public void setCurrentVenue(VNVenueWrapper vNVenueWrapper) {
        if (vNVenueWrapper.getVnVenue() != null) {
            FMDataFacade.getInstance().setCurrentVenue(vNVenueWrapper.getVnVenue());
        }
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient
    public p<OppOrder> updateOrderStatusToPreparing(OppOrder oppOrder) {
        SyncFMCallback syncFMCallback = new SyncFMCallback();
        FMDataFacade.getInstance().userOrderStateTransition(oppOrder.getId(), syncFMCallback.getFMCallback());
        Order order = (Order) syncFMCallback.getResult();
        return order == null ? p.a() : p.e(VnOrderMapper.mapVnOrderToOppOrder(order, this.gson));
    }
}
