package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiBinderSubtitleViewBinding implements a {
    private final TextView rootView;

    private DineUiBinderSubtitleViewBinding(TextView textView) {
        this.rootView = textView;
    }

    public static DineUiBinderSubtitleViewBinding bind(View view) {
        if (view != null) {
            return new DineUiBinderSubtitleViewBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiBinderSubtitleViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiBinderSubtitleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_binder_subtitle_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
