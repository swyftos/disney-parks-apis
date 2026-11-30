package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DetailViewFragmentBinding implements a {
    public final RelativeLayout detailViewLoader;
    public final ViewPager2 detailViewPager;
    public final ComposeView metadataComposeView;
    private final FrameLayout rootView;
    public final ImageView transitionHelperView;

    private DetailViewFragmentBinding(FrameLayout frameLayout, RelativeLayout relativeLayout, ViewPager2 viewPager2, ComposeView composeView, ImageView imageView) {
        this.rootView = frameLayout;
        this.detailViewLoader = relativeLayout;
        this.detailViewPager = viewPager2;
        this.metadataComposeView = composeView;
        this.transitionHelperView = imageView;
    }

    public static DetailViewFragmentBinding bind(View view) {
        ViewPager2 viewPager2A;
        ComposeView composeViewA;
        int i = R.id.detail_view_loader;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null && (viewPager2A = b.a(view, (i = R.id.detailViewPager))) != null && (composeViewA = b.a(view, (i = R.id.metadata_compose_view))) != null) {
            i = R.id.transitionHelperView;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                return new DetailViewFragmentBinding((FrameLayout) view, relativeLayout, viewPager2A, composeViewA, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DetailViewFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DetailViewFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.detail_view_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
