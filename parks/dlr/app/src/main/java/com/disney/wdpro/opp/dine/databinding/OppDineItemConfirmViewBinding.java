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
public final class OppDineItemConfirmViewBinding implements a {
    public final TextView confirmButtonNo;
    public final TextView confirmButtonYes;
    public final RelativeLayout confirmViewContainer;
    public final View confirmViewSeparator;
    public final TextView confirmViewTitleText;
    private final RelativeLayout rootView;

    private OppDineItemConfirmViewBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, RelativeLayout relativeLayout2, View view, TextView textView3) {
        this.rootView = relativeLayout;
        this.confirmButtonNo = textView;
        this.confirmButtonYes = textView2;
        this.confirmViewContainer = relativeLayout2;
        this.confirmViewSeparator = view;
        this.confirmViewTitleText = textView3;
    }

    public static OppDineItemConfirmViewBinding bind(View view) {
        int i = R.id.confirm_button_no;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.confirm_button_yes;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.confirm_view_separator;
                View viewA = b.a(view, i);
                if (viewA != null) {
                    i = R.id.confirm_view_title_text;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineItemConfirmViewBinding(relativeLayout, textView, textView2, relativeLayout, viewA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineItemConfirmViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineItemConfirmViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_item_confirm_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
