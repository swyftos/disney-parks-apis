package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.OrderSummaryView;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RealNamePassSelectActivityBinding implements ViewBinding {
    public final FrameLayout fragmentContainer;
    public final OrderSummaryView orderSummaryView;
    public final Loader passSelectLoader;
    private final LinearLayout rootView;
    public final TextView titleTextView;

    private RealNamePassSelectActivityBinding(LinearLayout linearLayout, FrameLayout frameLayout, OrderSummaryView orderSummaryView, Loader loader, TextView textView) {
        this.rootView = linearLayout;
        this.fragmentContainer = frameLayout;
        this.orderSummaryView = orderSummaryView;
        this.passSelectLoader = loader;
        this.titleTextView = textView;
    }

    public static RealNamePassSelectActivityBinding bind(View view) {
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.order_summary_view;
            OrderSummaryView orderSummaryView = (OrderSummaryView) ViewBindings.findChildViewById(view, i);
            if (orderSummaryView != null) {
                i = R.id.pass_select_loader;
                Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
                if (loader != null) {
                    i = R.id.title_text_view;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new RealNamePassSelectActivityBinding((LinearLayout) view, frameLayout, orderSummaryView, loader, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RealNamePassSelectActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RealNamePassSelectActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.real_name_pass_select_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
