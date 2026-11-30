package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.media3.ui.PlayerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityMediaPreviewBinding implements ViewBinding {
    public final Group groupPlayer;
    public final AppCompatImageView imagePlayer;
    public final AppCompatImageView imagePreview;
    public final IncludeBaseTitleBinding includeTitle;
    public final PlayerView playerView;
    private final ConstraintLayout rootView;
    public final SeekBar seekBarVideo;
    public final AppCompatTextView textCurrentTime;
    public final AppCompatTextView textDuration;

    private ActivityMediaPreviewBinding(ConstraintLayout constraintLayout, Group group, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, IncludeBaseTitleBinding includeBaseTitleBinding, PlayerView playerView, SeekBar seekBar, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.groupPlayer = group;
        this.imagePlayer = appCompatImageView;
        this.imagePreview = appCompatImageView2;
        this.includeTitle = includeBaseTitleBinding;
        this.playerView = playerView;
        this.seekBarVideo = seekBar;
        this.textCurrentTime = appCompatTextView;
        this.textDuration = appCompatTextView2;
    }

    public static ActivityMediaPreviewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.group_player;
        Group group = (Group) ViewBindings.findChildViewById(view, i);
        if (group != null) {
            i = R.id.image_player;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R.id.image_preview;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.include_title))) != null) {
                    IncludeBaseTitleBinding includeBaseTitleBindingBind = IncludeBaseTitleBinding.bind(viewFindChildViewById);
                    i = R.id.playerView;
                    PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(view, i);
                    if (playerView != null) {
                        i = R.id.seekBarVideo;
                        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                        if (seekBar != null) {
                            i = R.id.text_currentTime;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                            if (appCompatTextView != null) {
                                i = R.id.text_duration;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                if (appCompatTextView2 != null) {
                                    return new ActivityMediaPreviewBinding((ConstraintLayout) view, group, appCompatImageView, appCompatImageView2, includeBaseTitleBindingBind, playerView, seekBar, appCompatTextView, appCompatTextView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityMediaPreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMediaPreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_media_preview, viewGroup, false);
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
