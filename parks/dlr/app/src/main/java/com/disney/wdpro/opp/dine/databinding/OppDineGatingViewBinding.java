package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineGatingViewBinding implements a {
    public final TextView gatingSubtitle1Text;
    public final TextView gatingSubtitle2Text;
    public final TextView oppDineGatingTitleText;
    public final Button reserveDiningCTA;
    private final LinearLayout rootView;

    private OppDineGatingViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, Button button) {
        this.rootView = linearLayout;
        this.gatingSubtitle1Text = textView;
        this.gatingSubtitle2Text = textView2;
        this.oppDineGatingTitleText = textView3;
        this.reserveDiningCTA = button;
    }

    public static OppDineGatingViewBinding bind(View view) {
        int i = R.id.gating_subtitle_1_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.gating_subtitle_2_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_gating_title_text;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.reserve_dining_CTA;
                    Button button = (Button) b.a(view, i);
                    if (button != null) {
                        return new OppDineGatingViewBinding((LinearLayout) view, textView, textView2, textView3, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineGatingViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineGatingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_gating_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
