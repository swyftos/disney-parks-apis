package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineArrivalWindowsOrderLimitReachedFragmentBinding implements a {
    public final TextView oppDineErrorMsgText;
    public final TextView oppDineErrorMsgTitle;
    public final LinearLayout oppDineErrorStateContainer;
    private final LinearLayout rootView;

    private OppDineArrivalWindowsOrderLimitReachedFragmentBinding(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.oppDineErrorMsgText = textView;
        this.oppDineErrorMsgTitle = textView2;
        this.oppDineErrorStateContainer = linearLayout2;
    }

    public static OppDineArrivalWindowsOrderLimitReachedFragmentBinding bind(View view) {
        int i = R.id.opp_dine_error_msg_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_error_msg_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new OppDineArrivalWindowsOrderLimitReachedFragmentBinding(linearLayout, textView, textView2, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineArrivalWindowsOrderLimitReachedFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineArrivalWindowsOrderLimitReachedFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_arrival_windows_order_limit_reached_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
