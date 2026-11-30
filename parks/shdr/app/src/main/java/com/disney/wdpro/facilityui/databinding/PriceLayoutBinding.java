package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PriceLayoutBinding implements ViewBinding {
    public final TextView priceDecimalTextview;
    public final AvenirTextView priceIntegerTextview;
    public final TextView priceStartFrom;
    public final TextView priceUnitTextview;
    private final LinearLayout rootView;

    private PriceLayoutBinding(LinearLayout linearLayout, TextView textView, AvenirTextView avenirTextView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.priceDecimalTextview = textView;
        this.priceIntegerTextview = avenirTextView;
        this.priceStartFrom = textView2;
        this.priceUnitTextview = textView3;
    }

    public static PriceLayoutBinding bind(View view) {
        int i = R.id.price_decimal_textview;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.price_integer_textview;
            AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
            if (avenirTextView != null) {
                i = R.id.price_start_from;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.price_unit_textview;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        return new PriceLayoutBinding((LinearLayout) view, textView, avenirTextView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PriceLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PriceLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.price_layout, viewGroup, false);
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
