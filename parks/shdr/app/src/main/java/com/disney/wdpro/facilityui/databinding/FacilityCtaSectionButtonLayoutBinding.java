package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.FontTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityCtaSectionButtonLayoutBinding implements ViewBinding {
    public final LinearLayout ctaButton;
    public final FontTextView finderDetailIconCta;
    public final TextView finderDetailText;
    public final TextView finderDetailTitleTextview;
    public final TextView finderDetailWaitTime;
    private final LinearLayout rootView;

    private FacilityCtaSectionButtonLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, FontTextView fontTextView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.ctaButton = linearLayout2;
        this.finderDetailIconCta = fontTextView;
        this.finderDetailText = textView;
        this.finderDetailTitleTextview = textView2;
        this.finderDetailWaitTime = textView3;
    }

    public static FacilityCtaSectionButtonLayoutBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.finder_detail_icon_cta;
        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
        if (fontTextView != null) {
            i = R.id.finder_detail_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.finder_detail_title_textview;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.finder_detail_wait_time;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        return new FacilityCtaSectionButtonLayoutBinding(linearLayout, linearLayout, fontTextView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FacilityCtaSectionButtonLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FacilityCtaSectionButtonLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.facility_cta_section_button_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
