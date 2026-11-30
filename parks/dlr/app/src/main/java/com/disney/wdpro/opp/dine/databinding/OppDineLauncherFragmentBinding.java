package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineLauncherFragmentBinding implements a {
    public final VistaRadialLoader launcherLoader;
    public final RecyclerView launcherRecycler;
    private final FrameLayout rootView;

    private OppDineLauncherFragmentBinding(FrameLayout frameLayout, VistaRadialLoader vistaRadialLoader, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.launcherLoader = vistaRadialLoader;
        this.launcherRecycler = recyclerView;
    }

    public static OppDineLauncherFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.launcher_loader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA == null || (recyclerViewA = b.a(view, (i = R.id.launcher_recycler))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineLauncherFragmentBinding((FrameLayout) view, vistaRadialLoaderA, recyclerViewA);
    }

    public static OppDineLauncherFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineLauncherFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_launcher_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
