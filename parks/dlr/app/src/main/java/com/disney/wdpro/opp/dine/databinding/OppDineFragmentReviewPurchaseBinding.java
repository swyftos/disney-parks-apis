package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.ui.widget.LockableNestedScrollView;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineFragmentReviewPurchaseBinding implements a {
    public final ComposeView halfStackDialog;
    public final OppErrorView oppDineErrorMessageView;
    public final View oppDineReviewPurchaseDisableView;
    public final LockableNestedScrollView oppDineReviewPurchaseScrollView;
    public final Loader oppLoader;
    public final ProgressWheel oppLoaderInCenter;
    public final Loader oppLoaderWhiteBackground;
    public final FrameLayout oppReviewPaymentFragment;
    public final RecyclerView oppReviewPurchaseLowerRecyclerView;
    public final RecyclerView oppReviewPurchaseUpperRecyclerView;
    public final FrameLayout oppReviewRecyclerViewFrame;
    private final ConstraintLayout rootView;

    private OppDineFragmentReviewPurchaseBinding(ConstraintLayout constraintLayout, ComposeView composeView, OppErrorView oppErrorView, View view, LockableNestedScrollView lockableNestedScrollView, Loader loader, ProgressWheel progressWheel, Loader loader2, FrameLayout frameLayout, RecyclerView recyclerView, RecyclerView recyclerView2, FrameLayout frameLayout2) {
        this.rootView = constraintLayout;
        this.halfStackDialog = composeView;
        this.oppDineErrorMessageView = oppErrorView;
        this.oppDineReviewPurchaseDisableView = view;
        this.oppDineReviewPurchaseScrollView = lockableNestedScrollView;
        this.oppLoader = loader;
        this.oppLoaderInCenter = progressWheel;
        this.oppLoaderWhiteBackground = loader2;
        this.oppReviewPaymentFragment = frameLayout;
        this.oppReviewPurchaseLowerRecyclerView = recyclerView;
        this.oppReviewPurchaseUpperRecyclerView = recyclerView2;
        this.oppReviewRecyclerViewFrame = frameLayout2;
    }

    public static OppDineFragmentReviewPurchaseBinding bind(View view) {
        View viewA;
        LockableNestedScrollView lockableNestedScrollViewA;
        Loader loaderA;
        ProgressWheel progressWheelA;
        Loader loaderA2;
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        int i = R.id.half_stack_dialog;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null) {
            i = R.id.opp_dine_error_message_view;
            OppErrorView oppErrorView = (OppErrorView) b.a(view, i);
            if (oppErrorView != null && (viewA = b.a(view, (i = R.id.opp_dine_review_purchase_disable_view))) != null && (lockableNestedScrollViewA = b.a(view, (i = R.id.opp_dine_review_purchase_scroll_view))) != null && (loaderA = b.a(view, (i = R.id.opp_loader))) != null && (progressWheelA = b.a(view, (i = R.id.opp_loader_in_center))) != null && (loaderA2 = b.a(view, (i = R.id.opp_loader_white_background))) != null) {
                i = R.id.opp_review_payment_fragment;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.opp_review_purchase_lower_recycler_view))) != null && (recyclerViewA2 = b.a(view, (i = R.id.opp_review_purchase_upper_recycler_view))) != null) {
                    i = R.id.opp_review_recycler_view_frame;
                    FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                    if (frameLayout2 != null) {
                        return new OppDineFragmentReviewPurchaseBinding((ConstraintLayout) view, composeViewA, oppErrorView, viewA, lockableNestedScrollViewA, loaderA, progressWheelA, loaderA2, frameLayout, recyclerViewA, recyclerViewA2, frameLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineFragmentReviewPurchaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineFragmentReviewPurchaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_fragment_review_purchase, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
