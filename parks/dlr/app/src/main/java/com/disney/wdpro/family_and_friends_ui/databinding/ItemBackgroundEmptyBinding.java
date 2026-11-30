package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemBackgroundEmptyBinding implements a {
    private final LinearLayout rootView;

    private ItemBackgroundEmptyBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static ItemBackgroundEmptyBinding bind(View view) {
        if (view != null) {
            return new ItemBackgroundEmptyBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemBackgroundEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemBackgroundEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_background_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
