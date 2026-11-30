package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineSpecialReqExpandedBinding implements a {
    private final TextView rootView;

    private LayoutDineSpecialReqExpandedBinding(TextView textView) {
        this.rootView = textView;
    }

    public static LayoutDineSpecialReqExpandedBinding bind(View view) {
        if (view != null) {
            return new LayoutDineSpecialReqExpandedBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static LayoutDineSpecialReqExpandedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineSpecialReqExpandedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_special_req_expanded, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
