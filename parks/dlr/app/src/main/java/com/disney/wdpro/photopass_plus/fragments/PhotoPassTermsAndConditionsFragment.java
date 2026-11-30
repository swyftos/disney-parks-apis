package com.disney.wdpro.photopass_plus.fragments;

import android.text.Html;
import android.text.Spannable;
import android.text.TextUtils;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment;
import com.disney.wdpro.base_sales_ui_lib.utils.ListTagHandler;
import com.disney.wdpro.base_sales_ui_lib.utils.URLSpanNoUnderline;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.google.common.collect.v0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassTermsAndConditionsFragment extends TicketSalesTermsAndConditionsFragment {
    private static final String NEW_HTML_LINE = "<br>";

    private String getHtmlPolicy(List<Policy> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strReplace = ((String) list.get(i).getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.GUEST_POLICY_DESCRIPTION)).replace("\\\\", "");
            if (!TextUtils.isEmpty(strReplace)) {
                sb.append(strReplace);
                if (i + 1 < size) {
                    sb.append(NEW_HTML_LINE);
                }
            }
        }
        return sb.toString();
    }

    public static PhotoPassTermsAndConditionsFragment newInstance(v0<Policy> v0Var, boolean z, boolean z2, WebStoreId webStoreId) {
        PhotoPassTermsAndConditionsFragment photoPassTermsAndConditionsFragment = new PhotoPassTermsAndConditionsFragment();
        photoPassTermsAndConditionsFragment.setArguments(TicketSalesTermsAndConditionsFragment.getArguments(v0Var, z, z2, webStoreId));
        return photoPassTermsAndConditionsFragment;
    }

    public String getAnalyticsPageName() {
        return PhotoPassAnalyticsConstants.PHOTO_PASS_STATE_TERMS_CONDITIONS;
    }

    protected CharSequence parsePolicies(List<Policy> list) {
        return URLSpanNoUnderline.replaceURLSpans((Spannable) Html.fromHtml(getHtmlPolicy(list), null, new ListTagHandler()));
    }
}
