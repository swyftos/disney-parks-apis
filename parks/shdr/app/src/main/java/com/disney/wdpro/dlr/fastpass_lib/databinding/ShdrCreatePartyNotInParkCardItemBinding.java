package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrCreatePartyNotInParkCardItemBinding implements ViewBinding {
    public final ImageView cardImage;
    public final CardView cardView3;
    public final MaterialTextView dateTv;
    public final MaterialTextView name;
    public final MaterialTextView notInParkText;
    public final MaterialTextView photo;
    private final ConstraintLayout rootView;
    public final View selectIcon;
    public final MaterialTextView ticketOrPassName;

    private ShdrCreatePartyNotInParkCardItemBinding(ConstraintLayout constraintLayout, ImageView imageView, CardView cardView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, View view, MaterialTextView materialTextView5) {
        this.rootView = constraintLayout;
        this.cardImage = imageView;
        this.cardView3 = cardView;
        this.dateTv = materialTextView;
        this.name = materialTextView2;
        this.notInParkText = materialTextView3;
        this.photo = materialTextView4;
        this.selectIcon = view;
        this.ticketOrPassName = materialTextView5;
    }

    public static ShdrCreatePartyNotInParkCardItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.cardImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.cardView3;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.dateTv;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    i = R.id.name;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.notInParkText;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null) {
                            i = R.id.photo;
                            MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.selectIcon))) != null) {
                                i = R.id.ticketOrPassName;
                                MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView5 != null) {
                                    return new ShdrCreatePartyNotInParkCardItemBinding((ConstraintLayout) view, imageView, cardView, materialTextView, materialTextView2, materialTextView3, materialTextView4, viewFindChildViewById, materialTextView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShdrCreatePartyNotInParkCardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrCreatePartyNotInParkCardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_create_party_not_in_park_card_item, viewGroup, false);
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
