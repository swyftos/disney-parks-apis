package com.disney.wdpro.ticketsandpasses.linking.utils;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.widget.TextView;
import com.disney.wdpro.profile_ui.ui.style.URLSpanNoUnderline;
import com.disney.wdpro.support.input.validation.d;
import com.disney.wdpro.ticketsandpasses.linking.ui.views.HyperionFloatLabelTextField;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementLinkingStringUtils {
    public static Spanned getTextforHtml(String str) {
        return Html.fromHtml(str, 0);
    }

    public static void removeUnderlines(TextView textView) {
        SpannableString spannableString = new SpannableString(textView.getText());
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spanStart, spanEnd, 0);
        }
        textView.setText(spannableString);
    }

    public static void setMultipleErrorMessagesForLastName(HyperionFloatLabelTextField hyperionFloatLabelTextField, String str, String str2, String str3, String str4) {
        d dVar = new d(str);
        dVar.setErrorMessage(str2);
        d dVar2 = new d(str3);
        dVar2.setErrorMessage(str4);
        hyperionFloatLabelTextField.addValidator(dVar);
        hyperionFloatLabelTextField.addValidator(dVar2);
    }

    public static void setMultipleErrorMessagesForName(HyperionFloatLabelTextField hyperionFloatLabelTextField, String str, String str2, String str3, String str4) {
        d dVar = new d(str);
        dVar.setErrorMessage(str2);
        d dVar2 = new d(str3);
        dVar2.setErrorMessage(str4);
        hyperionFloatLabelTextField.addValidator(dVar);
        hyperionFloatLabelTextField.addValidator(dVar2);
    }
}
