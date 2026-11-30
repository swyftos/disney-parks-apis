package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeTicketUsageBinding implements a {
    public final LinearLayout policyLayout;
    private final LinearLayout rootView;
    public final View txtPolicyBottomSeparator;
    public final View txtPolicyTopSeparator;

    private IncludeTicketUsageBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view, View view2) {
        this.rootView = linearLayout;
        this.policyLayout = linearLayout2;
        this.txtPolicyBottomSeparator = view;
        this.txtPolicyTopSeparator = view2;
    }

    public static IncludeTicketUsageBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.policy_layout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout == null || (viewA = b.a(view, (i = R.id.txt_policy_bottom_separator))) == null || (viewA2 = b.a(view, (i = R.id.txt_policy_top_separator))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new IncludeTicketUsageBinding((LinearLayout) view, linearLayout, viewA, viewA2);
    }

    public static IncludeTicketUsageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeTicketUsageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_ticket_usage, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
