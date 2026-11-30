package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ActivityDtrVideoPlayerBinding implements a {
    public final DtrVideoPlayerErrorViewBinding errorView;
    public final View loadingIndicator;
    public final DtrVideoPlayerResetViewBinding resetView;
    private final ConstraintLayout rootView;
    public final PlayerView videoPlayerView;

    private ActivityDtrVideoPlayerBinding(ConstraintLayout constraintLayout, DtrVideoPlayerErrorViewBinding dtrVideoPlayerErrorViewBinding, View view, DtrVideoPlayerResetViewBinding dtrVideoPlayerResetViewBinding, PlayerView playerView) {
        this.rootView = constraintLayout;
        this.errorView = dtrVideoPlayerErrorViewBinding;
        this.loadingIndicator = view;
        this.resetView = dtrVideoPlayerResetViewBinding;
        this.videoPlayerView = playerView;
    }

    public static ActivityDtrVideoPlayerBinding bind(View view) {
        View viewA;
        int i = R.id.error_view;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            DtrVideoPlayerErrorViewBinding dtrVideoPlayerErrorViewBindingBind = DtrVideoPlayerErrorViewBinding.bind(viewA2);
            i = R.id.loading_indicator;
            View viewA3 = b.a(view, i);
            if (viewA3 != null && (viewA = b.a(view, (i = R.id.reset_view))) != null) {
                DtrVideoPlayerResetViewBinding dtrVideoPlayerResetViewBindingBind = DtrVideoPlayerResetViewBinding.bind(viewA);
                i = R.id.video_player_view;
                PlayerView playerViewA = b.a(view, i);
                if (playerViewA != null) {
                    return new ActivityDtrVideoPlayerBinding((ConstraintLayout) view, dtrVideoPlayerErrorViewBindingBind, viewA3, dtrVideoPlayerResetViewBindingBind, playerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityDtrVideoPlayerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDtrVideoPlayerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_dtr_video_player, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
