package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqFragmentMyQueuesBinding implements a {
    public final Button addIcon;
    public final PtrDisneyContainer pullToRefreshContainer;
    public final RecyclerView queueList;
    private final FrameLayout rootView;

    private VqFragmentMyQueuesBinding(FrameLayout frameLayout, Button button, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.addIcon = button;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.queueList = recyclerView;
    }

    public static VqFragmentMyQueuesBinding bind(View view) {
        PtrDisneyContainer ptrDisneyContainerA;
        RecyclerView recyclerViewA;
        int i = R.id.addIcon;
        Button button = (Button) b.a(view, i);
        if (button == null || (ptrDisneyContainerA = b.a(view, (i = R.id.pullToRefreshContainer))) == null || (recyclerViewA = b.a(view, (i = R.id.queueList))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new VqFragmentMyQueuesBinding((FrameLayout) view, button, ptrDisneyContainerA, recyclerViewA);
    }

    public static VqFragmentMyQueuesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentMyQueuesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_my_queues, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
