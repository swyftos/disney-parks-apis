package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface PaymentModuleDelegate {
    void clearCVV();

    void clearSelectedPaymentMethod();

    ExpressCheckoutRequest.Payment getPaymentMethodInformation();

    String getPaymentSessionToken();

    boolean isModuleDeactivated();

    void processPaymentForExpressCheckout(List<ExpressCheckoutRequest.Guest> list);
}
