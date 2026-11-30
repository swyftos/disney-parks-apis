package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemWarningMessageBinding implements a {
    public final View headerTopLine;
    private final LinearLayout rootView;
    public final TextView textViewAlertDescription;

    private ItemWarningMessageBinding(LinearLayout linearLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.headerTopLine = view;
        this.textViewAlertDescription = textView;
    }

    public static ItemWarningMessageBinding bind(View view) {
        int i = R.id.header_top_line;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.text_view_alert_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItemWarningMessageBinding((LinearLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemWarningMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemWarningMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_warning_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
