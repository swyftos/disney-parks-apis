package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.photopasslib.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ComposeFragmentBinding implements a {
    public final ComposeView composeView;
    private final ComposeView rootView;

    private ComposeFragmentBinding(ComposeView composeView, ComposeView composeView2) {
        this.rootView = composeView;
        this.composeView = composeView2;
    }

    public static ComposeFragmentBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) view;
        return new ComposeFragmentBinding(composeView, composeView);
    }

    public static ComposeFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ComposeFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.compose_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ComposeView getRoot() {
        return this.rootView;
    }
}
