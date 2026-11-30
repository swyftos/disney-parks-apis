package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineBinderEmptyViewBinding implements a {
    private final View rootView;

    private DineBinderEmptyViewBinding(View view) {
        this.rootView = view;
    }

    public static DineBinderEmptyViewBinding bind(View view) {
        if (view != null) {
            return new DineBinderEmptyViewBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineBinderEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static DineBinderEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_binder_empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
