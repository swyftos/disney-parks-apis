package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeBlockedEntitlementMessageBinding implements a {
    public final CardView blockedAlertIcon;
    public final TextView blockedHeader;
    public final TextView blockedMessage;
    private final ConstraintLayout rootView;
    public final View separator;

    private IncludeBlockedEntitlementMessageBinding(ConstraintLayout constraintLayout, CardView cardView, TextView textView, TextView textView2, View view) {
        this.rootView = constraintLayout;
        this.blockedAlertIcon = cardView;
        this.blockedHeader = textView;
        this.blockedMessage = textView2;
        this.separator = view;
    }

    public static IncludeBlockedEntitlementMessageBinding bind(View view) {
        View viewA;
        int i = R.id.blocked_alert_icon;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null) {
            i = R.id.blocked_header;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.blocked_message;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (viewA = b.a(view, (i = R.id.separator))) != null) {
                    return new IncludeBlockedEntitlementMessageBinding((ConstraintLayout) view, cardViewA, textView, textView2, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeBlockedEntitlementMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeBlockedEntitlementMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_blocked_entitlement_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
