package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailSubtitleDescriptionBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView subtitleDescription1;
    public final TextView subtitleDescription2;
    public final TextView subtitleTextView;

    private PassDetailSubtitleDescriptionBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.subtitleDescription1 = textView;
        this.subtitleDescription2 = textView2;
        this.subtitleTextView = textView3;
    }

    public static PassDetailSubtitleDescriptionBinding bind(View view) {
        int i = R.id.subtitleDescription1;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.subtitleDescription2;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.subtitleTextView;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new PassDetailSubtitleDescriptionBinding((ConstraintLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailSubtitleDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailSubtitleDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_detail_subtitle_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
