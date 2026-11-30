package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.resort.ui.views.ResortContentPager;
import com.disney.wdpro.support.views.GlueTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import io.flutter.embedding.android.FlutterView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FragmentResortBinding implements a {
    public final AppBarLayout appBarLayout;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final CoordinatorLayout coordinator;
    public final ImageView finderDetailImage;
    public final TextView finderDetailImagePlaceholderIcon;
    public final GlueTextView finderDetailImagePlaceholderText;
    public final FlutterView flutterView;
    public final ResortContentPager resortInfoViewPager;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayout;

    private FragmentResortBinding(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, ImageView imageView, TextView textView, GlueTextView glueTextView, FlutterView flutterView, ResortContentPager resortContentPager, TabLayout tabLayout) {
        this.rootView = constraintLayout;
        this.appBarLayout = appBarLayout;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.coordinator = coordinatorLayout;
        this.finderDetailImage = imageView;
        this.finderDetailImagePlaceholderIcon = textView;
        this.finderDetailImagePlaceholderText = glueTextView;
        this.flutterView = flutterView;
        this.resortInfoViewPager = resortContentPager;
        this.tabLayout = tabLayout;
    }

    public static FragmentResortBinding bind(View view) {
        CollapsingToolbarLayout collapsingToolbarLayoutA;
        CoordinatorLayout coordinatorLayoutA;
        GlueTextView glueTextViewA;
        FlutterView flutterViewA;
        ResortContentPager resortContentPagerA;
        TabLayout tabLayoutA;
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayoutA = b.a(view, i);
        if (appBarLayoutA != null && (collapsingToolbarLayoutA = b.a(view, (i = R.id.collapsing_toolbar))) != null && (coordinatorLayoutA = b.a(view, (i = R.id.coordinator))) != null) {
            i = R.id.finder_detail_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.finder_detail_image_placeholder_icon;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (glueTextViewA = b.a(view, (i = R.id.finder_detail_image_placeholder_text))) != null && (flutterViewA = b.a(view, (i = R.id.flutter_view))) != null && (resortContentPagerA = b.a(view, (i = R.id.resort_info_view_pager))) != null && (tabLayoutA = b.a(view, (i = R.id.tab_layout))) != null) {
                    return new FragmentResortBinding((ConstraintLayout) view, appBarLayoutA, collapsingToolbarLayoutA, coordinatorLayoutA, imageView, textView, glueTextViewA, flutterViewA, resortContentPagerA, tabLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentResortBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentResortBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_resort, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
