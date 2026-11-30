package com.disney.wdpro.ap_commerce_checkout.factory.contract;

import android.widget.LinearLayout;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.contract.Contract;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface Cell {
    void create(f fVar, Contract contract, LinearLayout linearLayout);

    void setMonthlyContractSigned(boolean z);
}
