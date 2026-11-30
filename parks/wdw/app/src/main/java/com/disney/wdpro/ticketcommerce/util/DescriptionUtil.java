package com.disney.wdpro.ticketcommerce.util;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener;

/* JADX INFO: loaded from: classes28.dex */
public class DescriptionUtil {
    public static void addEndBoundaryToLink(GeneralDynamicDescription generalDynamicDescription) {
        StringBuilder sb = new StringBuilder(generalDynamicDescription.getDescription());
        sb.insert(generalDynamicDescription.getEndLinkPosition(), TicketCommerceConstants.ZERO_WIDTH_SPACE_UNICODE);
        generalDynamicDescription.setDescription(sb.toString());
    }

    public static void cleanDescription(GeneralDynamicDescription generalDynamicDescription) {
        generalDynamicDescription.setLinkDescription(generalDynamicDescription.getLinkDescription().replace("• \n", "• "));
    }

    public static Spannable createBoldSpannableString(String str, int i, int i2) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), i, i2, 33);
        return spannableString;
    }

    public static Spannable createSpannableString(GeneralDynamicDescription generalDynamicDescription, DescriptionSpannableListener descriptionSpannableListener) {
        SpannableString spannableString = new SpannableString("");
        if (generalDynamicDescription != null && generalDynamicDescription.getDescription() != null) {
            spannableString = new SpannableString(generalDynamicDescription.getDescription());
            if (generalDynamicDescription.getEndLinkPosition() > 0) {
                spannableString.setSpan(descriptionSpannableListener, generalDynamicDescription.getStartLinkPosition(), generalDynamicDescription.getEndLinkPosition(), 33);
            }
            descriptionSpannableListener.setGeneralDynamicDescription(generalDynamicDescription);
        }
        return spannableString;
    }

    public static String removeMultipleSpaces(String str) {
        return str.replaceAll(TicketCommerceConstants.WHITE_SPACE_REGEX, " ");
    }
}
