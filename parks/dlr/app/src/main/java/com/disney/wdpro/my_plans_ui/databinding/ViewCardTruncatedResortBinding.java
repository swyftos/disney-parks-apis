package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewCardTruncatedResortBinding implements a {
    private final LinearLayout rootView;
    public final TextView tvResortName;

    private ViewCardTruncatedResortBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.tvResortName = textView;
    }

    public static ViewCardTruncatedResortBinding bind(View view) {
        int i = R.id.tv_resort_name;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ViewCardTruncatedResortBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewCardTruncatedResortBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCardTruncatedResortBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_card_truncated_resort, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
