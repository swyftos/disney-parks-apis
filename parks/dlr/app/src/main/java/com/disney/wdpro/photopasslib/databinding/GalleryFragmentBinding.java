package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.view.AnimatedAlertWithFabView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class GalleryFragmentBinding implements a {
    public final AnimatedAlertWithFabView attractionPreviewWallAlertView;
    public final ComposeView filterDrawerComposeView;
    public final AppBarLayout galleryBar;
    public final CoordinatorLayout galleryBaseLayout;
    public final GalleryContentRecyclerBinding galleryContentRecycler;
    public final GalleryEmptyViewItemBinding galleryEmptyViewItem;
    public final RelativeLayout galleryLoader;
    public final PtrDisneyContainer galleryPullToRefresh;
    public final Toolbar galleryToolbar;
    public final ComposeView menuComposeView;
    public final PhotoPassGalleryToolbarBinding photoPassGalleryToolbar;
    private final CoordinatorLayout rootView;

    private GalleryFragmentBinding(CoordinatorLayout coordinatorLayout, AnimatedAlertWithFabView animatedAlertWithFabView, ComposeView composeView, AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout2, GalleryContentRecyclerBinding galleryContentRecyclerBinding, GalleryEmptyViewItemBinding galleryEmptyViewItemBinding, RelativeLayout relativeLayout, PtrDisneyContainer ptrDisneyContainer, Toolbar toolbar, ComposeView composeView2, PhotoPassGalleryToolbarBinding photoPassGalleryToolbarBinding) {
        this.rootView = coordinatorLayout;
        this.attractionPreviewWallAlertView = animatedAlertWithFabView;
        this.filterDrawerComposeView = composeView;
        this.galleryBar = appBarLayout;
        this.galleryBaseLayout = coordinatorLayout2;
        this.galleryContentRecycler = galleryContentRecyclerBinding;
        this.galleryEmptyViewItem = galleryEmptyViewItemBinding;
        this.galleryLoader = relativeLayout;
        this.galleryPullToRefresh = ptrDisneyContainer;
        this.galleryToolbar = toolbar;
        this.menuComposeView = composeView2;
        this.photoPassGalleryToolbar = photoPassGalleryToolbarBinding;
    }

    public static GalleryFragmentBinding bind(View view) {
        ComposeView composeViewA;
        AppBarLayout appBarLayoutA;
        PtrDisneyContainer ptrDisneyContainerA;
        Toolbar toolbarA;
        ComposeView composeViewA2;
        View viewA;
        int i = R.id.attraction_preview_wall_alert_view;
        AnimatedAlertWithFabView animatedAlertWithFabView = (AnimatedAlertWithFabView) b.a(view, i);
        if (animatedAlertWithFabView != null && (composeViewA = b.a(view, (i = R.id.filter_drawer_compose_view))) != null && (appBarLayoutA = b.a(view, (i = R.id.gallery_bar))) != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = R.id.gallery_content_recycler;
            View viewA2 = b.a(view, i);
            if (viewA2 != null) {
                GalleryContentRecyclerBinding galleryContentRecyclerBindingBind = GalleryContentRecyclerBinding.bind(viewA2);
                i = R.id.gallery_empty_view_item;
                View viewA3 = b.a(view, i);
                if (viewA3 != null) {
                    GalleryEmptyViewItemBinding galleryEmptyViewItemBindingBind = GalleryEmptyViewItemBinding.bind(viewA3);
                    i = R.id.gallery_loader;
                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                    if (relativeLayout != null && (ptrDisneyContainerA = b.a(view, (i = R.id.gallery_pull_to_refresh))) != null && (toolbarA = b.a(view, (i = R.id.gallery_toolbar))) != null && (composeViewA2 = b.a(view, (i = R.id.menu_compose_view))) != null && (viewA = b.a(view, (i = R.id.photo_pass_gallery_toolbar))) != null) {
                        return new GalleryFragmentBinding(coordinatorLayout, animatedAlertWithFabView, composeViewA, appBarLayoutA, coordinatorLayout, galleryContentRecyclerBindingBind, galleryEmptyViewItemBindingBind, relativeLayout, ptrDisneyContainerA, toolbarA, composeViewA2, PhotoPassGalleryToolbarBinding.bind(viewA));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GalleryFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GalleryFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.gallery_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
