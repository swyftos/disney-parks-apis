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
public final class PromotionListFooterBinding implements ViewBinding {
    public final TextView contentTextView;
    public final FontTextView iconTextview;
    private final LinearLayout rootView;
    public final LinearLayout seeAllDpaLinearlayout;

    private PromotionListFooterBinding(LinearLayout linearLayout, TextView textView, FontTextView fontTextView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.contentTextView = textView;
        this.iconTextview = fontTextView;
        this.seeAllDpaLinearlayout = linearLayout2;
    }

    public static PromotionListFooterBinding bind(View view) {
        int i = R.id.content_text_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.icon_textview;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
            if (fontTextView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new PromotionListFooterBinding(linearLayout, textView, fontTextView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PromotionListFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PromotionListFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.promotion_list_footer, viewGroup, false);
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
