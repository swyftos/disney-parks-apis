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
public final class DineUiAddOnNotSoFastTitleItemBinding implements a {
    public final TextView dineNotSoFastTitle;
    public final TextView dineNotSoFastWarningIcon;
    private final ConstraintLayout rootView;

    private DineUiAddOnNotSoFastTitleItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.dineNotSoFastTitle = textView;
        this.dineNotSoFastWarningIcon = textView2;
    }

    public static DineUiAddOnNotSoFastTitleItemBinding bind(View view) {
        int i = R.id.dineNotSoFastTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dineNotSoFastWarningIcon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineUiAddOnNotSoFastTitleItemBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnNotSoFastTitleItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnNotSoFastTitleItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_not_so_fast_title_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
