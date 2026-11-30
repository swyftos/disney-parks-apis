package com.disney.wdpro.ap_commerce_checkout.factory.contract;

import android.view.View;
import android.widget.LinearLayout;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.contract.Contract;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SeparatorCell extends BaseCell {
    @Override // com.disney.wdpro.ap_commerce_checkout.factory.contract.BaseCell, com.disney.wdpro.ap_commerce_checkout.factory.contract.Cell
    public void create(f fVar, Contract contract, LinearLayout linearLayout) {
        View view = new View(fVar.getContext());
        view.setBackgroundColor(fVar.getResources().getColor(R.color.hr_gray));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, contract.getAttributes().getStyleKey().getHeightKey()));
        int dimension = (int) fVar.getResources().getDimension(R.dimen.ap_commerce_checkout_contract_padding);
        linearLayout.setPadding(0, dimension, 0, dimension);
        linearLayout.addView(view);
    }
}
