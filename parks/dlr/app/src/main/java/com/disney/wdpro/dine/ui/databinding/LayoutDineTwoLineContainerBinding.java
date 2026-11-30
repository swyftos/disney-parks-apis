package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineTwoLineContainerBinding implements a {
    public final TextView dineDetailTwoLineText;
    public final TextView dineDetailTwoLineTitle;
    private final LinearLayout rootView;

    private LayoutDineTwoLineContainerBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.dineDetailTwoLineText = textView;
        this.dineDetailTwoLineTitle = textView2;
    }

    public static LayoutDineTwoLineContainerBinding bind(View view) {
        int i = R.id.dine_detail_two_line_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dine_detail_two_line_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new LayoutDineTwoLineContainerBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineTwoLineContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineTwoLineContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_two_line_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
