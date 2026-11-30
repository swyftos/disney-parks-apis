package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class DiningPlanHistoryDetailBinding implements a {
    public final AppBarLayout appBar;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final ConstraintLayout containerHistoryView;
    public final AppCompatTextView dinePlanHistoryLastUpdated;
    public final VistaRadialLoader diningPlanHistoryLoader;
    public final RecyclerView diningPlanHistoryTransactions;
    public final Group errorDiningPlanHistory;
    public final ImageView errorIcon;
    public final GlueTextView errorText;
    public final Group lastUpdatedContainer;
    private final CoordinatorLayout rootView;
    public final SnowballHeader snowballHeader;
    public final View viewDivider;
    public final View viewDivider2;

    private DiningPlanHistoryDetailBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, VistaRadialLoader vistaRadialLoader, RecyclerView recyclerView, Group group, ImageView imageView, GlueTextView glueTextView, Group group2, SnowballHeader snowballHeader, View view, View view2) {
        this.rootView = coordinatorLayout;
        this.appBar = appBarLayout;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.containerHistoryView = constraintLayout;
        this.dinePlanHistoryLastUpdated = appCompatTextView;
        this.diningPlanHistoryLoader = vistaRadialLoader;
        this.diningPlanHistoryTransactions = recyclerView;
        this.errorDiningPlanHistory = group;
        this.errorIcon = imageView;
        this.errorText = glueTextView;
        this.lastUpdatedContainer = group2;
        this.snowballHeader = snowballHeader;
        this.viewDivider = view;
        this.viewDivider2 = view2;
    }

    public static DiningPlanHistoryDetailBinding bind(View view) {
        CollapsingToolbarLayout collapsingToolbarLayoutA;
        ConstraintLayout constraintLayoutA;
        AppCompatTextView appCompatTextViewA;
        VistaRadialLoader vistaRadialLoaderA;
        RecyclerView recyclerViewA;
        Group groupA;
        GlueTextView glueTextViewA;
        Group groupA2;
        SnowballHeader snowballHeaderA;
        View viewA;
        View viewA2;
        int i = R.id.appBar;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null && (collapsingToolbarLayoutA = b.a(view, (i = R.id.collapsing_toolbar))) != null && (constraintLayoutA = b.a(view, (i = R.id.container_history_view))) != null && (appCompatTextViewA = b.a(view, (i = R.id.dine_plan_history_last_updated))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.dining_plan_history_loader))) != null && (recyclerViewA = b.a(view, (i = R.id.dining_plan_history_transactions))) != null && (groupA = b.a(view, (i = R.id.error_dining_plan_history))) != null) {
            i = R.id.error_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (glueTextViewA = b.a(view, (i = R.id.error_text))) != null && (groupA2 = b.a(view, (i = R.id.last_updated_container))) != null && (snowballHeaderA = b.a(view, (i = R.id.snowball_header))) != null && (viewA = b.a(view, (i = R.id.view_divider))) != null && (viewA2 = b.a(view, (i = R.id.view_divider2))) != null) {
                return new DiningPlanHistoryDetailBinding((CoordinatorLayout) view, appBarLayoutA, collapsingToolbarLayoutA, constraintLayoutA, appCompatTextViewA, vistaRadialLoaderA, recyclerViewA, groupA, imageView, glueTextViewA, groupA2, snowballHeaderA, viewA, viewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DiningPlanHistoryDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiningPlanHistoryDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dining_plan_history_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
