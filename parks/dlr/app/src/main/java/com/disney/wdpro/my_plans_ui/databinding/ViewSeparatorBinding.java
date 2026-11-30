package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewSeparatorBinding implements a {
    private final View rootView;

    private ViewSeparatorBinding(View view) {
        this.rootView = view;
    }

    public static ViewSeparatorBinding bind(View view) {
        if (view != null) {
            return new ViewSeparatorBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static ViewSeparatorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static ViewSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_separator, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
