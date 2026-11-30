package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.widget.Loader;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ActivityWebLoginBinding implements a {
    public final ProfileEmptyViewBinding emptyView;
    public final Loader loader;
    private final ConstraintLayout rootView;
    public final HKDLToolbar toolbar;
    public final FrameLayout webContainer;

    private ActivityWebLoginBinding(ConstraintLayout constraintLayout, ProfileEmptyViewBinding profileEmptyViewBinding, Loader loader, HKDLToolbar hKDLToolbar, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.emptyView = profileEmptyViewBinding;
        this.loader = loader;
        this.toolbar = hKDLToolbar;
        this.webContainer = frameLayout;
    }

    public static ActivityWebLoginBinding bind(View view) {
        HKDLToolbar hKDLToolbarA;
        int i = R.id.emptyView;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ProfileEmptyViewBinding profileEmptyViewBindingBind = ProfileEmptyViewBinding.bind(viewA);
            i = R.id.loader;
            Loader loaderA = b.a(view, i);
            if (loaderA != null && (hKDLToolbarA = b.a(view, (i = R.id.toolbar))) != null) {
                i = R.id.webContainer;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    return new ActivityWebLoginBinding((ConstraintLayout) view, profileEmptyViewBindingBind, loaderA, hKDLToolbarA, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityWebLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWebLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_web_login, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
