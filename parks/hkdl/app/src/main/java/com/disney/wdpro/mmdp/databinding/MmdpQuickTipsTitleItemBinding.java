package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpQuickTipsTitleItemBinding implements a {
    public final TextView itemTitle;
    private final TextView rootView;

    private MmdpQuickTipsTitleItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.itemTitle = textView2;
    }

    public static MmdpQuickTipsTitleItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new MmdpQuickTipsTitleItemBinding(textView, textView);
    }

    public static MmdpQuickTipsTitleItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpQuickTipsTitleItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_quick_tips_title_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
