package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperiencesSomethingWentWrongBinding implements a {
    public final TextView bodyTextView;
    public final TextView headerTextView;
    public final CardView iconWarning;
    public final TextView reloadTipBoardCTA;
    private final ConstraintLayout rootView;
    public final Barrier titleAndIconBarrier;

    private OrionExperiencesSomethingWentWrongBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, CardView cardView, TextView textView3, Barrier barrier) {
        this.rootView = constraintLayout;
        this.bodyTextView = textView;
        this.headerTextView = textView2;
        this.iconWarning = cardView;
        this.reloadTipBoardCTA = textView3;
        this.titleAndIconBarrier = barrier;
    }

    public static OrionExperiencesSomethingWentWrongBinding bind(View view) {
        CardView cardViewA;
        Barrier barrierA;
        int i = R.id.bodyTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.headerTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (cardViewA = b.a(view, (i = R.id.iconWarning))) != null) {
                i = R.id.reloadTipBoardCTA;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (barrierA = b.a(view, (i = R.id.titleAndIconBarrier))) != null) {
                    return new OrionExperiencesSomethingWentWrongBinding((ConstraintLayout) view, textView, textView2, cardViewA, textView3, barrierA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionExperiencesSomethingWentWrongBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionExperiencesSomethingWentWrongBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_experiences_something_went_wrong, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
