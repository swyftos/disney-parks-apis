package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.ui.widget.CurvedFacilityHeader;
import com.disney.wdpro.opp.dine.ui.widget.CurvedHeaderView;
import com.disney.wdpro.opp.dine.ui.widget.LockableNestedScrollView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCollapsibleView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailCtaView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailNotificationWarningView;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailFragmentBinding implements a {
    public final View oppDineAnimGradientFade;
    public final Guideline oppDineCurvedHeaderAnimGuideline;
    public final OppErrorView oppDineErrorMessageView;
    public final OrderDetailCollapsibleView oppDineOrderDetailCollapsibleView;
    public final LinearLayout oppDineOrderDetailContainer;
    public final OrderDetailCtaView oppDineOrderDetailCtaView;
    public final CurvedFacilityHeader oppDineOrderDetailCurvedFacilityHeader;
    public final View oppDineOrderDetailDisableView;
    public final Loader oppDineOrderDetailLoader;
    public final LockableNestedScrollView oppDineOrderDetailLockableNestedScrollView;
    public final OrderDetailNotificationWarningView oppDineOrderDetailNotificationWarning;
    public final ConstraintLayout oppDineOrderDetailRootLayout;
    public final OrderDetailStatusView oppDineOrderDetailStatusView;
    public final RecyclerView oppDineOrderDetailSummaryRecyclerView;
    public final Guideline oppDineReadyForPickupAnimGuideline;
    public final CurvedHeaderView oppDineReadyForPickupHeaderAnimView;
    public final PtrDisneyContainer pullToRefreshContainer;
    private final PtrDisneyContainer rootView;
    public final ComposeView wasabiFoodPodInlineQrCompose;

    private OppDineOrderDetailFragmentBinding(PtrDisneyContainer ptrDisneyContainer, View view, Guideline guideline, OppErrorView oppErrorView, OrderDetailCollapsibleView orderDetailCollapsibleView, LinearLayout linearLayout, OrderDetailCtaView orderDetailCtaView, CurvedFacilityHeader curvedFacilityHeader, View view2, Loader loader, LockableNestedScrollView lockableNestedScrollView, OrderDetailNotificationWarningView orderDetailNotificationWarningView, ConstraintLayout constraintLayout, OrderDetailStatusView orderDetailStatusView, RecyclerView recyclerView, Guideline guideline2, CurvedHeaderView curvedHeaderView, PtrDisneyContainer ptrDisneyContainer2, ComposeView composeView) {
        this.rootView = ptrDisneyContainer;
        this.oppDineAnimGradientFade = view;
        this.oppDineCurvedHeaderAnimGuideline = guideline;
        this.oppDineErrorMessageView = oppErrorView;
        this.oppDineOrderDetailCollapsibleView = orderDetailCollapsibleView;
        this.oppDineOrderDetailContainer = linearLayout;
        this.oppDineOrderDetailCtaView = orderDetailCtaView;
        this.oppDineOrderDetailCurvedFacilityHeader = curvedFacilityHeader;
        this.oppDineOrderDetailDisableView = view2;
        this.oppDineOrderDetailLoader = loader;
        this.oppDineOrderDetailLockableNestedScrollView = lockableNestedScrollView;
        this.oppDineOrderDetailNotificationWarning = orderDetailNotificationWarningView;
        this.oppDineOrderDetailRootLayout = constraintLayout;
        this.oppDineOrderDetailStatusView = orderDetailStatusView;
        this.oppDineOrderDetailSummaryRecyclerView = recyclerView;
        this.oppDineReadyForPickupAnimGuideline = guideline2;
        this.oppDineReadyForPickupHeaderAnimView = curvedHeaderView;
        this.pullToRefreshContainer = ptrDisneyContainer2;
        this.wasabiFoodPodInlineQrCompose = composeView;
    }

    public static OppDineOrderDetailFragmentBinding bind(View view) {
        Guideline guidelineA;
        OrderDetailCollapsibleView orderDetailCollapsibleViewA;
        OrderDetailCtaView orderDetailCtaViewA;
        CurvedFacilityHeader curvedFacilityHeaderA;
        View viewA;
        Loader loaderA;
        LockableNestedScrollView lockableNestedScrollViewA;
        OrderDetailNotificationWarningView orderDetailNotificationWarningViewA;
        ConstraintLayout constraintLayoutA;
        OrderDetailStatusView orderDetailStatusViewA;
        RecyclerView recyclerViewA;
        Guideline guidelineA2;
        CurvedHeaderView curvedHeaderViewA;
        int i = R.id.opp_dine_anim_gradient_fade;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (guidelineA = b.a(view, (i = R.id.opp_dine_curved_header_anim_guideline))) != null) {
            i = R.id.opp_dine_error_message_view;
            OppErrorView oppErrorView = (OppErrorView) b.a(view, i);
            if (oppErrorView != null && (orderDetailCollapsibleViewA = b.a(view, (i = R.id.opp_dine_order_detail_collapsible_view))) != null) {
                i = R.id.opp_dine_order_detail_container;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (orderDetailCtaViewA = b.a(view, (i = R.id.opp_dine_order_detail_cta_view))) != null && (curvedFacilityHeaderA = b.a(view, (i = R.id.opp_dine_order_detail_curved_facility_header))) != null && (viewA = b.a(view, (i = R.id.opp_dine_order_detail_disable_view))) != null && (loaderA = b.a(view, (i = R.id.opp_dine_order_detail_loader))) != null && (lockableNestedScrollViewA = b.a(view, (i = R.id.opp_dine_order_detail_lockable_nested_scroll_view))) != null && (orderDetailNotificationWarningViewA = b.a(view, (i = R.id.opp_dine_order_detail_notification_warning))) != null && (constraintLayoutA = b.a(view, (i = R.id.opp_dine_order_detail_root_layout))) != null && (orderDetailStatusViewA = b.a(view, (i = R.id.opp_dine_order_detail_status_view))) != null && (recyclerViewA = b.a(view, (i = R.id.opp_dine_order_detail_summary_recycler_view))) != null && (guidelineA2 = b.a(view, (i = R.id.opp_dine_ready_for_pickup_anim_guideline))) != null && (curvedHeaderViewA = b.a(view, (i = R.id.opp_dine_ready_for_pickup_header_anim_view))) != null) {
                    PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) view;
                    i = R.id.wasabi_food_pod_inline_qr_compose;
                    ComposeView composeViewA = b.a(view, i);
                    if (composeViewA != null) {
                        return new OppDineOrderDetailFragmentBinding(ptrDisneyContainer, viewA2, guidelineA, oppErrorView, orderDetailCollapsibleViewA, linearLayout, orderDetailCtaViewA, curvedFacilityHeaderA, viewA, loaderA, lockableNestedScrollViewA, orderDetailNotificationWarningViewA, constraintLayoutA, orderDetailStatusViewA, recyclerViewA, guidelineA2, curvedHeaderViewA, ptrDisneyContainer, composeViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public PtrDisneyContainer getRoot() {
        return this.rootView;
    }
}
