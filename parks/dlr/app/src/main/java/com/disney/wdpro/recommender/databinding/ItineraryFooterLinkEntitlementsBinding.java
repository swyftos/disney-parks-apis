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
public final class ItineraryFooterLinkEntitlementsBinding implements a {
    public final ActionsView linkEntitlementsFooterAction;
    public final TextView promptText;
    private final LinearLayout rootView;

    private ItineraryFooterLinkEntitlementsBinding(LinearLayout linearLayout, ActionsView actionsView, TextView textView) {
        this.rootView = linearLayout;
        this.linkEntitlementsFooterAction = actionsView;
        this.promptText = textView;
    }

    public static ItineraryFooterLinkEntitlementsBinding bind(View view) {
        int i = R.id.link_entitlements_footer_action;
        ActionsView actionsViewA = b.a(view, i);
        if (actionsViewA != null) {
            i = R.id.prompt_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItineraryFooterLinkEntitlementsBinding((LinearLayout) view, actionsViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryFooterLinkEntitlementsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryFooterLinkEntitlementsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_footer_link_entitlements, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
