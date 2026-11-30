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
public final class CellPinDescribeBinding implements ViewBinding {
    public final LinearLayout describeContainer;
    public final FontTextView pinImgFacilityType;
    private final LinearLayout rootView;
    public final TextView txtDescribeLabel;
    public final TextView txtTimeSlot;

    private CellPinDescribeBinding(LinearLayout linearLayout, LinearLayout linearLayout2, FontTextView fontTextView, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.describeContainer = linearLayout2;
        this.pinImgFacilityType = fontTextView;
        this.txtDescribeLabel = textView;
        this.txtTimeSlot = textView2;
    }

    public static CellPinDescribeBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.pin_img_facility_type;
        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
        if (fontTextView != null) {
            i = R.id.txt_describe_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.txt_time_slot;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new CellPinDescribeBinding(linearLayout, linearLayout, fontTextView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellPinDescribeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellPinDescribeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_pin_describe, viewGroup, false);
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
