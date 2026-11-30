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
public final class DineUiConfirmConflictItemBinding implements a {
    public final ConflictItemBinding conflictItem;
    public final TextView conflictMessage;
    private final LinearLayout rootView;

    private DineUiConfirmConflictItemBinding(LinearLayout linearLayout, ConflictItemBinding conflictItemBinding, TextView textView) {
        this.rootView = linearLayout;
        this.conflictItem = conflictItemBinding;
        this.conflictMessage = textView;
    }

    public static DineUiConfirmConflictItemBinding bind(View view) {
        int i = R.id.conflictItem;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ConflictItemBinding conflictItemBindingBind = ConflictItemBinding.bind(viewA);
            int i2 = R.id.conflictMessage;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new DineUiConfirmConflictItemBinding((LinearLayout) view, conflictItemBindingBind, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiConfirmConflictItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiConfirmConflictItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_confirm_conflict_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
