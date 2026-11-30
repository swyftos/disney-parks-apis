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
public final class DtrVideoPlayerErrorViewBinding implements a {
    public final RelativeLayout errorAction;
    public final GlueTextView errorActionIcon;
    public final GlueTextView errorActionMessage;
    public final GlueTextView errorMessage;
    public final RelativeLayout errorView;
    private final RelativeLayout rootView;

    private DtrVideoPlayerErrorViewBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3, RelativeLayout relativeLayout3) {
        this.rootView = relativeLayout;
        this.errorAction = relativeLayout2;
        this.errorActionIcon = glueTextView;
        this.errorActionMessage = glueTextView2;
        this.errorMessage = glueTextView3;
        this.errorView = relativeLayout3;
    }

    public static DtrVideoPlayerErrorViewBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        GlueTextView glueTextViewA3;
        int i = R.id.error_action;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout == null || (glueTextViewA = b.a(view, (i = R.id.error_action_icon))) == null || (glueTextViewA2 = b.a(view, (i = R.id.error_action_message))) == null || (glueTextViewA3 = b.a(view, (i = R.id.error_message))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) view;
        return new DtrVideoPlayerErrorViewBinding(relativeLayout2, relativeLayout, glueTextViewA, glueTextViewA2, glueTextViewA3, relativeLayout2);
    }

    public static DtrVideoPlayerErrorViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DtrVideoPlayerErrorViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dtr_video_player_error_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
