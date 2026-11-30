package com.disney.wdpro.eservices_ui.folio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class FragmentFolioDetailBinding implements a {
    public final AppBarLayout appBar;
    public final LinearLayout balanceContainer;
    public final GlueTextView currentBalance;
    public final LinearLayout errorView;
    public final VistaRadialLoader folioDetailLoader;
    public final GlueTextView lastUpdated;
    public final LinearLayout lastUpdatedView;
    public final FrameLayout loadingView;
    private final CoordinatorLayout rootView;
    public final SnowballHeader snowballHeader;
    public final RecyclerView transactionRecycler;

    private FragmentFolioDetailBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, GlueTextView glueTextView, LinearLayout linearLayout2, VistaRadialLoader vistaRadialLoader, GlueTextView glueTextView2, LinearLayout linearLayout3, FrameLayout frameLayout, SnowballHeader snowballHeader, RecyclerView recyclerView) {
        this.rootView = coordinatorLayout;
        this.appBar = appBarLayout;
        this.balanceContainer = linearLayout;
        this.currentBalance = glueTextView;
        this.errorView = linearLayout2;
        this.folioDetailLoader = vistaRadialLoader;
        this.lastUpdated = glueTextView2;
        this.lastUpdatedView = linearLayout3;
        this.loadingView = frameLayout;
        this.snowballHeader = snowballHeader;
        this.transactionRecycler = recyclerView;
    }

    public static FragmentFolioDetailBinding bind(View view) {
        GlueTextView glueTextViewA;
        VistaRadialLoader vistaRadialLoaderA;
        GlueTextView glueTextViewA2;
        SnowballHeader snowballHeaderA;
        RecyclerView recyclerViewA;
        int i = R.id.appBar;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            i = R.id.balance_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (glueTextViewA = b.a(view, (i = R.id.current_balance))) != null) {
                i = R.id.error_view;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (vistaRadialLoaderA = b.a(view, (i = R.id.folio_detail_loader))) != null && (glueTextViewA2 = b.a(view, (i = R.id.last_updated))) != null) {
                    i = R.id.last_updated_view;
                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                    if (linearLayout3 != null) {
                        i = R.id.loading_view;
                        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                        if (frameLayout != null && (snowballHeaderA = b.a(view, (i = R.id.snowball_header))) != null && (recyclerViewA = b.a(view, (i = R.id.transaction_recycler))) != null) {
                            return new FragmentFolioDetailBinding((CoordinatorLayout) view, appBarLayoutA, linearLayout, glueTextViewA, linearLayout2, vistaRadialLoaderA, glueTextViewA2, linearLayout3, frameLayout, snowballHeaderA, recyclerViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFolioDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFolioDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_folio_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
