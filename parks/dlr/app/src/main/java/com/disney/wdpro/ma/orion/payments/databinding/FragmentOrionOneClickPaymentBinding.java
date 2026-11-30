package com.disney.wdpro.ma.orion.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class FragmentOrionOneClickPaymentBinding implements a {
    public final NestedScrollView checkoutContentContainerSv;
    public final LayoutOrionOneClickCheckoutScreenBinding checkoutIncludedLayout;
    public final LinearLayoutCompat paymentSheetContainerMotionLayout;
    public final TextSwitcher paymentSheetTitle;
    public final VistaRadialLoader processingPaymentLoader;
    public final FrameLayout processingPaymentOverlay;
    private final FrameLayout rootView;
    public final RecyclerView termsAndConditionsRv;
    public final View titleDivider;

    private FragmentOrionOneClickPaymentBinding(FrameLayout frameLayout, NestedScrollView nestedScrollView, LayoutOrionOneClickCheckoutScreenBinding layoutOrionOneClickCheckoutScreenBinding, LinearLayoutCompat linearLayoutCompat, TextSwitcher textSwitcher, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout2, RecyclerView recyclerView, View view) {
        this.rootView = frameLayout;
        this.checkoutContentContainerSv = nestedScrollView;
        this.checkoutIncludedLayout = layoutOrionOneClickCheckoutScreenBinding;
        this.paymentSheetContainerMotionLayout = linearLayoutCompat;
        this.paymentSheetTitle = textSwitcher;
        this.processingPaymentLoader = vistaRadialLoader;
        this.processingPaymentOverlay = frameLayout2;
        this.termsAndConditionsRv = recyclerView;
        this.titleDivider = view;
    }

    public static FragmentOrionOneClickPaymentBinding bind(View view) {
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        RecyclerView recyclerViewA;
        View viewA2;
        int i = R.id.checkoutContentContainerSv;
        NestedScrollView nestedScrollViewA = b.a(view, i);
        if (nestedScrollViewA != null && (viewA = b.a(view, (i = R.id.checkoutIncludedLayout))) != null) {
            LayoutOrionOneClickCheckoutScreenBinding layoutOrionOneClickCheckoutScreenBindingBind = LayoutOrionOneClickCheckoutScreenBinding.bind(viewA);
            i = R.id.paymentSheetContainerMotionLayout;
            LinearLayoutCompat linearLayoutCompatA = b.a(view, i);
            if (linearLayoutCompatA != null) {
                i = R.id.paymentSheetTitle;
                TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
                if (textSwitcher != null && (vistaRadialLoaderA = b.a(view, (i = R.id.processingPaymentLoader))) != null) {
                    i = R.id.processingPaymentOverlay;
                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                    if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.termsAndConditionsRv))) != null && (viewA2 = b.a(view, (i = R.id.titleDivider))) != null) {
                        return new FragmentOrionOneClickPaymentBinding((FrameLayout) view, nestedScrollViewA, layoutOrionOneClickCheckoutScreenBindingBind, linearLayoutCompatA, textSwitcher, vistaRadialLoaderA, frameLayout, recyclerViewA, viewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionOneClickPaymentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionOneClickPaymentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_one_click_payment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
