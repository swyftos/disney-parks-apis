package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.hkdluilib.R;
import com.google.android.flexbox.FlexboxLayout;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewImageCardListBinding implements a {
    public final FlexboxLayout container;
    private final FlexboxLayout rootView;

    private ViewImageCardListBinding(FlexboxLayout flexboxLayout, FlexboxLayout flexboxLayout2) {
        this.rootView = flexboxLayout;
        this.container = flexboxLayout2;
    }

    public static ViewImageCardListBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FlexboxLayout flexboxLayout = (FlexboxLayout) view;
        return new ViewImageCardListBinding(flexboxLayout, flexboxLayout);
    }

    public static ViewImageCardListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewImageCardListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_image_card_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FlexboxLayout getRoot() {
        return this.rootView;
    }
}
