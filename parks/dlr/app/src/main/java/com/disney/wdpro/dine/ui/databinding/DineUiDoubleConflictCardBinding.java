package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiDoubleConflictCardBinding implements a {
    public final CardView conflictCard;
    public final View conflictCardDivider;
    public final ConflictItemBinding firstConflictItemContainer;
    private final CardView rootView;
    public final ConflictItemBinding secondConflictItemContainer;

    private DineUiDoubleConflictCardBinding(CardView cardView, CardView cardView2, View view, ConflictItemBinding conflictItemBinding, ConflictItemBinding conflictItemBinding2) {
        this.rootView = cardView;
        this.conflictCard = cardView2;
        this.conflictCardDivider = view;
        this.firstConflictItemContainer = conflictItemBinding;
        this.secondConflictItemContainer = conflictItemBinding2;
    }

    public static DineUiDoubleConflictCardBinding bind(View view) {
        View viewA;
        CardView cardView = (CardView) view;
        int i = R.id.conflictCardDivider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (viewA = b.a(view, (i = R.id.firstConflictItemContainer))) != null) {
            ConflictItemBinding conflictItemBindingBind = ConflictItemBinding.bind(viewA);
            i = R.id.secondConflictItemContainer;
            View viewA3 = b.a(view, i);
            if (viewA3 != null) {
                return new DineUiDoubleConflictCardBinding(cardView, cardView, viewA2, conflictItemBindingBind, ConflictItemBinding.bind(viewA3));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiDoubleConflictCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiDoubleConflictCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_double_conflict_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
