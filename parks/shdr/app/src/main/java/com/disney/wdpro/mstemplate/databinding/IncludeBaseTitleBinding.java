package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.DynamicSizingTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class IncludeBaseTitleBinding implements ViewBinding {
    public final AppCompatImageView icBaseBack;
    private final ConstraintLayout rootView;
    public final DynamicSizingTextView textRightTitle;
    public final AppCompatTextView tvBaseTitle;

    private IncludeBaseTitleBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, DynamicSizingTextView dynamicSizingTextView, AppCompatTextView appCompatTextView) {
        this.rootView = constraintLayout;
        this.icBaseBack = appCompatImageView;
        this.textRightTitle = dynamicSizingTextView;
        this.tvBaseTitle = appCompatTextView;
    }

    public static IncludeBaseTitleBinding bind(View view) {
        int i = R.id.ic_base_back;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.text_right_title;
            DynamicSizingTextView dynamicSizingTextView = (DynamicSizingTextView) ViewBindings.findChildViewById(view, i);
            if (dynamicSizingTextView != null) {
                i = R.id.tv_base_title;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                if (appCompatTextView != null) {
                    return new IncludeBaseTitleBinding((ConstraintLayout) view, appCompatImageView, dynamicSizingTextView, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeBaseTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeBaseTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_base_title, viewGroup, false);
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
