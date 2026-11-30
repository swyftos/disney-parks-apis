package com.disney.wdpro.ma.orion.payments.pam.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.payments.pam.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class LayoutOrionPamOneClickTitleTvBinding implements a {
    private final TextView rootView;

    private LayoutOrionPamOneClickTitleTvBinding(TextView textView) {
        this.rootView = textView;
    }

    public static LayoutOrionPamOneClickTitleTvBinding bind(View view) {
        if (view != null) {
            return new LayoutOrionPamOneClickTitleTvBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static LayoutOrionPamOneClickTitleTvBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutOrionPamOneClickTitleTvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_orion_pam_one_click_title_tv, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
