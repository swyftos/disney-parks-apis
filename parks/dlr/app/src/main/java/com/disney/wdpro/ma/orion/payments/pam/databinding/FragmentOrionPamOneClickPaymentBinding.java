package com.disney.wdpro.ma.orion.payments.pam.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.CustomNestedScrollView;
import com.disney.wdpro.ma.orion.payments.pam.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class FragmentOrionPamOneClickPaymentBinding implements a {
    public final ImageView backBT;
    public final CustomNestedScrollView checkoutContentContainerSv;
    public final LayoutOrionPamOneClickCheckoutScreenBinding checkoutIncludedLayout;
    public final LinearLayoutCompat paymentSheetContainerMotionLayout;
    public final TextSwitcher paymentSheetTitle;
    public final VistaRadialLoader processingPaymentLoader;
    public final FrameLayout processingPaymentOverlay;
    private final FrameLayout rootView;
    public final RecyclerView termsAndConditionsRv;
    public final View titleDivider;

    private FragmentOrionPamOneClickPaymentBinding(FrameLayout frameLayout, ImageView imageView, CustomNestedScrollView customNestedScrollView, LayoutOrionPamOneClickCheckoutScreenBinding layoutOrionPamOneClickCheckoutScreenBinding, LinearLayoutCompat linearLayoutCompat, TextSwitcher textSwitcher, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout2, RecyclerView recyclerView, View view) {
        this.rootView = frameLayout;
        this.backBT = imageView;
        this.checkoutContentContainerSv = customNestedScrollView;
        this.checkoutIncludedLayout = layoutOrionPamOneClickCheckoutScreenBinding;
        this.paymentSheetContainerMotionLayout = linearLayoutCompat;
        this.paymentSheetTitle = textSwitcher;
        this.processingPaymentLoader = vistaRadialLoader;
        this.processingPaymentOverlay = frameLayout2;
        this.termsAndConditionsRv = recyclerView;
        this.titleDivider = view;
    }

    public static FragmentOrionPamOneClickPaymentBinding bind(View view) {
        CustomNestedScrollView customNestedScrollViewA;
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        RecyclerView recyclerViewA;
        View viewA2;
        int i = R.id.backBT;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (customNestedScrollViewA = b.a(view, (i = R.id.checkoutContentContainerSv))) != null && (viewA = b.a(view, (i = R.id.checkoutIncludedLayout))) != null) {
            LayoutOrionPamOneClickCheckoutScreenBinding layoutOrionPamOneClickCheckoutScreenBindingBind = LayoutOrionPamOneClickCheckoutScreenBinding.bind(viewA);
            i = R.id.paymentSheetContainerMotionLayout;
            LinearLayoutCompat linearLayoutCompatA = b.a(view, i);
            if (linearLayoutCompatA != null) {
                i = R.id.paymentSheetTitle;
                TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
                if (textSwitcher != null && (vistaRadialLoaderA = b.a(view, (i = R.id.processingPaymentLoader))) != null) {
                    i = R.id.processingPaymentOverlay;
                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                    if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.termsAndConditionsRv))) != null && (viewA2 = b.a(view, (i = R.id.titleDivider))) != null) {
                        return new FragmentOrionPamOneClickPaymentBinding((FrameLayout) view, imageView, customNestedScrollViewA, layoutOrionPamOneClickCheckoutScreenBindingBind, linearLayoutCompatA, textSwitcher, vistaRadialLoaderA, frameLayout, recyclerViewA, viewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionPamOneClickPaymentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionPamOneClickPaymentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_pam_one_click_payment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
