package com.disney.wdpro.hybrid_framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.hybrid_framework.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MultiTermsAndConditionDetailBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView showContentsText;
    public final TextView termsAndConditionContentsText;
    public final View termsAndConditionDivider;
    public final TextView termsAndConditionTitleText;

    private MultiTermsAndConditionDetailBinding(LinearLayout linearLayout, TextView textView, TextView textView2, View view, TextView textView3) {
        this.rootView = linearLayout;
        this.showContentsText = textView;
        this.termsAndConditionContentsText = textView2;
        this.termsAndConditionDivider = view;
        this.termsAndConditionTitleText = textView3;
    }

    public static MultiTermsAndConditionDetailBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.showContentsText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.termsAndConditionContentsText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.termsAndConditionDivider))) != null) {
                i = R.id.termsAndConditionTitleText;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    return new MultiTermsAndConditionDetailBinding((LinearLayout) view, textView, textView2, viewFindChildViewById, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MultiTermsAndConditionDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MultiTermsAndConditionDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.multi_terms_and_condition_detail, viewGroup, false);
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
