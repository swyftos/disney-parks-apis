package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpSectionTitleItemBinding implements a {
    public final TextView itemTitle;
    private final TextView rootView;

    private MmdpSectionTitleItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.itemTitle = textView2;
    }

    public static MmdpSectionTitleItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new MmdpSectionTitleItemBinding(textView, textView);
    }

    public static MmdpSectionTitleItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpSectionTitleItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_section_title_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
