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
public final class DetailMapCardDspLabelBinding implements ViewBinding {
    public final LinearLayout dspLayout;
    public final FontTextView pinImgFacilityType;
    private final LinearLayout rootView;
    public final TextView timeSlotText;

    private DetailMapCardDspLabelBinding(LinearLayout linearLayout, LinearLayout linearLayout2, FontTextView fontTextView, TextView textView) {
        this.rootView = linearLayout;
        this.dspLayout = linearLayout2;
        this.pinImgFacilityType = fontTextView;
        this.timeSlotText = textView;
    }

    public static DetailMapCardDspLabelBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.pin_img_facility_type;
        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
        if (fontTextView != null) {
            i = R.id.timeSlotText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new DetailMapCardDspLabelBinding(linearLayout, linearLayout, fontTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DetailMapCardDspLabelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DetailMapCardDspLabelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.detail_map_card_dsp_label, viewGroup, false);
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
