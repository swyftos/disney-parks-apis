package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.dashboard.ActionsView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryItemCardFooterBinding implements a {
    public final View footerDivider;
    public final LinearLayout footerLayout;
    public final ActionsView itineraryFooterAction;
    public final TextView itineraryFooterIcon;
    public final TextView itineraryFooterText;
    private final ConstraintLayout rootView;

    private ItineraryItemCardFooterBinding(ConstraintLayout constraintLayout, View view, LinearLayout linearLayout, ActionsView actionsView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.footerDivider = view;
        this.footerLayout = linearLayout;
        this.itineraryFooterAction = actionsView;
        this.itineraryFooterIcon = textView;
        this.itineraryFooterText = textView2;
    }

    public static ItineraryItemCardFooterBinding bind(View view) {
        ActionsView actionsViewA;
        int i = R.id.footer_divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.footer_layout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (actionsViewA = b.a(view, (i = R.id.itinerary_footer_action))) != null) {
                i = R.id.itinerary_footer_icon;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.itinerary_footer_text;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new ItineraryItemCardFooterBinding((ConstraintLayout) view, viewA, linearLayout, actionsViewA, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryItemCardFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryItemCardFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_item_card_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
