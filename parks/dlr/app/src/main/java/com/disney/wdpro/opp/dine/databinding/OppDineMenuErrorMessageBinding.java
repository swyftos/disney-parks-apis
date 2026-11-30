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
public final class OppDineMenuErrorMessageBinding implements a {
    public final TextView oppDineMenuWarnButton;
    public final TextView oppDineMenuWarnIcon;
    public final TextView oppDineMenuWarnText;
    public final TextView oppDineMenuWarnTitle;
    private final LinearLayout rootView;

    private OppDineMenuErrorMessageBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.oppDineMenuWarnButton = textView;
        this.oppDineMenuWarnIcon = textView2;
        this.oppDineMenuWarnText = textView3;
        this.oppDineMenuWarnTitle = textView4;
    }

    public static OppDineMenuErrorMessageBinding bind(View view) {
        int i = R.id.opp_dine_menu_warn_button;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_menu_warn_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_menu_warn_text;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.opp_dine_menu_warn_title;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        return new OppDineMenuErrorMessageBinding((LinearLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuErrorMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuErrorMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_error_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
