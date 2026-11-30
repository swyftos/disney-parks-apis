package com.disney.wdpro.ma.orion.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.payments.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class LayoutOrionOneClickTitleTvBinding implements a {
    private final TextView rootView;

    private LayoutOrionOneClickTitleTvBinding(TextView textView) {
        this.rootView = textView;
    }

    public static LayoutOrionOneClickTitleTvBinding bind(View view) {
        if (view != null) {
            return new LayoutOrionOneClickTitleTvBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static LayoutOrionOneClickTitleTvBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutOrionOneClickTitleTvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_orion_one_click_title_tv, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
