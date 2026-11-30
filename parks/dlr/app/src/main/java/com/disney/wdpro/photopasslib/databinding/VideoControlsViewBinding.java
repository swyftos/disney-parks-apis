package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class VideoControlsViewBinding implements a {
    public final TextView currentTime;
    public final TextView duration;
    private final LinearLayout rootView;
    public final SeekBar seekBar;

    private VideoControlsViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, SeekBar seekBar) {
        this.rootView = linearLayout;
        this.currentTime = textView;
        this.duration = textView2;
        this.seekBar = seekBar;
    }

    public static VideoControlsViewBinding bind(View view) {
        int i = R.id.current_time;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.duration;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.seek_bar;
                SeekBar seekBar = (SeekBar) b.a(view, i);
                if (seekBar != null) {
                    return new VideoControlsViewBinding((LinearLayout) view, textView, textView2, seekBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VideoControlsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VideoControlsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.video_controls_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
