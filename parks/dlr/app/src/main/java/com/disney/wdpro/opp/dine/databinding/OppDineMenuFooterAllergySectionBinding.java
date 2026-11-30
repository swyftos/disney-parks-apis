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
public final class OppDineMenuFooterAllergySectionBinding implements a {
    public final LinearLayout menuFooterSpecialDietaryRequestContainer;
    public final TextView menuFooterSpecialDietaryRequestDescOne;
    public final TextView menuFooterSpecialDietaryRequestDescTwo;
    public final TextView menuFooterSpecialDietaryRequestSubtitleOne;
    public final TextView menuFooterSpecialDietaryRequestSubtitleTwo;
    private final LinearLayout rootView;

    private OppDineMenuFooterAllergySectionBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.menuFooterSpecialDietaryRequestContainer = linearLayout2;
        this.menuFooterSpecialDietaryRequestDescOne = textView;
        this.menuFooterSpecialDietaryRequestDescTwo = textView2;
        this.menuFooterSpecialDietaryRequestSubtitleOne = textView3;
        this.menuFooterSpecialDietaryRequestSubtitleTwo = textView4;
    }

    public static OppDineMenuFooterAllergySectionBinding bind(View view) {
        int i = R.id.menu_footer_special_dietary_request_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.menu_footer_special_dietary_request_desc_one;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.menu_footer_special_dietary_request_desc_two;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.menu_footer_special_dietary_request_subtitle_one;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.menu_footer_special_dietary_request_subtitle_two;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            return new OppDineMenuFooterAllergySectionBinding((LinearLayout) view, linearLayout, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuFooterAllergySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuFooterAllergySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_footer_allergy_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
