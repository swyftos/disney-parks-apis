package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeTicketsAndPassesFooterViewBinding implements a {
    private final LinearLayout rootView;
    public final LinearLayout ticketsAndPassesFinePrintLayout;
    public final LinearLayout ticketsAndPassesPolicyInfoLayout;
    public final TextView txtFinePrint;
    public final View txtPolicyBottomSeparator;
    public final TextView txtPolicyContent;
    public final TextView txtPolicyTitle;
    public final View txtPolicyTopSeparator;

    private IncludeTicketsAndPassesFooterViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, View view, TextView textView2, TextView textView3, View view2) {
        this.rootView = linearLayout;
        this.ticketsAndPassesFinePrintLayout = linearLayout2;
        this.ticketsAndPassesPolicyInfoLayout = linearLayout3;
        this.txtFinePrint = textView;
        this.txtPolicyBottomSeparator = view;
        this.txtPolicyContent = textView2;
        this.txtPolicyTitle = textView3;
        this.txtPolicyTopSeparator = view2;
    }

    public static IncludeTicketsAndPassesFooterViewBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.tickets_and_passes_fine_print_layout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.tickets_and_passes_policy_info_layout;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null) {
                i = R.id.txt_fine_print;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (viewA = b.a(view, (i = R.id.txt_policy_bottom_separator))) != null) {
                    i = R.id.txt_policy_content;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.txt_policy_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null && (viewA2 = b.a(view, (i = R.id.txt_policy_top_separator))) != null) {
                            return new IncludeTicketsAndPassesFooterViewBinding((LinearLayout) view, linearLayout, linearLayout2, textView, viewA, textView2, textView3, viewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeTicketsAndPassesFooterViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeTicketsAndPassesFooterViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_tickets_and_passes_footer_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
