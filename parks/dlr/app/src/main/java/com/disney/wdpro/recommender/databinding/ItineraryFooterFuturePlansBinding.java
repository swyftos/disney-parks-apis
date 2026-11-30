package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.dashboard.ActionsView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryFooterFuturePlansBinding implements a {
    public final ActionsView futurePlansFooterAction;
    public final TextView promptText;
    private final LinearLayout rootView;

    private ItineraryFooterFuturePlansBinding(LinearLayout linearLayout, ActionsView actionsView, TextView textView) {
        this.rootView = linearLayout;
        this.futurePlansFooterAction = actionsView;
        this.promptText = textView;
    }

    public static ItineraryFooterFuturePlansBinding bind(View view) {
        int i = R.id.future_plans_footer_action;
        ActionsView actionsViewA = b.a(view, i);
        if (actionsViewA != null) {
            i = R.id.prompt_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItineraryFooterFuturePlansBinding((LinearLayout) view, actionsViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryFooterFuturePlansBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryFooterFuturePlansBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_footer_future_plans, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
