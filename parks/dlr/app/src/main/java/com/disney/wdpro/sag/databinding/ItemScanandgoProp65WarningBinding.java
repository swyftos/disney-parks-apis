package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItemScanandgoProp65WarningBinding implements a {
    public final TextView prop65WarningCta;
    public final View prop65WarningDivider;
    private final ConstraintLayout rootView;

    private ItemScanandgoProp65WarningBinding(ConstraintLayout constraintLayout, TextView textView, View view) {
        this.rootView = constraintLayout;
        this.prop65WarningCta = textView;
        this.prop65WarningDivider = view;
    }

    public static ItemScanandgoProp65WarningBinding bind(View view) {
        View viewA;
        int i = R.id.prop65_warning_cta;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (viewA = b.a(view, (i = R.id.prop65_warning_divider))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemScanandgoProp65WarningBinding((ConstraintLayout) view, textView, viewA);
    }

    public static ItemScanandgoProp65WarningBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemScanandgoProp65WarningBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_scanandgo_prop_65_warning, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
