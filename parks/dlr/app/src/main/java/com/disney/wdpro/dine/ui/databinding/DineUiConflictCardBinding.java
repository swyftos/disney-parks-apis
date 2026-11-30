package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiConflictCardBinding implements a {
    public final CardView conflictCard;
    public final ConflictItemBinding conflictItemContainer;
    private final CardView rootView;

    private DineUiConflictCardBinding(CardView cardView, CardView cardView2, ConflictItemBinding conflictItemBinding) {
        this.rootView = cardView;
        this.conflictCard = cardView2;
        this.conflictItemContainer = conflictItemBinding;
    }

    public static DineUiConflictCardBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.conflictItemContainer;
        View viewA = b.a(view, i);
        if (viewA != null) {
            return new DineUiConflictCardBinding(cardView, cardView, ConflictItemBinding.bind(viewA));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiConflictCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiConflictCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_conflict_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
