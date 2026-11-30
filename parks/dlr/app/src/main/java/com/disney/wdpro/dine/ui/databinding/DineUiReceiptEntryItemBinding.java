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
public final class DineUiReceiptEntryItemBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView tvAmount;
    public final TextView tvEntryDescription;

    private DineUiReceiptEntryItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.tvAmount = textView;
        this.tvEntryDescription = textView2;
    }

    public static DineUiReceiptEntryItemBinding bind(View view) {
        int i = R.id.tv_amount;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_entry_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineUiReceiptEntryItemBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiReceiptEntryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReceiptEntryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_receipt_entry_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
