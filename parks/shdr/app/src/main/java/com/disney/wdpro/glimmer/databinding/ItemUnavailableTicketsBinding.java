package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ItemUnavailableTicketsBinding implements ViewBinding {
    public final AppCompatImageView cardImageView;
    public final MaterialTextView cardNameTextView;
    public final MaterialTextView cardNumberTextView;
    public final MaterialTextView cardReasonTextView;
    public final MaterialTextView cardTypeTextView;
    public final CheckBox checkbox;
    public final MaterialTextView guestNameTextView;
    public final CardView itemBindingCardView;
    private final LinearLayoutCompat rootView;
    public final MaterialTextView ticketTimeTextView;

    private ItemUnavailableTicketsBinding(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, CheckBox checkBox, MaterialTextView materialTextView5, CardView cardView, MaterialTextView materialTextView6) {
        this.rootView = linearLayoutCompat;
        this.cardImageView = appCompatImageView;
        this.cardNameTextView = materialTextView;
        this.cardNumberTextView = materialTextView2;
        this.cardReasonTextView = materialTextView3;
        this.cardTypeTextView = materialTextView4;
        this.checkbox = checkBox;
        this.guestNameTextView = materialTextView5;
        this.itemBindingCardView = cardView;
        this.ticketTimeTextView = materialTextView6;
    }

    public static ItemUnavailableTicketsBinding bind(View view) {
        int i = R$id.card_image_view;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R$id.card_name_text_view;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R$id.card_number_text_view;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R$id.card_reason_text_view;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R$id.card_type_text_view;
                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView4 != null) {
                            i = R$id.checkbox;
                            CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
                            if (checkBox != null) {
                                i = R$id.guest_name_text_view;
                                MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView5 != null) {
                                    i = R$id.item_binding_cardView;
                                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                    if (cardView != null) {
                                        i = R$id.ticket_time_text_view;
                                        MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView6 != null) {
                                            return new ItemUnavailableTicketsBinding((LinearLayoutCompat) view, appCompatImageView, materialTextView, materialTextView2, materialTextView3, materialTextView4, checkBox, materialTextView5, cardView, materialTextView6);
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

    public static ItemUnavailableTicketsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemUnavailableTicketsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_unavailable_tickets, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
