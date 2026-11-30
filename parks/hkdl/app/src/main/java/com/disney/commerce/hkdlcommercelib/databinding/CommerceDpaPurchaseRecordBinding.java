package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaPurchaseRecordBinding implements a {
    public final AppBarLayout appBarLayout;
    public final LinearLayout containerMessageBar;
    public final CoordinatorLayout coordinatorLayout;
    public final ExtendedFloatingActionButton fab;
    public final LinearLayout loEditName;
    public final CommerceMessageBarBinding messageBar;
    public final NestedScrollView nsv;
    private final CoordinatorLayout rootView;
    public final RecyclerView rvGuest;
    public final RecyclerView rvImage;
    public final RecyclerView rvScrollIndicator;
    public final RecyclerView rvSection;
    public final TabLayout tabLayout;
    public final HKDLToolbar toolBar;
    public final TextView tvDescription;
    public final TextView tvEditName;
    public final TextView tvLocation;
    public final TextView tvTitle;
    public final TextView tvValidDate;
    public final TextView tvYourDPA;
    public final TextView tvYourDPADescription;

    private CommerceDpaPurchaseRecordBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, CoordinatorLayout coordinatorLayout2, ExtendedFloatingActionButton extendedFloatingActionButton, LinearLayout linearLayout2, CommerceMessageBarBinding commerceMessageBarBinding, NestedScrollView nestedScrollView, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, RecyclerView recyclerView4, TabLayout tabLayout, HKDLToolbar hKDLToolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = coordinatorLayout;
        this.appBarLayout = appBarLayout;
        this.containerMessageBar = linearLayout;
        this.coordinatorLayout = coordinatorLayout2;
        this.fab = extendedFloatingActionButton;
        this.loEditName = linearLayout2;
        this.messageBar = commerceMessageBarBinding;
        this.nsv = nestedScrollView;
        this.rvGuest = recyclerView;
        this.rvImage = recyclerView2;
        this.rvScrollIndicator = recyclerView3;
        this.rvSection = recyclerView4;
        this.tabLayout = tabLayout;
        this.toolBar = hKDLToolbar;
        this.tvDescription = textView;
        this.tvEditName = textView2;
        this.tvLocation = textView3;
        this.tvTitle = textView4;
        this.tvValidDate = textView5;
        this.tvYourDPA = textView6;
        this.tvYourDPADescription = textView7;
    }

    public static CommerceDpaPurchaseRecordBinding bind(View view) {
        View viewA;
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        RecyclerView recyclerViewA3;
        RecyclerView recyclerViewA4;
        TabLayout tabLayoutA;
        int i = R.id.appBarLayout;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null) {
            i = R.id.containerMessageBar;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                i = R.id.fab;
                ExtendedFloatingActionButton extendedFloatingActionButtonA = b.a(view, i);
                if (extendedFloatingActionButtonA != null) {
                    i = R.id.loEditName;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null && (viewA = b.a(view, (i = R.id.messageBar))) != null) {
                        CommerceMessageBarBinding commerceMessageBarBindingBind = CommerceMessageBarBinding.bind(viewA);
                        i = R.id.nsv;
                        NestedScrollView nestedScrollViewA = b.a(view, i);
                        if (nestedScrollViewA != null && (recyclerViewA = b.a(view, (i = R.id.rvGuest))) != null && (recyclerViewA2 = b.a(view, (i = R.id.rvImage))) != null && (recyclerViewA3 = b.a(view, (i = R.id.rvScrollIndicator))) != null && (recyclerViewA4 = b.a(view, (i = R.id.rvSection))) != null && (tabLayoutA = b.a(view, (i = R.id.tabLayout))) != null) {
                            i = R.id.toolBar;
                            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                            if (hKDLToolbar != null) {
                                i = R.id.tvDescription;
                                TextView textView = (TextView) b.a(view, i);
                                if (textView != null) {
                                    i = R.id.tvEditName;
                                    TextView textView2 = (TextView) b.a(view, i);
                                    if (textView2 != null) {
                                        i = R.id.tvLocation;
                                        TextView textView3 = (TextView) b.a(view, i);
                                        if (textView3 != null) {
                                            i = R.id.tvTitle;
                                            TextView textView4 = (TextView) b.a(view, i);
                                            if (textView4 != null) {
                                                i = R.id.tvValidDate;
                                                TextView textView5 = (TextView) b.a(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.tvYourDPA;
                                                    TextView textView6 = (TextView) b.a(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tvYourDPADescription;
                                                        TextView textView7 = (TextView) b.a(view, i);
                                                        if (textView7 != null) {
                                                            return new CommerceDpaPurchaseRecordBinding(coordinatorLayout, appBarLayoutA, linearLayout, coordinatorLayout, extendedFloatingActionButtonA, linearLayout2, commerceMessageBarBindingBind, nestedScrollViewA, recyclerViewA, recyclerViewA2, recyclerViewA3, recyclerViewA4, tabLayoutA, hKDLToolbar, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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

    public static CommerceDpaPurchaseRecordBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaPurchaseRecordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_purchase_record, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
