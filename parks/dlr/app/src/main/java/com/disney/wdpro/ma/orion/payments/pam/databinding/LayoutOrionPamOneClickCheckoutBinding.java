package com.disney.wdpro.ma.orion.payments.pam.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.payments.pam.R;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class LayoutOrionPamOneClickCheckoutBinding implements a {
    public final LinearLayoutCompat checkoutView;
    public final View contactInfoDivider;
    public final TextView contactInfoTitleTv;
    public final ComposeView errorComposedView;
    public final TextView guestEmailTv;
    public final ConstraintLayout layoutCheckoutView;
    public final View legalDivider;
    public final TextView legalTermsTv;
    public final FrameLayout oneClickPurchaseFragment;
    public final View priceBreakDownDivider;
    public final MAHyperionButton purchaseButton;
    private final ConstraintLayout rootView;
    public final MAIconWithTextCompoundView sponsoredCardView;
    public final LinearLayoutCompat subTotalContainer;
    public final TextView subTotalTv;
    public final TextView subTotalValueTv;
    public final RecyclerView supportedCardList;
    public final LinearLayoutCompat taxContainer;
    public final TextView taxLabelTv;
    public final TextView taxValueTv;
    public final LinearLayoutCompat totalContainer;
    public final TextView totalLabelTv;
    public final TextView totalValueTv;
    public final MAWarningView warningCompoundView;

    private LayoutOrionPamOneClickCheckoutBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, View view, TextView textView, ComposeView composeView, TextView textView2, ConstraintLayout constraintLayout2, View view2, TextView textView3, FrameLayout frameLayout, View view3, MAHyperionButton mAHyperionButton, MAIconWithTextCompoundView mAIconWithTextCompoundView, LinearLayoutCompat linearLayoutCompat2, TextView textView4, TextView textView5, RecyclerView recyclerView, LinearLayoutCompat linearLayoutCompat3, TextView textView6, TextView textView7, LinearLayoutCompat linearLayoutCompat4, TextView textView8, TextView textView9, MAWarningView mAWarningView) {
        this.rootView = constraintLayout;
        this.checkoutView = linearLayoutCompat;
        this.contactInfoDivider = view;
        this.contactInfoTitleTv = textView;
        this.errorComposedView = composeView;
        this.guestEmailTv = textView2;
        this.layoutCheckoutView = constraintLayout2;
        this.legalDivider = view2;
        this.legalTermsTv = textView3;
        this.oneClickPurchaseFragment = frameLayout;
        this.priceBreakDownDivider = view3;
        this.purchaseButton = mAHyperionButton;
        this.sponsoredCardView = mAIconWithTextCompoundView;
        this.subTotalContainer = linearLayoutCompat2;
        this.subTotalTv = textView4;
        this.subTotalValueTv = textView5;
        this.supportedCardList = recyclerView;
        this.taxContainer = linearLayoutCompat3;
        this.taxLabelTv = textView6;
        this.taxValueTv = textView7;
        this.totalContainer = linearLayoutCompat4;
        this.totalLabelTv = textView8;
        this.totalValueTv = textView9;
        this.warningCompoundView = mAWarningView;
    }

    public static LayoutOrionPamOneClickCheckoutBinding bind(View view) {
        View viewA;
        ComposeView composeViewA;
        View viewA2;
        MAHyperionButton mAHyperionButtonA;
        MAIconWithTextCompoundView mAIconWithTextCompoundViewA;
        LinearLayoutCompat linearLayoutCompatA;
        RecyclerView recyclerViewA;
        LinearLayoutCompat linearLayoutCompatA2;
        LinearLayoutCompat linearLayoutCompatA3;
        MAWarningView mAWarningViewA;
        int i = R.id.checkoutView;
        LinearLayoutCompat linearLayoutCompatA4 = b.a(view, i);
        if (linearLayoutCompatA4 != null && (viewA = b.a(view, (i = R.id.contactInfoDivider))) != null) {
            i = R.id.contactInfoTitleTv;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (composeViewA = b.a(view, (i = R.id.errorComposedView))) != null) {
                i = R.id.guestEmailTv;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.legalDivider;
                    View viewA3 = b.a(view, i);
                    if (viewA3 != null) {
                        i = R.id.legalTermsTv;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.oneClickPurchaseFragment;
                            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                            if (frameLayout != null && (viewA2 = b.a(view, (i = R.id.priceBreakDownDivider))) != null && (mAHyperionButtonA = b.a(view, (i = R.id.purchase_button))) != null && (mAIconWithTextCompoundViewA = b.a(view, (i = R.id.sponsoredCardView))) != null && (linearLayoutCompatA = b.a(view, (i = R.id.subTotalContainer))) != null) {
                                i = R.id.subTotalTv;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.subTotalValueTv;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null && (recyclerViewA = b.a(view, (i = R.id.supportedCardList))) != null && (linearLayoutCompatA2 = b.a(view, (i = R.id.taxContainer))) != null) {
                                        i = R.id.taxLabelTv;
                                        TextView textView6 = (TextView) b.a(view, i);
                                        if (textView6 != null) {
                                            i = R.id.taxValueTv;
                                            TextView textView7 = (TextView) b.a(view, i);
                                            if (textView7 != null && (linearLayoutCompatA3 = b.a(view, (i = R.id.totalContainer))) != null) {
                                                i = R.id.totalLabelTv;
                                                TextView textView8 = (TextView) b.a(view, i);
                                                if (textView8 != null) {
                                                    i = R.id.totalValueTv;
                                                    TextView textView9 = (TextView) b.a(view, i);
                                                    if (textView9 != null && (mAWarningViewA = b.a(view, (i = R.id.warningCompoundView))) != null) {
                                                        return new LayoutOrionPamOneClickCheckoutBinding(constraintLayout, linearLayoutCompatA4, viewA, textView, composeViewA, textView2, constraintLayout, viewA3, textView3, frameLayout, viewA2, mAHyperionButtonA, mAIconWithTextCompoundViewA, linearLayoutCompatA, textView4, textView5, recyclerViewA, linearLayoutCompatA2, textView6, textView7, linearLayoutCompatA3, textView8, textView9, mAWarningViewA);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutOrionPamOneClickCheckoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutOrionPamOneClickCheckoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_orion_pam_one_click_checkout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
