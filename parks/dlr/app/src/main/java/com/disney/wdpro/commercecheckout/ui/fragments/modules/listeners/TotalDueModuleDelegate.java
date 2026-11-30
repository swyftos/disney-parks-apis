package com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners;

import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.google.common.collect.s0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface TotalDueModuleDelegate {
    List<ImportantDetails> buildTermsAndConditions(s0<CreateOrderModel.Policy> s0Var);

    String getBookingTermsAndConditionsId();

    void navigateToTermsAndConditions();

    void termsAndConditionsCheckboxClick();
}
