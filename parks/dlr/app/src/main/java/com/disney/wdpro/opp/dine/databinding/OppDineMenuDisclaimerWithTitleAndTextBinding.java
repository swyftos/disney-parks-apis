package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuDisclaimerWithTitleAndTextBinding implements a {
    public final View divider;
    public final TextView oppDisclaimerText;
    public final TextView oppDisclaimerTitle;
    private final ConstraintLayout rootView;

    private OppDineMenuDisclaimerWithTitleAndTextBinding(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.oppDisclaimerText = textView;
        this.oppDisclaimerTitle = textView2;
    }

    public static OppDineMenuDisclaimerWithTitleAndTextBinding bind(View view) {
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.opp_disclaimer_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.opp_disclaimer_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineMenuDisclaimerWithTitleAndTextBinding((ConstraintLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuDisclaimerWithTitleAndTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuDisclaimerWithTitleAndTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_disclaimer_with_title_and_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
