package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentContainerView;
import com.disney.hkdlcore.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CoreNavHostBinding implements a {
    public final CoreLoadingBinding loading;
    public final FragmentContainerView navHostFragment;
    private final RelativeLayout rootView;

    private CoreNavHostBinding(RelativeLayout relativeLayout, CoreLoadingBinding coreLoadingBinding, FragmentContainerView fragmentContainerView) {
        this.rootView = relativeLayout;
        this.loading = coreLoadingBinding;
        this.navHostFragment = fragmentContainerView;
    }

    public static CoreNavHostBinding bind(View view) {
        int i = R.id.loading;
        View viewA = b.a(view, i);
        if (viewA != null) {
            CoreLoadingBinding coreLoadingBindingBind = CoreLoadingBinding.bind(viewA);
            int i2 = R.id.navHostFragment;
            FragmentContainerView fragmentContainerViewA = b.a(view, i2);
            if (fragmentContainerViewA != null) {
                return new CoreNavHostBinding((RelativeLayout) view, coreLoadingBindingBind, fragmentContainerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CoreNavHostBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CoreNavHostBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.core_nav_host, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
