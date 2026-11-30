package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpItemMarginSectionHeaderBinding implements a {
    private final TextView rootView;

    private MmdpItemMarginSectionHeaderBinding(TextView textView) {
        this.rootView = textView;
    }

    public static MmdpItemMarginSectionHeaderBinding bind(View view) {
        if (view != null) {
            return new MmdpItemMarginSectionHeaderBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static MmdpItemMarginSectionHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemMarginSectionHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_margin_section_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
