package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.PaymentOptionItem;
import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface SelectPaymentOptionDataAccessor {
    PaymentOptionItem getPaymentOptionItem();

    List<SelectedPassItem> getSelectedItems();

    void setPayMonthly(boolean z);
}
