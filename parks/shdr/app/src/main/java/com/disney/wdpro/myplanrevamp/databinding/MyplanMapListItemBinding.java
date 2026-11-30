package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanMapListItemBinding implements ViewBinding {
    public final Guideline bottomGuideline;
    public final TextView defaultPreviewTv;
    public final MaterialTextView descriptionTv;
    public final FrameLayout indexLineFl;
    public final View indexLineView;
    public final TextView indexTv;
    public final CardView itemCardView;
    public final MaterialTextView nameTv;
    public final CircleImageView previewIv;
    public final LinearLayout previewLL;
    private final ConstraintLayout rootView;
    public final CardView sortCardView;
    public final Guideline topGuideline;

    private MyplanMapListItemBinding(ConstraintLayout constraintLayout, Guideline guideline, TextView textView, MaterialTextView materialTextView, FrameLayout frameLayout, View view, TextView textView2, CardView cardView, MaterialTextView materialTextView2, CircleImageView circleImageView, LinearLayout linearLayout, CardView cardView2, Guideline guideline2) {
        this.rootView = constraintLayout;
        this.bottomGuideline = guideline;
        this.defaultPreviewTv = textView;
        this.descriptionTv = materialTextView;
        this.indexLineFl = frameLayout;
        this.indexLineView = view;
        this.indexTv = textView2;
        this.itemCardView = cardView;
        this.nameTv = materialTextView2;
        this.previewIv = circleImageView;
        this.previewLL = linearLayout;
        this.sortCardView = cardView2;
        this.topGuideline = guideline2;
    }

    public static MyplanMapListItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.bottom_guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null) {
            i = R.id.default_preview_tv;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.description_tv;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.index_line_fl;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.index_line_view))) != null) {
                        i = R.id.index_tv;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.item_card_view;
                            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                            if (cardView != null) {
                                i = R.id.name_tv;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.preview_iv;
                                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                                    if (circleImageView != null) {
                                        i = R.id.preview_LL;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.sort_card_view;
                                            CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                                            if (cardView2 != null) {
                                                i = R.id.top_guideline;
                                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline2 != null) {
                                                    return new MyplanMapListItemBinding((ConstraintLayout) view, guideline, textView, materialTextView, frameLayout, viewFindChildViewById, textView2, cardView, materialTextView2, circleImageView, linearLayout, cardView2, guideline2);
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

    public static MyplanMapListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanMapListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_map_list_item, viewGroup, false);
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
