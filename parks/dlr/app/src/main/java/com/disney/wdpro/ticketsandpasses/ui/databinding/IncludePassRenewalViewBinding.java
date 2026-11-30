package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludePassRenewalViewBinding implements a {
    private final LinearLayout rootView;
    public final Button ticketsAndPassesPassRenewalButton;
    public final TextView ticketsAndPassesPassRenewalDetail;
    public final TextView ticketsAndPassesPassRenewalIcon;
    public final LinearLayout ticketsAndPassesPassRenewalInfo;
    public final TextView ticketsAndPassesPassRenewalTitle;
    public final TextView ticketsAndPassesStarText;

    private IncludePassRenewalViewBinding(LinearLayout linearLayout, Button button, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.ticketsAndPassesPassRenewalButton = button;
        this.ticketsAndPassesPassRenewalDetail = textView;
        this.ticketsAndPassesPassRenewalIcon = textView2;
        this.ticketsAndPassesPassRenewalInfo = linearLayout2;
        this.ticketsAndPassesPassRenewalTitle = textView3;
        this.ticketsAndPassesStarText = textView4;
    }

    public static IncludePassRenewalViewBinding bind(View view) {
        int i = R.id.tickets_and_passes_pass_renewal_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.tickets_and_passes_pass_renewal_detail;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tickets_and_passes_pass_renewal_icon;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tickets_and_passes_pass_renewal_info;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.tickets_and_passes_pass_renewal_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tickets_and_passes_star_text;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new IncludePassRenewalViewBinding((LinearLayout) view, button, textView, textView2, linearLayout, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePassRenewalViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePassRenewalViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_pass_renewal_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
