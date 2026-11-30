package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.TextViewWithClickableSpans;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiCurrentConflictCardBinding implements a {
    public final CardView conflictCard;
    public final View conflictCardDivider;
    public final ConflictItemBinding conflictItemContainer;
    public final TextViewWithClickableSpans doubleConflictText;
    private final CardView rootView;

    private DineUiCurrentConflictCardBinding(CardView cardView, CardView cardView2, View view, ConflictItemBinding conflictItemBinding, TextViewWithClickableSpans textViewWithClickableSpans) {
        this.rootView = cardView;
        this.conflictCard = cardView2;
        this.conflictCardDivider = view;
        this.conflictItemContainer = conflictItemBinding;
        this.doubleConflictText = textViewWithClickableSpans;
    }

    public static DineUiCurrentConflictCardBinding bind(View view) {
        View viewA;
        CardView cardView = (CardView) view;
        int i = R.id.conflictCardDivider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (viewA = b.a(view, (i = R.id.conflictItemContainer))) != null) {
            ConflictItemBinding conflictItemBindingBind = ConflictItemBinding.bind(viewA);
            i = R.id.doubleConflictText;
            TextViewWithClickableSpans textViewWithClickableSpans = (TextViewWithClickableSpans) b.a(view, i);
            if (textViewWithClickableSpans != null) {
                return new DineUiCurrentConflictCardBinding(cardView, cardView, viewA2, conflictItemBindingBind, textViewWithClickableSpans);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiCurrentConflictCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiCurrentConflictCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_current_conflict_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
