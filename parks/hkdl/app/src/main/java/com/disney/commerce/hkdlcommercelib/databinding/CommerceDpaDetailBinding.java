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
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.appbar.AppBarLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceDpaDetailBinding implements a {
    public final AppBarLayout appBarLayout;
    public final HyperionButton btnSelect;
    public final LinearLayout containerMessageBar;
    public final CoordinatorLayout coordinatorLayout;
    public final LinearLayout loLocation;
    public final CommerceMessageBarBinding messageBar;
    public final NestedScrollView nsv;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final RecyclerView rvImage;
    public final RecyclerView rvScrollIndicator;
    public final HKDLToolbar toolBar;
    public final CommerceShowMoreTextBinding tvDetail;
    public final TextView tvLocation;
    public final TextView tvPrice;
    public final TextView tvTagline;
    public final TextView tvTitle;
    public final TextView tvViewLocation;

    private CommerceDpaDetailBinding(LinearLayout linearLayout, AppBarLayout appBarLayout, HyperionButton hyperionButton, LinearLayout linearLayout2, CoordinatorLayout coordinatorLayout, LinearLayout linearLayout3, CommerceMessageBarBinding commerceMessageBarBinding, NestedScrollView nestedScrollView, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, HKDLToolbar hKDLToolbar, CommerceShowMoreTextBinding commerceShowMoreTextBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.appBarLayout = appBarLayout;
        this.btnSelect = hyperionButton;
        this.containerMessageBar = linearLayout2;
        this.coordinatorLayout = coordinatorLayout;
        this.loLocation = linearLayout3;
        this.messageBar = commerceMessageBarBinding;
        this.nsv = nestedScrollView;
        this.recyclerView = recyclerView;
        this.rvImage = recyclerView2;
        this.rvScrollIndicator = recyclerView3;
        this.toolBar = hKDLToolbar;
        this.tvDetail = commerceShowMoreTextBinding;
        this.tvLocation = textView;
        this.tvPrice = textView2;
        this.tvTagline = textView3;
        this.tvTitle = textView4;
        this.tvViewLocation = textView5;
    }

    public static CommerceDpaDetailBinding bind(View view) {
        HyperionButton hyperionButtonA;
        CoordinatorLayout coordinatorLayoutA;
        View viewA;
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        RecyclerView recyclerViewA3;
        View viewA2;
        int i = R.id.appBarLayout;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null && (hyperionButtonA = b.a(view, (i = R.id.btnSelect))) != null) {
            i = R.id.containerMessageBar;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (coordinatorLayoutA = b.a(view, (i = R.id.coordinatorLayout))) != null) {
                i = R.id.loLocation;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (viewA = b.a(view, (i = R.id.messageBar))) != null) {
                    CommerceMessageBarBinding commerceMessageBarBindingBind = CommerceMessageBarBinding.bind(viewA);
                    i = R.id.nsv;
                    NestedScrollView nestedScrollViewA = b.a(view, i);
                    if (nestedScrollViewA != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null && (recyclerViewA2 = b.a(view, (i = R.id.rvImage))) != null && (recyclerViewA3 = b.a(view, (i = R.id.rvScrollIndicator))) != null) {
                        i = R.id.toolBar;
                        HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                        if (hKDLToolbar != null && (viewA2 = b.a(view, (i = R.id.tvDetail))) != null) {
                            CommerceShowMoreTextBinding commerceShowMoreTextBindingBind = CommerceShowMoreTextBinding.bind(viewA2);
                            i = R.id.tvLocation;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null) {
                                i = R.id.tvPrice;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    i = R.id.tvTagline;
                                    TextView textView3 = (TextView) b.a(view, i);
                                    if (textView3 != null) {
                                        i = R.id.tvTitle;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.tvViewLocation;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                return new CommerceDpaDetailBinding((LinearLayout) view, appBarLayoutA, hyperionButtonA, linearLayout, coordinatorLayoutA, linearLayout2, commerceMessageBarBindingBind, nestedScrollViewA, recyclerViewA, recyclerViewA2, recyclerViewA3, hKDLToolbar, commerceShowMoreTextBindingBind, textView, textView2, textView3, textView4, textView5);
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

    public static CommerceDpaDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceDpaDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_dpa_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
