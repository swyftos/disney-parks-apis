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
public final class DineUiHeaderWithDescriptionWithValueItemBinding implements a {
    public final ConstraintLayout constraintLayout3;
    private final ConstraintLayout rootView;
    public final TextView tvDeduction;
    public final TextView tvDescription;
    public final TextView tvHeader;

    private DineUiHeaderWithDescriptionWithValueItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.constraintLayout3 = constraintLayout2;
        this.tvDeduction = textView;
        this.tvDescription = textView2;
        this.tvHeader = textView3;
    }

    public static DineUiHeaderWithDescriptionWithValueItemBinding bind(View view) {
        int i = R.id.constraintLayout3;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.tv_deduction;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tv_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_header;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new DineUiHeaderWithDescriptionWithValueItemBinding((ConstraintLayout) view, constraintLayoutA, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiHeaderWithDescriptionWithValueItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiHeaderWithDescriptionWithValueItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_header_with_description_with_value_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
