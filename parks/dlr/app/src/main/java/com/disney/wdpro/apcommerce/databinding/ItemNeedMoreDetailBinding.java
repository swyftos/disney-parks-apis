package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemNeedMoreDetailBinding implements a {
    private final TextView rootView;

    private ItemNeedMoreDetailBinding(TextView textView) {
        this.rootView = textView;
    }

    public static ItemNeedMoreDetailBinding bind(View view) {
        if (view != null) {
            return new ItemNeedMoreDetailBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemNeedMoreDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemNeedMoreDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_need_more_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
