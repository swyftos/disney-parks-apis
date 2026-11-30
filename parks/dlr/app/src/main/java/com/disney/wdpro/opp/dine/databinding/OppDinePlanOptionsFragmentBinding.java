package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanOptionsFragmentBinding implements a {
    public final Loader oppDinePlanOptionsLoader;
    public final FrameLayout oppDinePlanOptionsLoaderContainer;
    public final Button oppDinePlanOptionsSaveBtn;
    public final RecyclerView oppDinePlanRecyclerView;
    private final RelativeLayout rootView;

    private OppDinePlanOptionsFragmentBinding(RelativeLayout relativeLayout, Loader loader, FrameLayout frameLayout, Button button, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.oppDinePlanOptionsLoader = loader;
        this.oppDinePlanOptionsLoaderContainer = frameLayout;
        this.oppDinePlanOptionsSaveBtn = button;
        this.oppDinePlanRecyclerView = recyclerView;
    }

    public static OppDinePlanOptionsFragmentBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.opp_dine_plan_options_loader;
        Loader loaderA = b.a(view, i);
        if (loaderA != null) {
            i = R.id.opp_dine_plan_options_loader_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.opp_dine_plan_options_save_btn;
                Button button = (Button) b.a(view, i);
                if (button != null && (recyclerViewA = b.a(view, (i = R.id.opp_dine_plan_recycler_view))) != null) {
                    return new OppDinePlanOptionsFragmentBinding((RelativeLayout) view, loaderA, frameLayout, button, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanOptionsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOptionsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_options_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
