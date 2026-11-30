package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.views.CustomizeCropImageView;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateListItemLayoutBinding implements ViewBinding {
    public final ConstraintLayout contentCl;
    public final CardView itemCardView;
    public final ImageView projectCountIv;
    public final MaterialTextView projectCountTv;
    private final CardView rootView;
    public final CustomizeCropImageView templateIv;
    public final TextFlowLayout textFlowLayout;
    public final MaterialTextView titleTv;

    private TemplateListItemLayoutBinding(CardView cardView, ConstraintLayout constraintLayout, CardView cardView2, ImageView imageView, MaterialTextView materialTextView, CustomizeCropImageView customizeCropImageView, TextFlowLayout textFlowLayout, MaterialTextView materialTextView2) {
        this.rootView = cardView;
        this.contentCl = constraintLayout;
        this.itemCardView = cardView2;
        this.projectCountIv = imageView;
        this.projectCountTv = materialTextView;
        this.templateIv = customizeCropImageView;
        this.textFlowLayout = textFlowLayout;
        this.titleTv = materialTextView2;
    }

    public static TemplateListItemLayoutBinding bind(View view) {
        int i = R.id.content_cl;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            CardView cardView = (CardView) view;
            i = R.id.project_count_iv;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.project_count_tv;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.template_iv;
                    CustomizeCropImageView customizeCropImageView = (CustomizeCropImageView) ViewBindings.findChildViewById(view, i);
                    if (customizeCropImageView != null) {
                        i = R.id.text_flow_layout;
                        TextFlowLayout textFlowLayout = (TextFlowLayout) ViewBindings.findChildViewById(view, i);
                        if (textFlowLayout != null) {
                            i = R.id.title_tv;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                return new TemplateListItemLayoutBinding(cardView, constraintLayout, cardView, imageView, materialTextView, customizeCropImageView, textFlowLayout, materialTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TemplateListItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TemplateListItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.template_list_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }
}
