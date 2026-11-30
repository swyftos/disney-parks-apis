package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanDetailFacilityItemLayoutBinding implements ViewBinding {
    public final View bottomDividerView;
    public final Guideline bottomGuideline;
    public final LinearLayout contentLl;
    public final TextView defaultPreviewTv;
    public final MaterialTextView mapTv;
    public final CircleImageView previewIv;
    public final LinearLayout previewLL;
    private final ConstraintLayout rootView;
    public final MaterialTextView showTimeTv;
    public final MaterialTextView tagTv;
    public final MaterialTextView titleTv;
    public final Guideline topGuideline;

    private MyplanDetailFacilityItemLayoutBinding(ConstraintLayout constraintLayout, View view, Guideline guideline, LinearLayout linearLayout, TextView textView, MaterialTextView materialTextView, CircleImageView circleImageView, LinearLayout linearLayout2, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, Guideline guideline2) {
        this.rootView = constraintLayout;
        this.bottomDividerView = view;
        this.bottomGuideline = guideline;
        this.contentLl = linearLayout;
        this.defaultPreviewTv = textView;
        this.mapTv = materialTextView;
        this.previewIv = circleImageView;
        this.previewLL = linearLayout2;
        this.showTimeTv = materialTextView2;
        this.tagTv = materialTextView3;
        this.titleTv = materialTextView4;
        this.topGuideline = guideline2;
    }

    public static MyplanDetailFacilityItemLayoutBinding bind(View view) {
        int i = R.id.bottom_divider_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.bottom_guideline;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.content_ll;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.default_preview_tv;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.map_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.preview_iv;
                            CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                            if (circleImageView != null) {
                                i = R.id.preview_LL;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.show_time_tv;
                                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView2 != null) {
                                        i = R.id.tag_tv;
                                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView3 != null) {
                                            i = R.id.title_tv;
                                            MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView4 != null) {
                                                i = R.id.top_guideline;
                                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline2 != null) {
                                                    return new MyplanDetailFacilityItemLayoutBinding((ConstraintLayout) view, viewFindChildViewById, guideline, linearLayout, textView, materialTextView, circleImageView, linearLayout2, materialTextView2, materialTextView3, materialTextView4, guideline2);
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

    public static MyplanDetailFacilityItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanDetailFacilityItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_detail_facility_item_layout, viewGroup, false);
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
