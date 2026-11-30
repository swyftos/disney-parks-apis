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
public final class ShdrCreatePartyNextSelectionCardItemBinding implements ViewBinding {
    public final AppCompatImageView cardImage;
    public final CardView cardView3;
    public final MaterialTextView dateTv;
    public final AppCompatImageView editNameIv;
    public final LinearLayoutCompat linearLayoutCompat;
    public final MaterialTextView name;
    public final LinearLayoutCompat nextSelectionLayout;
    public final MaterialTextView nextSelectionLimitText;
    public final MaterialTextView nextSelectionNoticeText;
    public final MaterialTextView nextSelectionText;
    public final MaterialTextView nextSelectionTime;
    public final MaterialTextView photo;
    private final ConstraintLayout rootView;
    public final View selectIcon;
    public final MaterialTextView ticketOrPassName;

    private ShdrCreatePartyNextSelectionCardItemBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, CardView cardView, MaterialTextView materialTextView, AppCompatImageView appCompatImageView2, LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5, MaterialTextView materialTextView6, MaterialTextView materialTextView7, View view, MaterialTextView materialTextView8) {
        this.rootView = constraintLayout;
        this.cardImage = appCompatImageView;
        this.cardView3 = cardView;
        this.dateTv = materialTextView;
        this.editNameIv = appCompatImageView2;
        this.linearLayoutCompat = linearLayoutCompat;
        this.name = materialTextView2;
        this.nextSelectionLayout = linearLayoutCompat2;
        this.nextSelectionLimitText = materialTextView3;
        this.nextSelectionNoticeText = materialTextView4;
        this.nextSelectionText = materialTextView5;
        this.nextSelectionTime = materialTextView6;
        this.photo = materialTextView7;
        this.selectIcon = view;
        this.ticketOrPassName = materialTextView8;
    }

    public static ShdrCreatePartyNextSelectionCardItemBinding bind(View view) {
        View viewFindChildViewById;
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
                        i = R.id.linearLayoutCompat;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                        if (linearLayoutCompat != null) {
                            i = R.id.name;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                i = R.id.nextSelectionLayout;
                                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                if (linearLayoutCompat2 != null) {
                                    i = R.id.nextSelectionLimitText;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null) {
                                        i = R.id.nextSelectionNoticeText;
                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView4 != null) {
                                            i = R.id.nextSelectionText;
                                            MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView5 != null) {
                                                i = R.id.nextSelectionTime;
                                                MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                if (materialTextView6 != null) {
                                                    i = R.id.photo;
                                                    MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                    if (materialTextView7 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.selectIcon))) != null) {
                                                        i = R.id.ticketOrPassName;
                                                        MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                        if (materialTextView8 != null) {
                                                            return new ShdrCreatePartyNextSelectionCardItemBinding((ConstraintLayout) view, appCompatImageView, cardView, materialTextView, appCompatImageView2, linearLayoutCompat, materialTextView2, linearLayoutCompat2, materialTextView3, materialTextView4, materialTextView5, materialTextView6, materialTextView7, viewFindChildViewById, materialTextView8);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShdrCreatePartyNextSelectionCardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrCreatePartyNextSelectionCardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_create_party_next_selection_card_item, viewGroup, false);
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
