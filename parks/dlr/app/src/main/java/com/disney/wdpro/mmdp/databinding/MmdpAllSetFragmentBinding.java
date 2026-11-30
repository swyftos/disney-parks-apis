package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.custom_views.lottie_video.MmdpLottieVideoView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragmentBinding implements a {
    public final MmdpLottieVideoView lottieVideoView;
    public final RecyclerView recyclerView;
    private final NestedScrollView rootView;

    private MmdpAllSetFragmentBinding(NestedScrollView nestedScrollView, MmdpLottieVideoView mmdpLottieVideoView, RecyclerView recyclerView) {
        this.rootView = nestedScrollView;
        this.lottieVideoView = mmdpLottieVideoView;
        this.recyclerView = recyclerView;
    }

    public static MmdpAllSetFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.lottie_video_view;
        MmdpLottieVideoView mmdpLottieVideoView = (MmdpLottieVideoView) b.a(view, i);
        if (mmdpLottieVideoView == null || (recyclerViewA = b.a(view, (i = R.id.recyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MmdpAllSetFragmentBinding((NestedScrollView) view, mmdpLottieVideoView, recyclerViewA);
    }

    public static MmdpAllSetFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpAllSetFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_all_set_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
