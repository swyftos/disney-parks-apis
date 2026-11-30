package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.ExpandableFlowLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ItemFinderFilterRadioBinding implements ViewBinding {
    public final TextView filterOptionIconTextView;
    public final LinearLayout filterOptionLayout;
    public final TextView filterOptionsTitleTextView;
    public final TextView groupHeaderMultipleTip;
    public final TextView groupHeaderTextView;
    public final ExpandableFlowLayout optionsLayout;
    private final LinearLayout rootView;

    private ItemFinderFilterRadioBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, ExpandableFlowLayout expandableFlowLayout) {
        this.rootView = linearLayout;
        this.filterOptionIconTextView = textView;
        this.filterOptionLayout = linearLayout2;
        this.filterOptionsTitleTextView = textView2;
        this.groupHeaderMultipleTip = textView3;
        this.groupHeaderTextView = textView4;
        this.optionsLayout = expandableFlowLayout;
    }

    public static ItemFinderFilterRadioBinding bind(View view) {
        int i = R.id.filter_option_icon_text_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.filter_option_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.filter_options_title_text_view;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.group_header_multiple_tip;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.group_header_text_view;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.options_layout;
                            ExpandableFlowLayout expandableFlowLayout = (ExpandableFlowLayout) ViewBindings.findChildViewById(view, i);
                            if (expandableFlowLayout != null) {
                                return new ItemFinderFilterRadioBinding((LinearLayout) view, textView, linearLayout, textView2, textView3, textView4, expandableFlowLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemFinderFilterRadioBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFinderFilterRadioBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_finder_filter_radio, viewGroup, false);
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
