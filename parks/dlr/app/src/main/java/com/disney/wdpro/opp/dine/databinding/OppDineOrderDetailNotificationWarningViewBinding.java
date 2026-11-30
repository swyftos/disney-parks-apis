package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailNotificationWarningViewBinding implements a {
    public final TextView oppDineOrderNotificationCta;
    public final TextView oppDineOrderNotificationIcon;
    public final TextView oppDineOrderNotificationTitle;
    private final RelativeLayout rootView;

    private OppDineOrderDetailNotificationWarningViewBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.oppDineOrderNotificationCta = textView;
        this.oppDineOrderNotificationIcon = textView2;
        this.oppDineOrderNotificationTitle = textView3;
    }

    public static OppDineOrderDetailNotificationWarningViewBinding bind(View view) {
        int i = R.id.opp_dine_order_notification_cta;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_order_notification_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_order_notification_title;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new OppDineOrderDetailNotificationWarningViewBinding((RelativeLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailNotificationWarningViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailNotificationWarningViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_notification_warning_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
