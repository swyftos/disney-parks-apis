package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.meicam.sdk.NvsLiveWindow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityCutSameEditorBinding implements ViewBinding {
    public final Guideline centerGuide;
    public final ConstraintLayout constraintLayoutPlayerControl;
    public final Group groupClipReplace;
    public final AppCompatImageView imagePlayer;
    public final IncludeBaseTitleBinding includeTitle;
    public final NvsLiveWindow nvsLiveWindow;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final SeekBar seekBarVideo;
    public final AppCompatTextView textClipCut;
    public final AppCompatTextView textClipReplace;
    public final AppCompatTextView textCurrentTime;
    public final AppCompatTextView textDuration;

    private ActivityCutSameEditorBinding(ConstraintLayout constraintLayout, Guideline guideline, ConstraintLayout constraintLayout2, Group group, AppCompatImageView appCompatImageView, IncludeBaseTitleBinding includeBaseTitleBinding, NvsLiveWindow nvsLiveWindow, RecyclerView recyclerView, SeekBar seekBar, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.rootView = constraintLayout;
        this.centerGuide = guideline;
        this.constraintLayoutPlayerControl = constraintLayout2;
        this.groupClipReplace = group;
        this.imagePlayer = appCompatImageView;
        this.includeTitle = includeBaseTitleBinding;
        this.nvsLiveWindow = nvsLiveWindow;
        this.recyclerView = recyclerView;
        this.seekBarVideo = seekBar;
        this.textClipCut = appCompatTextView;
        this.textClipReplace = appCompatTextView2;
        this.textCurrentTime = appCompatTextView3;
        this.textDuration = appCompatTextView4;
    }

    public static ActivityCutSameEditorBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.center_guide;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null) {
            i = R.id.constraintLayout_player_control;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.group_clip_replace;
                Group group = (Group) ViewBindings.findChildViewById(view, i);
                if (group != null) {
                    i = R.id.image_player;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.include_title))) != null) {
                        IncludeBaseTitleBinding includeBaseTitleBindingBind = IncludeBaseTitleBinding.bind(viewFindChildViewById);
                        i = R.id.nvs_live_window;
                        NvsLiveWindow nvsLiveWindow = (NvsLiveWindow) ViewBindings.findChildViewById(view, i);
                        if (nvsLiveWindow != null) {
                            i = R.id.recyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.seekBarVideo;
                                SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                                if (seekBar != null) {
                                    i = R.id.text_clip_cut;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatTextView != null) {
                                        i = R.id.text_clip_replace;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                        if (appCompatTextView2 != null) {
                                            i = R.id.text_currentTime;
                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                            if (appCompatTextView3 != null) {
                                                i = R.id.text_duration;
                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                if (appCompatTextView4 != null) {
                                                    return new ActivityCutSameEditorBinding((ConstraintLayout) view, guideline, constraintLayout, group, appCompatImageView, includeBaseTitleBindingBind, nvsLiveWindow, recyclerView, seekBar, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityCutSameEditorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCutSameEditorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_cut_same_editor, viewGroup, false);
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
