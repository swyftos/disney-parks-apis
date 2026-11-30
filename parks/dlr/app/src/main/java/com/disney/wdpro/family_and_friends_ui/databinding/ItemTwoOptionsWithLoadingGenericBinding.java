package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemTwoOptionsWithLoadingGenericBinding implements a {
    public final LinearLayout container;
    public final View fadeView;
    public final VistaRadialLoader optionsLoader;
    private final RelativeLayout rootView;

    private ItemTwoOptionsWithLoadingGenericBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, View view, VistaRadialLoader vistaRadialLoader) {
        this.rootView = relativeLayout;
        this.container = linearLayout;
        this.fadeView = view;
        this.optionsLoader = vistaRadialLoader;
    }

    public static ItemTwoOptionsWithLoadingGenericBinding bind(View view) {
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout == null || (viewA = b.a(view, (i = R.id.fade_view))) == null || (vistaRadialLoaderA = b.a(view, (i = R.id.options_loader))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemTwoOptionsWithLoadingGenericBinding((RelativeLayout) view, linearLayout, viewA, vistaRadialLoaderA);
    }

    public static ItemTwoOptionsWithLoadingGenericBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemTwoOptionsWithLoadingGenericBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_two_options_with_loading_generic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
