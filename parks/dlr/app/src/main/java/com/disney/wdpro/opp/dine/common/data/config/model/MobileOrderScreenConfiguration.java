package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderScreenConfiguration implements Serializable {
    private MobileOrderAwarenessNotifications awarenessNotifications;
    private MobileOrderItemDetails itemDetails;
    private MobileOrderMediaGallery mediaGallery;
    private MobileOrderMenu menu;
    private MobileOrderDetails orderDetails;
    private MobileOrderSummary orderSummary;
    private MobileOrderOther other;
    private MobileOrderRecommendArrivalWindow recommendArrivalWindow;
    private MobileOrderRestaurantList restaurantList;

    public MobileOrderAwarenessNotifications getAwarenessNotifications() {
        return this.awarenessNotifications;
    }

    public MobileOrderItemDetails getItemDetails() {
        return this.itemDetails;
    }

    public MobileOrderMediaGallery getMediaGallery() {
        return this.mediaGallery;
    }

    public MobileOrderMenu getMenu() {
        return this.menu;
    }

    public MobileOrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    public MobileOrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public MobileOrderOther getOther() {
        return this.other;
    }

    public MobileOrderRecommendArrivalWindow getRecommendArrivalWindow() {
        return this.recommendArrivalWindow;
    }

    public MobileOrderRestaurantList getRestaurantList() {
        return this.restaurantList;
    }
}
