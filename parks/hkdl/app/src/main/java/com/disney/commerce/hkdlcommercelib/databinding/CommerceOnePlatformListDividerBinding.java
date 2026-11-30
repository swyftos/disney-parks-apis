package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceOnePlatformListDividerBinding implements a {
    private final LinearLayout rootView;

    private CommerceOnePlatformListDividerBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static CommerceOnePlatformListDividerBinding bind(View view) {
        if (view != null) {
            return new CommerceOnePlatformListDividerBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static CommerceOnePlatformListDividerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOnePlatformListDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_one_platform_list_divider, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
