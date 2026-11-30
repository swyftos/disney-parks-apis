package com.disney.wdpro.commercecheckout.ui.utils.contract;

import android.widget.LinearLayout;
import com.disney.wdpro.bookingservices.checkout.models.contract.Contract;
import com.disney.wdpro.commons.f;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface Cell {
    void create(f fVar, Contract contract, LinearLayout linearLayout);

    void setMonthlyContractSigned(boolean z);
}
