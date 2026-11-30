package com.disney.wdpro.commercecheckout.ui.utils.contract;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.bookingservices.checkout.models.contract.Contract;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commons.f;
import l4.h;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class SignatureCell extends BaseCell {
    @Override // com.disney.wdpro.commercecheckout.ui.utils.contract.BaseCell, com.disney.wdpro.commercecheckout.ui.utils.contract.Cell
    public void create(f fVar, Contract contract, LinearLayout linearLayout) {
        String appearanceKey;
        TextView textView = new TextView(fVar.getContext());
        if (isMonthlyContractSigned()) {
            textView.setText(contract.getAttributes().getAcceptedTextKey().getContent());
            textView.setTextSize(contract.getAttributes().getAcceptedTextKey().getStyle().getSizeKey());
            appearanceKey = contract.getAttributes().getAcceptedTextKey().getStyle().getAppearanceKey();
        } else {
            textView.setText(contract.getAttributes().getUnaceptedTextKey().getContent());
            textView.setTextSize(contract.getAttributes().getUnaceptedTextKey().getStyle().getSizeKey());
            appearanceKey = contract.getAttributes().getUnaceptedTextKey().getStyle().getAppearanceKey();
        }
        appearanceKey.getClass();
        switch (appearanceKey) {
            case "Italic":
                textView.setTypeface(h.h(fVar.getContext(), R.font.twdc_font_roman), 2);
                break;
            case "Bold":
                textView.setTypeface(h.h(fVar.getContext(), R.font.twdc_font_roman), 1);
                break;
            case "Plain":
                textView.setTypeface(h.h(fVar.getContext(), R.font.twdc_font_roman), 0);
                break;
        }
        linearLayout.addView(textView);
    }
}
