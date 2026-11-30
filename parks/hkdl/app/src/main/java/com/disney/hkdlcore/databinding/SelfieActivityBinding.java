package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdluilib.view.selfie.SelfieView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SelfieActivityBinding implements a {
    private final ConstraintLayout rootView;
    public final SelfieView selfieView;
    public final HKDLToolbar toolbar;

    private SelfieActivityBinding(ConstraintLayout constraintLayout, SelfieView selfieView, HKDLToolbar hKDLToolbar) {
        this.rootView = constraintLayout;
        this.selfieView = selfieView;
        this.toolbar = hKDLToolbar;
    }

    public static SelfieActivityBinding bind(View view) {
        int i = R.id.selfieView;
        SelfieView selfieViewA = b.a(view, i);
        if (selfieViewA != null) {
            i = R.id.toolbar;
            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
            if (hKDLToolbar != null) {
                return new SelfieActivityBinding((ConstraintLayout) view, selfieViewA, hKDLToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SelfieActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelfieActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.selfie_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
