package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ItemLinkedTicketsBinding implements ViewBinding {
    public final AppCompatImageView cardImageView;
    public final MaterialTextView cardNumberTextView;
    public final MaterialTextView cardTypeTextView;
    public final MaterialTextView guestNameTextView;
    public final CardView itemBindingCardView;
    public final LinearLayoutCompat rootView;
    private final LinearLayoutCompat rootView_;
    public final MaterialTextView ticketTimeTextView;

    private ItemLinkedTicketsBinding(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, CardView cardView, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView4) {
        this.rootView_ = linearLayoutCompat;
        this.cardImageView = appCompatImageView;
        this.cardNumberTextView = materialTextView;
        this.cardTypeTextView = materialTextView2;
        this.guestNameTextView = materialTextView3;
        this.itemBindingCardView = cardView;
        this.rootView = linearLayoutCompat2;
        this.ticketTimeTextView = materialTextView4;
    }

    public static ItemLinkedTicketsBinding bind(View view) {
        int i = R$id.card_image_view;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R$id.card_number_text_view;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R$id.card_type_text_view;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R$id.guest_name_text_view;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R$id.item_binding_cardView;
                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                        if (cardView != null) {
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
                            i = R$id.ticket_time_text_view;
                            MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView4 != null) {
                                return new ItemLinkedTicketsBinding(linearLayoutCompat, appCompatImageView, materialTextView, materialTextView2, materialTextView3, cardView, linearLayoutCompat, materialTextView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemLinkedTicketsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLinkedTicketsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_linked_tickets, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView_;
    }
}
