package com.disney.hkdlar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.hkdlar.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ActivityUnityBinding implements a {
    public final CoordinatorLayout activityUnity;
    private final CoordinatorLayout rootView;

    private ActivityUnityBinding(CoordinatorLayout coordinatorLayout, CoordinatorLayout coordinatorLayout2) {
        this.rootView = coordinatorLayout;
        this.activityUnity = coordinatorLayout2;
    }

    public static ActivityUnityBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
        return new ActivityUnityBinding(coordinatorLayout, coordinatorLayout);
    }

    public static ActivityUnityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityUnityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_unity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
