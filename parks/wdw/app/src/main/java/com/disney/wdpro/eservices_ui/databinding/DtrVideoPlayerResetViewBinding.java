package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DtrVideoPlayerResetViewBinding implements a {
    public final GlueTextView resetActionMessage;
    public final RelativeLayout resetViewContainer;
    private final RelativeLayout rootView;

    private DtrVideoPlayerResetViewBinding(RelativeLayout relativeLayout, GlueTextView glueTextView, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.resetActionMessage = glueTextView;
        this.resetViewContainer = relativeLayout2;
    }

    public static DtrVideoPlayerResetViewBinding bind(View view) {
        int i = R.id.reset_action_message;
        GlueTextView glueTextViewA = b.a(view, i);
        if (glueTextViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new DtrVideoPlayerResetViewBinding(relativeLayout, glueTextViewA, relativeLayout);
    }

    public static DtrVideoPlayerResetViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DtrVideoPlayerResetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dtr_video_player_reset_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
