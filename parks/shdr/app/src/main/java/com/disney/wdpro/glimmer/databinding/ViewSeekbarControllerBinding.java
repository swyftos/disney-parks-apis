package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewSeekbarControllerBinding implements ViewBinding {
    public final FrameLayout bottomContainer;
    public final MaterialTextView currTimeTextView;
    public final AppCompatImageView playImageView;
    private final FrameLayout rootView;
    public final SeekBar seekBar;
    public final MaterialTextView totalTimeTextView;

    private ViewSeekbarControllerBinding(FrameLayout frameLayout, FrameLayout frameLayout2, MaterialTextView materialTextView, AppCompatImageView appCompatImageView, SeekBar seekBar, MaterialTextView materialTextView2) {
        this.rootView = frameLayout;
        this.bottomContainer = frameLayout2;
        this.currTimeTextView = materialTextView;
        this.playImageView = appCompatImageView;
        this.seekBar = seekBar;
        this.totalTimeTextView = materialTextView2;
    }

    public static ViewSeekbarControllerBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R$id.curr_time_text_view;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R$id.play_image_view;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R$id.seekBar;
                SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                if (seekBar != null) {
                    i = R$id.total_time_text_view;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        return new ViewSeekbarControllerBinding(frameLayout, frameLayout, materialTextView, appCompatImageView, seekBar, materialTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewSeekbarControllerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewSeekbarControllerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_seekbar_controller, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
