package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansLandingLinkPlansBinding implements a {
    public final Button linkToAccountBtn;
    public final TextView missingReservationContent;
    public final TextView noPlansContent;
    public final TextView noPlansHeader;
    private final LinearLayout rootView;

    private MyPlansLandingLinkPlansBinding(LinearLayout linearLayout, Button button, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.linkToAccountBtn = button;
        this.missingReservationContent = textView;
        this.noPlansContent = textView2;
        this.noPlansHeader = textView3;
    }

    public static MyPlansLandingLinkPlansBinding bind(View view) {
        int i = R.id.link_to_account_btn;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.missing_reservation_content;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.no_plans_content;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.no_plans_header;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new MyPlansLandingLinkPlansBinding((LinearLayout) view, button, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyPlansLandingLinkPlansBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyPlansLandingLinkPlansBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.my_plans_landing_link_plans, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
