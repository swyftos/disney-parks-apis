package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.custom.FullScreenErrorView;
import com.disney.wdpro.sag.common.custom.OrderListView;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FragmentCheckoutBinding implements a {
    public final TextView checkoutDiscountTitle;
    public final LayoutBreakdownCheckoutConfirmationBinding checkoutPaymentBreakdown;
    public final TextView checkoutTermsAndConditions;
    public final DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerReminder;
    public final DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerRemoved;
    public final View dividerDisneyVisaDisclaimerReminder;
    public final View dividerDisneyVisaDisclaimerRemoved;
    public final FullScreenErrorView errorView;
    public final LayoutScanngoMyBagStoreHeaderBinding headerEmptyBag;
    public final TextView labelTextVisaOfficialCard;
    public final LinearLayout linearMainContainer;
    public final LinearLayout linearVisaOfficialCard;
    public final FrameLayout loader;
    public final NestedScrollView mainLayout;
    public final OrderListView orderListView;
    public final FrameLayout paymentFragmentContainer;
    public final TextView paymentMethodTitleText;
    public final HyperionButton purchaseBtn;
    public final ImageView questionIcon;
    private final FrameLayout rootView;

    private FragmentCheckoutBinding(FrameLayout frameLayout, TextView textView, LayoutBreakdownCheckoutConfirmationBinding layoutBreakdownCheckoutConfirmationBinding, TextView textView2, DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView, DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView2, View view, View view2, FullScreenErrorView fullScreenErrorView, LayoutScanngoMyBagStoreHeaderBinding layoutScanngoMyBagStoreHeaderBinding, TextView textView3, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout2, NestedScrollView nestedScrollView, OrderListView orderListView, FrameLayout frameLayout3, TextView textView4, HyperionButton hyperionButton, ImageView imageView) {
        this.rootView = frameLayout;
        this.checkoutDiscountTitle = textView;
        this.checkoutPaymentBreakdown = layoutBreakdownCheckoutConfirmationBinding;
        this.checkoutTermsAndConditions = textView2;
        this.disneyVisaDiscountDisclaimerReminder = disneyVisaDiscountDisclaimerView;
        this.disneyVisaDiscountDisclaimerRemoved = disneyVisaDiscountDisclaimerView2;
        this.dividerDisneyVisaDisclaimerReminder = view;
        this.dividerDisneyVisaDisclaimerRemoved = view2;
        this.errorView = fullScreenErrorView;
        this.headerEmptyBag = layoutScanngoMyBagStoreHeaderBinding;
        this.labelTextVisaOfficialCard = textView3;
        this.linearMainContainer = linearLayout;
        this.linearVisaOfficialCard = linearLayout2;
        this.loader = frameLayout2;
        this.mainLayout = nestedScrollView;
        this.orderListView = orderListView;
        this.paymentFragmentContainer = frameLayout3;
        this.paymentMethodTitleText = textView4;
        this.purchaseBtn = hyperionButton;
        this.questionIcon = imageView;
    }

    public static FragmentCheckoutBinding bind(View view) {
        View viewA;
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerViewA;
        DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerViewA2;
        View viewA2;
        View viewA3;
        View viewA4;
        NestedScrollView nestedScrollViewA;
        HyperionButton hyperionButtonA;
        int i = R.id.checkoutDiscountTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (viewA = b.a(view, (i = R.id.checkoutPaymentBreakdown))) != null) {
            LayoutBreakdownCheckoutConfirmationBinding layoutBreakdownCheckoutConfirmationBindingBind = LayoutBreakdownCheckoutConfirmationBinding.bind(viewA);
            i = R.id.checkoutTermsAndConditions;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (disneyVisaDiscountDisclaimerViewA = b.a(view, (i = R.id.disneyVisaDiscountDisclaimerReminder))) != null && (disneyVisaDiscountDisclaimerViewA2 = b.a(view, (i = R.id.disneyVisaDiscountDisclaimerRemoved))) != null && (viewA2 = b.a(view, (i = R.id.dividerDisneyVisaDisclaimerReminder))) != null && (viewA3 = b.a(view, (i = R.id.dividerDisneyVisaDisclaimerRemoved))) != null) {
                i = R.id.errorView;
                FullScreenErrorView fullScreenErrorView = (FullScreenErrorView) b.a(view, i);
                if (fullScreenErrorView != null && (viewA4 = b.a(view, (i = R.id.headerEmptyBag))) != null) {
                    LayoutScanngoMyBagStoreHeaderBinding layoutScanngoMyBagStoreHeaderBindingBind = LayoutScanngoMyBagStoreHeaderBinding.bind(viewA4);
                    i = R.id.labelTextVisaOfficialCard;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.linearMainContainer;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.linearVisaOfficialCard;
                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.loader;
                                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                                if (frameLayout != null && (nestedScrollViewA = b.a(view, (i = R.id.mainLayout))) != null) {
                                    i = R.id.orderListView;
                                    OrderListView orderListView = (OrderListView) b.a(view, i);
                                    if (orderListView != null) {
                                        i = R.id.paymentFragmentContainer;
                                        FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                                        if (frameLayout2 != null) {
                                            i = R.id.paymentMethodTitleText;
                                            TextView textView4 = (TextView) b.a(view, i);
                                            if (textView4 != null && (hyperionButtonA = b.a(view, (i = R.id.purchaseBtn))) != null) {
                                                i = R.id.questionIcon;
                                                ImageView imageView = (ImageView) b.a(view, i);
                                                if (imageView != null) {
                                                    return new FragmentCheckoutBinding((FrameLayout) view, textView, layoutBreakdownCheckoutConfirmationBindingBind, textView2, disneyVisaDiscountDisclaimerViewA, disneyVisaDiscountDisclaimerViewA2, viewA2, viewA3, fullScreenErrorView, layoutScanngoMyBagStoreHeaderBindingBind, textView3, linearLayout, linearLayout2, frameLayout, nestedScrollViewA, orderListView, frameLayout2, textView4, hyperionButtonA, imageView);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentCheckoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentCheckoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_checkout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
