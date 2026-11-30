package com.venuenext.vnfmdata.facade;

import com.venuenext.vnfmdata.data.Order;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface FMDataListener {
    void onOrderAdded(Order order);

    void onOrderUpdated(Order order);

    void onOrdersChanged();

    void onOrdersListStatusChanged(Integer num);

    void onPaymentMethodChanged();
}
