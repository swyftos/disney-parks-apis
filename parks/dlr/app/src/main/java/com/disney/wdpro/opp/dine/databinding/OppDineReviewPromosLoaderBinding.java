package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewPromosLoaderBinding implements a {
    public final ProgressWheel progressWheel;
    private final FrameLayout rootView;

    private OppDineReviewPromosLoaderBinding(FrameLayout frameLayout, ProgressWheel progressWheel) {
        this.rootView = frameLayout;
        this.progressWheel = progressWheel;
    }

    public static OppDineReviewPromosLoaderBinding bind(View view) {
        int i = R.id.progress_wheel;
        ProgressWheel progressWheelA = b.a(view, i);
        if (progressWheelA != null) {
            return new OppDineReviewPromosLoaderBinding((FrameLayout) view, progressWheelA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewPromosLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewPromosLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_promos_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
