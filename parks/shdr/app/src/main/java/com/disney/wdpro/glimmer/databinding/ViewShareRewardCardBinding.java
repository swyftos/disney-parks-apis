package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewShareRewardCardBinding implements ViewBinding {
    public final AppCompatImageView cardBgImageView;
    public final MaterialTextView cardProfileNameTextView;
    public final MaterialTextView cardRewardDescription;
    public final MaterialTextView cardTitleTextView;
    public final RelativeLayout imageLayout;
    public final LinearLayout layoutRewardTitle;
    public final AppCompatImageView rewardCardImageView;
    private final ConstraintLayout rootView;

    private ViewShareRewardCardBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, RelativeLayout relativeLayout, LinearLayout linearLayout, AppCompatImageView appCompatImageView2) {
        this.rootView = constraintLayout;
        this.cardBgImageView = appCompatImageView;
        this.cardProfileNameTextView = materialTextView;
        this.cardRewardDescription = materialTextView2;
        this.cardTitleTextView = materialTextView3;
        this.imageLayout = relativeLayout;
        this.layoutRewardTitle = linearLayout;
        this.rewardCardImageView = appCompatImageView2;
    }

    public static ViewShareRewardCardBinding bind(View view) {
        int i = R$id.card_bg_image_view;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R$id.card_profile_name_text_view;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R$id.card_reward_description;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R$id.card_title_text_view;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R$id.image_layout;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                        if (relativeLayout != null) {
                            i = R$id.layout_reward_title;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R$id.reward_card_image_view;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                if (appCompatImageView2 != null) {
                                    return new ViewShareRewardCardBinding((ConstraintLayout) view, appCompatImageView, materialTextView, materialTextView2, materialTextView3, relativeLayout, linearLayout, appCompatImageView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewShareRewardCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewShareRewardCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_share_reward_card, viewGroup, false);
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
