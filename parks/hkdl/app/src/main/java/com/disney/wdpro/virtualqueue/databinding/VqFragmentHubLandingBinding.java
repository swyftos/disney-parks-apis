package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqFragmentHubLandingBinding implements a {
    public final ImageView btnHubLandingBack;
    public final TextView disclaimerText;
    public final View hubDivider;
    public final TextView hubInfoLink;
    public final TextView hubQueueDescription;
    public final TextView hubQueueLocation;
    public final ConstraintLayout hubToolbar;
    public final ImageView imageBackground;
    public final VistaRadialLoader loader;
    public final FrameLayout loaderOverlay;
    public final ConstraintLayout parentHubLanding;
    public final PtrDisneyContainer pullToRefreshContainer;
    public final RecyclerView queueList;
    public final NestedScrollView reviewDetailsScrollview;
    private final ConstraintLayout rootView;
    public final TextView txtHubTitle;

    private VqFragmentHubLandingBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, View view, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout2, ImageView imageView2, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout, ConstraintLayout constraintLayout3, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView, NestedScrollView nestedScrollView, TextView textView5) {
        this.rootView = constraintLayout;
        this.btnHubLandingBack = imageView;
        this.disclaimerText = textView;
        this.hubDivider = view;
        this.hubInfoLink = textView2;
        this.hubQueueDescription = textView3;
        this.hubQueueLocation = textView4;
        this.hubToolbar = constraintLayout2;
        this.imageBackground = imageView2;
        this.loader = vistaRadialLoader;
        this.loaderOverlay = frameLayout;
        this.parentHubLanding = constraintLayout3;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.queueList = recyclerView;
        this.reviewDetailsScrollview = nestedScrollView;
        this.txtHubTitle = textView5;
    }

    public static VqFragmentHubLandingBinding bind(View view) {
        View viewA;
        ConstraintLayout constraintLayoutA;
        RecyclerView recyclerViewA;
        NestedScrollView nestedScrollViewA;
        int i = R.id.btnHubLandingBack;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.disclaimerText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA = b.a(view, (i = R.id.hubDivider))) != null) {
                i = R.id.hubInfoLink;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.hubQueueDescription;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.hubQueueLocation;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null && (constraintLayoutA = b.a(view, (i = R.id.hubToolbar))) != null) {
                            i = R.id.imageBackground;
                            ImageView imageView2 = (ImageView) b.a(view, i);
                            if (imageView2 != null) {
                                i = R.id.loader;
                                VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
                                if (vistaRadialLoader != null) {
                                    i = R.id.loaderOverlay;
                                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                                    if (frameLayout != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                        i = R.id.pullToRefreshContainer;
                                        PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) b.a(view, i);
                                        if (ptrDisneyContainer != null && (recyclerViewA = b.a(view, (i = R.id.queueList))) != null && (nestedScrollViewA = b.a(view, (i = R.id.reviewDetailsScrollview))) != null) {
                                            i = R.id.txtHubTitle;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                return new VqFragmentHubLandingBinding(constraintLayout, imageView, textView, viewA, textView2, textView3, textView4, constraintLayoutA, imageView2, vistaRadialLoader, frameLayout, constraintLayout, ptrDisneyContainer, recyclerViewA, nestedScrollViewA, textView5);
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

    public static VqFragmentHubLandingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentHubLandingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_hub_landing, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
