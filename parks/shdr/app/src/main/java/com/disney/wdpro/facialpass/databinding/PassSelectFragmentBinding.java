package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.OrderSummaryView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassSelectFragmentBinding implements ViewBinding {
    public final Button continueButton;
    public final OrderSummaryView orderSummaryView;
    public final RecyclerView passRecyclerView;
    public final NestedScrollView passScrollView;
    private final RelativeLayout rootView;
    public final View selectPassStartLineView;
    public final TextView selectPassStartTextView;
    public final TextView titleTextView;

    private PassSelectFragmentBinding(RelativeLayout relativeLayout, Button button, OrderSummaryView orderSummaryView, RecyclerView recyclerView, NestedScrollView nestedScrollView, View view, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.continueButton = button;
        this.orderSummaryView = orderSummaryView;
        this.passRecyclerView = recyclerView;
        this.passScrollView = nestedScrollView;
        this.selectPassStartLineView = view;
        this.selectPassStartTextView = textView;
        this.titleTextView = textView2;
    }

    public static PassSelectFragmentBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.continue_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.order_summary_view;
            OrderSummaryView orderSummaryView = (OrderSummaryView) ViewBindings.findChildViewById(view, i);
            if (orderSummaryView != null) {
                i = R.id.pass_recycler_view;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.pass_scroll_view;
                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                    if (nestedScrollView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.select_pass_start_line_view))) != null) {
                        i = R.id.select_pass_start_text_view;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.title_text_view;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new PassSelectFragmentBinding((RelativeLayout) view, button, orderSummaryView, recyclerView, nestedScrollView, viewFindChildViewById, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassSelectFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassSelectFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_select_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
