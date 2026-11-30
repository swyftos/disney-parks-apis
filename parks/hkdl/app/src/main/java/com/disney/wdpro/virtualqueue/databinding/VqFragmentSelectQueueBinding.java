package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqFragmentSelectQueueBinding implements a {
    public final Button myQueues;
    public final LinearLayout parkTabBar;
    public final HorizontalScrollView parkTabBarScroll;
    public final PtrDisneyContainer pullToRefreshContainer;
    public final RecyclerView queueList;
    private final FrameLayout rootView;

    private VqFragmentSelectQueueBinding(FrameLayout frameLayout, Button button, LinearLayout linearLayout, HorizontalScrollView horizontalScrollView, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.myQueues = button;
        this.parkTabBar = linearLayout;
        this.parkTabBarScroll = horizontalScrollView;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.queueList = recyclerView;
    }

    public static VqFragmentSelectQueueBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.myQueues;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.parkTabBar;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.parkTabBarScroll;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) b.a(view, i);
                if (horizontalScrollView != null) {
                    i = R.id.pullToRefreshContainer;
                    PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) b.a(view, i);
                    if (ptrDisneyContainer != null && (recyclerViewA = b.a(view, (i = R.id.queueList))) != null) {
                        return new VqFragmentSelectQueueBinding((FrameLayout) view, button, linearLayout, horizontalScrollView, ptrDisneyContainer, recyclerViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqFragmentSelectQueueBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentSelectQueueBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_select_queue, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
