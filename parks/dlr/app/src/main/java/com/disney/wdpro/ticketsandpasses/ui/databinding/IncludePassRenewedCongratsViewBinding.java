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
public final class IncludePassRenewedCongratsViewBinding implements a {
    private final LinearLayout rootView;
    public final TextView ticketsAndPassesPassRenewalIcon;
    public final TextView txtPassRenewedCongratsDetail;
    public final TextView txtPassRenewedCongratsTitle;

    private IncludePassRenewedCongratsViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.ticketsAndPassesPassRenewalIcon = textView;
        this.txtPassRenewedCongratsDetail = textView2;
        this.txtPassRenewedCongratsTitle = textView3;
    }

    public static IncludePassRenewedCongratsViewBinding bind(View view) {
        int i = R.id.tickets_and_passes_pass_renewal_icon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_pass_renewed_congrats_detail;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.txt_pass_renewed_congrats_title;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new IncludePassRenewedCongratsViewBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePassRenewedCongratsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePassRenewedCongratsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_pass_renewed_congrats_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
