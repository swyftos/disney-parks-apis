package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class LayoutMapSearchBinding implements ViewBinding {
    public final AppCompatImageView backImageView;
    public final AppCompatImageView deleteImageView;
    public final LinearLayoutCompat layoutSearchReal;
    public final MaterialTextView popularRecommendTitleTv;
    private final ConstraintLayout rootView;
    public final EditText searchEditText;
    public final TextView searchTextView;
    public final TextFlowLayout textFlowLayout;

    private LayoutMapSearchBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView, EditText editText, TextView textView, TextFlowLayout textFlowLayout) {
        this.rootView = constraintLayout;
        this.backImageView = appCompatImageView;
        this.deleteImageView = appCompatImageView2;
        this.layoutSearchReal = linearLayoutCompat;
        this.popularRecommendTitleTv = materialTextView;
        this.searchEditText = editText;
        this.searchTextView = textView;
        this.textFlowLayout = textFlowLayout;
    }

    public static LayoutMapSearchBinding bind(View view) {
        int i = R.id.backImageView;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.deleteImageView;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView2 != null) {
                i = R.id.layoutSearchReal;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat != null) {
                    i = R.id.popularRecommendTitleTv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.searchEditText;
                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText != null) {
                            i = R.id.searchTextView;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.textFlowLayout;
                                TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                                if (textFlowLayout != null) {
                                    return new LayoutMapSearchBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, linearLayoutCompat, materialTextView, editText, textView, textFlowLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutMapSearchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutMapSearchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_map_search, viewGroup, false);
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
