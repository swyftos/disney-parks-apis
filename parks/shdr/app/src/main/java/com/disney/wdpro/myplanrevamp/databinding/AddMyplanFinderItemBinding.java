package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AddMyplanFinderItemBinding implements ViewBinding {
    public final MaterialTextView addedTv;
    public final View bottomDividerView;
    public final Guideline bottomGuideline;
    public final View checkboxClickView;
    public final AppCompatImageView checkboxIv;
    public final MaterialTextView closeStatusTv;
    public final TextView defaultPreviewTv;
    public final MaterialTextView descriptionTv;
    public final MaterialTextView existTagTv;
    public final LinearLayout previewFL;
    public final CircleImageView previewIv;
    private final ConstraintLayout rootView;
    public final MaterialTextView titleTv;
    public final Guideline topGuideline;

    private AddMyplanFinderItemBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, View view, Guideline guideline, View view2, AppCompatImageView appCompatImageView, MaterialTextView materialTextView2, TextView textView, MaterialTextView materialTextView3, MaterialTextView materialTextView4, LinearLayout linearLayout, CircleImageView circleImageView, MaterialTextView materialTextView5, Guideline guideline2) {
        this.rootView = constraintLayout;
        this.addedTv = materialTextView;
        this.bottomDividerView = view;
        this.bottomGuideline = guideline;
        this.checkboxClickView = view2;
        this.checkboxIv = appCompatImageView;
        this.closeStatusTv = materialTextView2;
        this.defaultPreviewTv = textView;
        this.descriptionTv = materialTextView3;
        this.existTagTv = materialTextView4;
        this.previewFL = linearLayout;
        this.previewIv = circleImageView;
        this.titleTv = materialTextView5;
        this.topGuideline = guideline2;
    }

    public static AddMyplanFinderItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.added_tv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bottom_divider_view))) != null) {
            i = R.id.bottom_guideline;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.checkbox_click_view))) != null) {
                i = R.id.checkbox_iv;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView != null) {
                    i = R.id.close_status_tv;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.default_preview_tv;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.description_tv;
                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView3 != null) {
                                i = R.id.exist_tag_tv;
                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView4 != null) {
                                    i = R.id.preview_FL;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.preview_iv;
                                        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                                        if (circleImageView != null) {
                                            i = R.id.title_tv;
                                            MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView5 != null) {
                                                i = R.id.top_guideline;
                                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline2 != null) {
                                                    return new AddMyplanFinderItemBinding((ConstraintLayout) view, materialTextView, viewFindChildViewById, guideline, viewFindChildViewById2, appCompatImageView, materialTextView2, textView, materialTextView3, materialTextView4, linearLayout, circleImageView, materialTextView5, guideline2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AddMyplanFinderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddMyplanFinderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.add_myplan_finder_item, viewGroup, false);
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
