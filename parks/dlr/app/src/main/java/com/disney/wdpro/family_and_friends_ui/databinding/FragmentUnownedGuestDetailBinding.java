package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentUnownedGuestDetailBinding implements a {
    public final CallToActionView confirmationView;
    public final LinearLayout detailContainer;
    public final View hoverView;
    public final VistaRadialLoader loader;
    private final ScrollView rootView;

    private FragmentUnownedGuestDetailBinding(ScrollView scrollView, CallToActionView callToActionView, LinearLayout linearLayout, View view, VistaRadialLoader vistaRadialLoader) {
        this.rootView = scrollView;
        this.confirmationView = callToActionView;
        this.detailContainer = linearLayout;
        this.hoverView = view;
        this.loader = vistaRadialLoader;
    }

    public static FragmentUnownedGuestDetailBinding bind(View view) {
        View viewA;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.confirmation_view;
        CallToActionView callToActionView = (CallToActionView) b.a(view, i);
        if (callToActionView != null) {
            i = R.id.detail_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (viewA = b.a(view, (i = R.id.hover_view))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loader))) != null) {
                return new FragmentUnownedGuestDetailBinding((ScrollView) view, callToActionView, linearLayout, viewA, vistaRadialLoaderA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentUnownedGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentUnownedGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_unowned_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
