package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnInfoHeaderBinding implements a {
    public final TextView addOnInfoSubtitle;
    public final TextView addOnInfoTitle;
    private final ConstraintLayout rootView;

    private DineUiAddOnInfoHeaderBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.addOnInfoSubtitle = textView;
        this.addOnInfoTitle = textView2;
    }

    public static DineUiAddOnInfoHeaderBinding bind(View view) {
        int i = R.id.addOnInfoSubtitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.addOnInfoTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineUiAddOnInfoHeaderBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnInfoHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnInfoHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_info_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
