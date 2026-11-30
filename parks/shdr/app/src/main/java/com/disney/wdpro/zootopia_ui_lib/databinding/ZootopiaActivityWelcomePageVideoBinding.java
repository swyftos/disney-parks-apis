package com.disney.wdpro.zootopia_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.media_player_lib.player.VideoView;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaActivityWelcomePageVideoBinding implements ViewBinding {
    public final MaterialTextView btnSkip;
    public final VideoView player;
    private final ConstraintLayout rootView;

    private ZootopiaActivityWelcomePageVideoBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, VideoView videoView) {
        this.rootView = constraintLayout;
        this.btnSkip = materialTextView;
        this.player = videoView;
    }

    public static ZootopiaActivityWelcomePageVideoBinding bind(View view) {
        int i = R.id.btnSkip;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.player;
            VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i);
            if (videoView != null) {
                return new ZootopiaActivityWelcomePageVideoBinding((ConstraintLayout) view, materialTextView, videoView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ZootopiaActivityWelcomePageVideoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZootopiaActivityWelcomePageVideoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.zootopia_activity_welcome_page_video, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
