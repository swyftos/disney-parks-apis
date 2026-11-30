package com.disney.wdpro.share_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.share_lib.R;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SharePosterLayoutBinding implements ViewBinding {
    public final RoundedCornerImageView labelIv;
    public final LinearLayout labelLL;
    public final TextView labelTv;
    public final RoundedCornerImageView posterIv;
    private final LinearLayout rootView;
    public final TextFlowLayout textFlowLayout;
    public final MaterialTextView titleTv;

    private SharePosterLayoutBinding(LinearLayout linearLayout, RoundedCornerImageView roundedCornerImageView, LinearLayout linearLayout2, TextView textView, RoundedCornerImageView roundedCornerImageView2, TextFlowLayout textFlowLayout, MaterialTextView materialTextView) {
        this.rootView = linearLayout;
        this.labelIv = roundedCornerImageView;
        this.labelLL = linearLayout2;
        this.labelTv = textView;
        this.posterIv = roundedCornerImageView2;
        this.textFlowLayout = textFlowLayout;
        this.titleTv = materialTextView;
    }

    public static SharePosterLayoutBinding bind(View view) {
        int i = R.id.labelIv;
        RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
        if (roundedCornerImageView != null) {
            i = R.id.labelLL;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.labelTv;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.posterIv;
                    RoundedCornerImageView roundedCornerImageView2 = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
                    if (roundedCornerImageView2 != null) {
                        i = R.id.textFlowLayout;
                        TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                        if (textFlowLayout != null) {
                            i = R.id.titleTv;
                            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView != null) {
                                return new SharePosterLayoutBinding((LinearLayout) view, roundedCornerImageView, linearLayout, textView, roundedCornerImageView2, textFlowLayout, materialTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SharePosterLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SharePosterLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.share_poster_layout, viewGroup, false);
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
