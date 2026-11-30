package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMerchMenuFooterAllergySectionBinding implements a {
    public final LinearLayout menuFooterSpecialDietaryRequestContainer;
    public final TextView menuFooterSpecialDietaryRequestDescTwo;
    public final TextView menuFooterSpecialDietaryRequestSubtitleTwo;
    private final LinearLayout rootView;

    private OppDineMerchMenuFooterAllergySectionBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.menuFooterSpecialDietaryRequestContainer = linearLayout2;
        this.menuFooterSpecialDietaryRequestDescTwo = textView;
        this.menuFooterSpecialDietaryRequestSubtitleTwo = textView2;
    }

    public static OppDineMerchMenuFooterAllergySectionBinding bind(View view) {
        int i = R.id.menu_footer_special_dietary_request_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.menu_footer_special_dietary_request_desc_two;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.menu_footer_special_dietary_request_subtitle_two;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineMerchMenuFooterAllergySectionBinding((LinearLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMerchMenuFooterAllergySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMerchMenuFooterAllergySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_merch_menu_footer_allergy_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
