package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentContainerView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeMediaReadinessModuleViewBinding implements a {
    public final FragmentContainerView mediaReadinessContainer;
    private final LinearLayout rootView;

    private IncludeMediaReadinessModuleViewBinding(LinearLayout linearLayout, FragmentContainerView fragmentContainerView) {
        this.rootView = linearLayout;
        this.mediaReadinessContainer = fragmentContainerView;
    }

    public static IncludeMediaReadinessModuleViewBinding bind(View view) {
        int i = R.id.media_readiness_container;
        FragmentContainerView fragmentContainerViewA = b.a(view, i);
        if (fragmentContainerViewA != null) {
            return new IncludeMediaReadinessModuleViewBinding((LinearLayout) view, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeMediaReadinessModuleViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeMediaReadinessModuleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_media_readiness_module_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
