package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.widget.Loader;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ActivityProfileQrCodeBinding implements a {
    public final Loader loader;
    public final FragmentContainerView navHostFragment;
    private final ConstraintLayout rootView;
    public final HKDLToolbar toolbar;

    private ActivityProfileQrCodeBinding(ConstraintLayout constraintLayout, Loader loader, FragmentContainerView fragmentContainerView, HKDLToolbar hKDLToolbar) {
        this.rootView = constraintLayout;
        this.loader = loader;
        this.navHostFragment = fragmentContainerView;
        this.toolbar = hKDLToolbar;
    }

    public static ActivityProfileQrCodeBinding bind(View view) {
        FragmentContainerView fragmentContainerViewA;
        HKDLToolbar hKDLToolbarA;
        int i = R.id.loader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (fragmentContainerViewA = b.a(view, (i = R.id.nav_host_fragment))) == null || (hKDLToolbarA = b.a(view, (i = R.id.toolbar))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivityProfileQrCodeBinding((ConstraintLayout) view, loaderA, fragmentContainerViewA, hKDLToolbarA);
    }

    public static ActivityProfileQrCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityProfileQrCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_profile_qr_code, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
