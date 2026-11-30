package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLottieVideoViewBinding implements a {
    public final LottieAnimationView lottieAnimationView;
    public final ConstraintLayout lottieVideoContainerView;
    public final ImageView placeholderView;
    private final ConstraintLayout rootView;
    public final VideoDisneyView videoPlayerView;

    private MmdpLottieVideoViewBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, ImageView imageView, VideoDisneyView videoDisneyView) {
        this.rootView = constraintLayout;
        this.lottieAnimationView = lottieAnimationView;
        this.lottieVideoContainerView = constraintLayout2;
        this.placeholderView = imageView;
        this.videoPlayerView = videoDisneyView;
    }

    public static MmdpLottieVideoViewBinding bind(View view) {
        VideoDisneyView videoDisneyViewA;
        int i = R.id.lottieAnimationView;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.placeholderView;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (videoDisneyViewA = b.a(view, (i = R.id.videoPlayerView))) != null) {
                return new MmdpLottieVideoViewBinding(constraintLayout, lottieAnimationViewA, constraintLayout, imageView, videoDisneyViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpLottieVideoViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpLottieVideoViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_lottie_video_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
