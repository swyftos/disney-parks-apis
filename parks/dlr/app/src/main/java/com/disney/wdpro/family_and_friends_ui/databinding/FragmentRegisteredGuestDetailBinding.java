package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableCopyParagraphView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentRegisteredGuestDetailBinding implements a {
    public final CallToActionView confirmationView;
    public final View hoverView;
    public final View hoverViewBottom;
    public final VistaRadialLoader loader;
    public final ExpandableCopyParagraphView norgieRegisteredGuest;
    private final ScrollView rootView;

    private FragmentRegisteredGuestDetailBinding(ScrollView scrollView, CallToActionView callToActionView, View view, View view2, VistaRadialLoader vistaRadialLoader, ExpandableCopyParagraphView expandableCopyParagraphView) {
        this.rootView = scrollView;
        this.confirmationView = callToActionView;
        this.hoverView = view;
        this.hoverViewBottom = view2;
        this.loader = vistaRadialLoader;
        this.norgieRegisteredGuest = expandableCopyParagraphView;
    }

    public static FragmentRegisteredGuestDetailBinding bind(View view) {
        View viewA;
        View viewA2;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.confirmation_view;
        CallToActionView callToActionView = (CallToActionView) b.a(view, i);
        if (callToActionView != null && (viewA = b.a(view, (i = R.id.hover_view))) != null && (viewA2 = b.a(view, (i = R.id.hover_view_bottom))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loader))) != null) {
            i = R.id.norgie_registered_guest;
            ExpandableCopyParagraphView expandableCopyParagraphView = (ExpandableCopyParagraphView) b.a(view, i);
            if (expandableCopyParagraphView != null) {
                return new FragmentRegisteredGuestDetailBinding((ScrollView) view, callToActionView, viewA, viewA2, vistaRadialLoaderA, expandableCopyParagraphView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentRegisteredGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentRegisteredGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_registered_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
