package com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners;

import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.google.common.collect.v0;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public interface TotalDueModuleDelegate {
    List<ImportantDetails> buildTermsAndConditions(v0<CreateOrderModel.Policy> v0Var);

    String getBookingTermsAndConditionsId();

    void navigateToTermsAndConditions();

    void termsAndConditionsCheckboxClick();
}
