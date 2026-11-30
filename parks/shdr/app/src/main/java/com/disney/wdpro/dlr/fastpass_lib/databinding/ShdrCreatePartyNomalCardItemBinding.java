package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrCreatePartyNomalCardItemBinding implements ViewBinding {
    public final ConstraintLayout background;
    public final AppCompatImageView cardImage;
    public final CardView cardView3;
    public final MaterialTextView dateTv;
    public final AppCompatImageView editNameIv;
    public final LinearLayoutCompat linearLayoutCompat2;
    public final MaterialTextView name;
    public final MaterialTextView photo;
    private final ConstraintLayout rootView;
    public final AppCompatImageView selectIcon;
    public final MaterialTextView ticketOrPassName;
    public final View unselectOrDisableIcon;

    private ShdrCreatePartyNomalCardItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, CardView cardView, MaterialTextView materialTextView, AppCompatImageView appCompatImageView2, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView2, MaterialTextView materialTextView3, AppCompatImageView appCompatImageView3, MaterialTextView materialTextView4, View view) {
        this.rootView = constraintLayout;
        this.background = constraintLayout2;
        this.cardImage = appCompatImageView;
        this.cardView3 = cardView;
        this.dateTv = materialTextView;
        this.editNameIv = appCompatImageView2;
        this.linearLayoutCompat2 = linearLayoutCompat;
        this.name = materialTextView2;
        this.photo = materialTextView3;
        this.selectIcon = appCompatImageView3;
        this.ticketOrPassName = materialTextView4;
        this.unselectOrDisableIcon = view;
    }

    public static ShdrCreatePartyNomalCardItemBinding bind(View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.cardImage;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.cardView3;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.dateTv;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.editNameIv;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView2 != null) {
                        i = R.id.linearLayoutCompat2;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                        if (linearLayoutCompat != null) {
                            i = R.id.name;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                i = R.id.photo;
                                MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView3 != null) {
                                    i = R.id.selectIcon;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatImageView3 != null) {
                                        i = R.id.ticketOrPassName;
                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.unselectOrDisableIcon))) != null) {
                                            return new ShdrCreatePartyNomalCardItemBinding(constraintLayout, constraintLayout, appCompatImageView, cardView, materialTextView, appCompatImageView2, linearLayoutCompat, materialTextView2, materialTextView3, appCompatImageView3, materialTextView4, viewFindChildViewById);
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

    public static ShdrCreatePartyNomalCardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrCreatePartyNomalCardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_create_party_nomal_card_item, viewGroup, false);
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
