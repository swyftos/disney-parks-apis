package com.disney.wdpro.mobileorder.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderScreenConfiguration implements Serializable {
    private MobileOrderAwarenessNotifications awarenessNotifications;
    private MobileOrderItemDetails itemDetails;
    private MobileOrderMenu menu;
    private MobileOrderDetails orderDetails;
    private MobileOrderSummary orderSummary;
    private MobileOrderOther other;
    private MobileOrderRestaurantList restaurantList;

    @Nullable
    public MobileOrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @Nullable
    public MobileOrderItemDetails getItemDetails() {
        return this.itemDetails;
    }

    @Nullable
    public MobileOrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    @Nullable
    public MobileOrderAwarenessNotifications getAwarenessNotifications() {
        return this.awarenessNotifications;
    }

    @Nullable
    public MobileOrderMenu getMenu() {
        return this.menu;
    }

    @Nullable
    public MobileOrderRestaurantList getRestaurantList() {
        return this.restaurantList;
    }

    @Nullable
    public MobileOrderOther getOther() {
        return this.other;
    }
}
