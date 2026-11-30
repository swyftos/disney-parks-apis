package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewShareIndexCardBinding implements ViewBinding {
    public final AppCompatImageView cardBgImageView;
    public final MaterialTextView cardDesc2TextView;
    public final MaterialTextView cardDescTextView;
    public final MaterialTextView cardNameTextView;
    public final MaterialTextView cardTimeTextView;
    public final RelativeLayout imageLayout;
    private final RelativeLayout rootView;

    private ViewShareIndexCardBinding(RelativeLayout relativeLayout, AppCompatImageView appCompatImageView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.cardBgImageView = appCompatImageView;
        this.cardDesc2TextView = materialTextView;
        this.cardDescTextView = materialTextView2;
        this.cardNameTextView = materialTextView3;
        this.cardTimeTextView = materialTextView4;
        this.imageLayout = relativeLayout2;
    }

    public static ViewShareIndexCardBinding bind(View view) {
        int i = R$id.card_bg_image_view;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R$id.card_desc2_text_view;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R$id.card_desc_text_view;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R$id.card_name_text_view;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R$id.card_time_text_view;
                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView4 != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) view;
                            return new ViewShareIndexCardBinding(relativeLayout, appCompatImageView, materialTextView, materialTextView2, materialTextView3, materialTextView4, relativeLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewShareIndexCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewShareIndexCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_share_index_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
