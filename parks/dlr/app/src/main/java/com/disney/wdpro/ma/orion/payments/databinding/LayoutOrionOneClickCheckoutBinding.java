package com.disney.wdpro.ma.orion.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class LayoutOrionOneClickCheckoutBinding implements a {
    public final MAIconWithTextCompoundView cardOnFileCompoundView;
    public final View cardOnFileDivider;
    public final TextView cardOnFileTitleTv;
    public final View contactInfoDivider;
    public final TextView contactInfoTitleTv;
    public final TextView guestEmailTv;
    public final LinearLayoutCompat layoutCheckoutView;
    public final Space legalSpace;
    public final TextView legalTermsTv;
    public final FrameLayout oneClickPurchaseFragment;
    public final View priceBreakDownDivider;
    private final LinearLayoutCompat rootView;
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
    public final TextView useDifferentPaymentMethodButton;
    public final MAWarningView warningCompoundView;

    private LayoutOrionOneClickCheckoutBinding(LinearLayoutCompat linearLayoutCompat, MAIconWithTextCompoundView mAIconWithTextCompoundView, View view, TextView textView, View view2, TextView textView2, TextView textView3, LinearLayoutCompat linearLayoutCompat2, Space space, TextView textView4, FrameLayout frameLayout, View view3, MAIconWithTextCompoundView mAIconWithTextCompoundView2, LinearLayoutCompat linearLayoutCompat3, TextView textView5, TextView textView6, RecyclerView recyclerView, LinearLayoutCompat linearLayoutCompat4, TextView textView7, TextView textView8, LinearLayoutCompat linearLayoutCompat5, TextView textView9, TextView textView10, TextView textView11, MAWarningView mAWarningView) {
        this.rootView = linearLayoutCompat;
        this.cardOnFileCompoundView = mAIconWithTextCompoundView;
        this.cardOnFileDivider = view;
        this.cardOnFileTitleTv = textView;
        this.contactInfoDivider = view2;
        this.contactInfoTitleTv = textView2;
        this.guestEmailTv = textView3;
        this.layoutCheckoutView = linearLayoutCompat2;
        this.legalSpace = space;
        this.legalTermsTv = textView4;
        this.oneClickPurchaseFragment = frameLayout;
        this.priceBreakDownDivider = view3;
        this.sponsoredCardView = mAIconWithTextCompoundView2;
        this.subTotalContainer = linearLayoutCompat3;
        this.subTotalTv = textView5;
        this.subTotalValueTv = textView6;
        this.supportedCardList = recyclerView;
        this.taxContainer = linearLayoutCompat4;
        this.taxLabelTv = textView7;
        this.taxValueTv = textView8;
        this.totalContainer = linearLayoutCompat5;
        this.totalLabelTv = textView9;
        this.totalValueTv = textView10;
        this.useDifferentPaymentMethodButton = textView11;
        this.warningCompoundView = mAWarningView;
    }

    public static LayoutOrionOneClickCheckoutBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        MAIconWithTextCompoundView mAIconWithTextCompoundViewA;
        LinearLayoutCompat linearLayoutCompatA;
        RecyclerView recyclerViewA;
        LinearLayoutCompat linearLayoutCompatA2;
        LinearLayoutCompat linearLayoutCompatA3;
        MAWarningView mAWarningViewA;
        int i = R.id.cardOnFileCompoundView;
        MAIconWithTextCompoundView mAIconWithTextCompoundViewA2 = b.a(view, i);
        if (mAIconWithTextCompoundViewA2 != null && (viewA = b.a(view, (i = R.id.cardOnFileDivider))) != null) {
            i = R.id.cardOnFileTitleTv;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA2 = b.a(view, (i = R.id.contactInfoDivider))) != null) {
                i = R.id.contactInfoTitleTv;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.guestEmailTv;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
                        i = R.id.legalSpace;
                        Space space = (Space) b.a(view, i);
                        if (space != null) {
                            i = R.id.legalTermsTv;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.oneClickPurchaseFragment;
                                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                                if (frameLayout != null && (viewA3 = b.a(view, (i = R.id.priceBreakDownDivider))) != null && (mAIconWithTextCompoundViewA = b.a(view, (i = R.id.sponsoredCardView))) != null && (linearLayoutCompatA = b.a(view, (i = R.id.subTotalContainer))) != null) {
                                    i = R.id.subTotalTv;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.subTotalValueTv;
                                        TextView textView6 = (TextView) b.a(view, i);
                                        if (textView6 != null && (recyclerViewA = b.a(view, (i = R.id.supportedCardList))) != null && (linearLayoutCompatA2 = b.a(view, (i = R.id.taxContainer))) != null) {
                                            i = R.id.taxLabelTv;
                                            TextView textView7 = (TextView) b.a(view, i);
                                            if (textView7 != null) {
                                                i = R.id.taxValueTv;
                                                TextView textView8 = (TextView) b.a(view, i);
                                                if (textView8 != null && (linearLayoutCompatA3 = b.a(view, (i = R.id.totalContainer))) != null) {
                                                    i = R.id.totalLabelTv;
                                                    TextView textView9 = (TextView) b.a(view, i);
                                                    if (textView9 != null) {
                                                        i = R.id.totalValueTv;
                                                        TextView textView10 = (TextView) b.a(view, i);
                                                        if (textView10 != null) {
                                                            i = R.id.useDifferentPaymentMethodButton;
                                                            TextView textView11 = (TextView) b.a(view, i);
                                                            if (textView11 != null && (mAWarningViewA = b.a(view, (i = R.id.warningCompoundView))) != null) {
                                                                return new LayoutOrionOneClickCheckoutBinding(linearLayoutCompat, mAIconWithTextCompoundViewA2, viewA, textView, viewA2, textView2, textView3, linearLayoutCompat, space, textView4, frameLayout, viewA3, mAIconWithTextCompoundViewA, linearLayoutCompatA, textView5, textView6, recyclerViewA, linearLayoutCompatA2, textView7, textView8, linearLayoutCompatA3, textView9, textView10, textView11, mAWarningViewA);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutOrionOneClickCheckoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutOrionOneClickCheckoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_orion_one_click_checkout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
