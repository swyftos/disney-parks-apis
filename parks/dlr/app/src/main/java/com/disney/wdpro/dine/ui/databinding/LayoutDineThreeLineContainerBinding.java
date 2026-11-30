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
public final class LayoutDineThreeLineContainerBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvDineDetailThreeLineMiddle;
    public final TextView tvDineDetailThreeLineSubText;

    private LayoutDineThreeLineContainerBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.tvDineDetailThreeLineMiddle = textView;
        this.tvDineDetailThreeLineSubText = textView2;
    }

    public static LayoutDineThreeLineContainerBinding bind(View view) {
        int i = R.id.tv_dine_detail_three_line_middle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_dine_detail_three_line_sub_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new LayoutDineThreeLineContainerBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineThreeLineContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineThreeLineContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_three_line_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
