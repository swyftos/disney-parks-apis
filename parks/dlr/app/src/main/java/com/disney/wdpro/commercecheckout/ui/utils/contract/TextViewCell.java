package com.disney.wdpro.commercecheckout.ui.utils.contract;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.bookingservices.checkout.models.contract.Contract;
import com.disney.wdpro.bookingservices.checkout.models.contract.TextKey;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.utils.StringDisplayFormatter;
import com.disney.wdpro.commons.f;
import java.util.Arrays;
import java.util.List;
import l4.h;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TextViewCell extends BaseCell {
    @Override // com.disney.wdpro.commercecheckout.ui.utils.contract.BaseCell, com.disney.wdpro.commercecheckout.ui.utils.contract.Cell
    public void create(f fVar, Contract contract, LinearLayout linearLayout) {
        List<TextKey> listAsList = Arrays.asList(contract.getAttributes().getCellTextKey());
        TextView textView = new TextView(fVar.getContext());
        textView.setTypeface(h.h(fVar.getContext(), R.font.twdc_font_light));
        for (TextKey textKey : listAsList) {
            SpannableString spannableString = new SpannableString(textKey.getContent());
            String appearanceKey = textKey.getStyle().getAppearanceKey();
            appearanceKey.getClass();
            switch (appearanceKey) {
                case "Italic":
                    spannableString.setSpan(new StyleSpan(2), 0, textKey.getContent().length(), 33);
                    break;
                case "Bold":
                    spannableString.setSpan(new StyleSpan(1), 0, textKey.getContent().length(), 33);
                    break;
                case "Plain":
                    spannableString.setSpan(new StyleSpan(0), 0, textKey.getContent().length(), 33);
                    break;
            }
            spannableString.setSpan(new AbsoluteSizeSpan(textKey.getStyle().getSizeKey(), true), 0, textKey.getContent().length(), 33);
            textView.append(spannableString);
        }
        textView.setContentDescription(StringDisplayFormatter.buildTermsAndConditionsPolicyStringContentDescription(textView.getText().toString().replace("Tel#", "telephone number")));
        linearLayout.addView(textView);
    }
}
