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
public final class OppDineMenuSpecialEventLayoutBinding implements a {
    private final LinearLayout rootView;
    public final TextView specialEventCopyHeader;
    public final TextView specialEventCopySummary;

    private OppDineMenuSpecialEventLayoutBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.specialEventCopyHeader = textView;
        this.specialEventCopySummary = textView2;
    }

    public static OppDineMenuSpecialEventLayoutBinding bind(View view) {
        int i = R.id.specialEventCopyHeader;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.specialEventCopySummary;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineMenuSpecialEventLayoutBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuSpecialEventLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuSpecialEventLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_special_event_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
