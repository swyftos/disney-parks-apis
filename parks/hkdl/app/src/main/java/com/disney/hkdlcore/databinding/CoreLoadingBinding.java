package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlcore.R;
import com.disney.wdpro.support.widget.LoadingSpinner;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CoreLoadingBinding implements a {
    public final LoadingSpinner loading;
    public final LinearLayout loadingBackground;
    public final ConstraintLayout loadingContainer;
    private final ConstraintLayout rootView;

    private CoreLoadingBinding(ConstraintLayout constraintLayout, LoadingSpinner loadingSpinner, LinearLayout linearLayout, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.loading = loadingSpinner;
        this.loadingBackground = linearLayout;
        this.loadingContainer = constraintLayout2;
    }

    public static CoreLoadingBinding bind(View view) {
        int i = R.id.loading;
        LoadingSpinner loadingSpinnerA = b.a(view, i);
        if (loadingSpinnerA != null) {
            i = R.id.loadingBackground;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new CoreLoadingBinding(constraintLayout, loadingSpinnerA, linearLayout, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CoreLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CoreLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.core_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
