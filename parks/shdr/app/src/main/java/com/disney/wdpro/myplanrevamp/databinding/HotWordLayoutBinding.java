package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HotWordLayoutBinding implements ViewBinding {
    public final MaterialTextView popularRecommendTitleTv;
    private final ConstraintLayout rootView;
    public final TextFlowLayout textFlowLayout;

    private HotWordLayoutBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, TextFlowLayout textFlowLayout) {
        this.rootView = constraintLayout;
        this.popularRecommendTitleTv = materialTextView;
        this.textFlowLayout = textFlowLayout;
    }

    public static HotWordLayoutBinding bind(View view) {
        int i = R.id.popular_recommend_title_tv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.text_flow_layout;
            TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
            if (textFlowLayout != null) {
                return new HotWordLayoutBinding((ConstraintLayout) view, materialTextView, textFlowLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HotWordLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HotWordLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hot_word_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
