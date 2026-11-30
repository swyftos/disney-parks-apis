package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentQrFindAMatchBinding implements a {
    public final GlueTextHyperionButton addGuestButton;
    public final LinearLayout buttonContainer;
    public final Loader confirmLoader;
    public final RelativeLayout confirmTransparency;
    public final GlueTextHyperionButton continueButton;
    public final VistaRadialLoader familyAndFriendsLoader;
    public final RecyclerView recyclerViewFindMatch;
    private final RelativeLayout rootView;
    public final ScannedGuestSectionBinding scannedGuestSection;
    public final View separator;

    private FragmentQrFindAMatchBinding(RelativeLayout relativeLayout, GlueTextHyperionButton glueTextHyperionButton, LinearLayout linearLayout, Loader loader, RelativeLayout relativeLayout2, GlueTextHyperionButton glueTextHyperionButton2, VistaRadialLoader vistaRadialLoader, RecyclerView recyclerView, ScannedGuestSectionBinding scannedGuestSectionBinding, View view) {
        this.rootView = relativeLayout;
        this.addGuestButton = glueTextHyperionButton;
        this.buttonContainer = linearLayout;
        this.confirmLoader = loader;
        this.confirmTransparency = relativeLayout2;
        this.continueButton = glueTextHyperionButton2;
        this.familyAndFriendsLoader = vistaRadialLoader;
        this.recyclerViewFindMatch = recyclerView;
        this.scannedGuestSection = scannedGuestSectionBinding;
        this.separator = view;
    }

    public static FragmentQrFindAMatchBinding bind(View view) {
        Loader loaderA;
        VistaRadialLoader vistaRadialLoaderA;
        RecyclerView recyclerViewA;
        View viewA;
        int i = R.id.add_guest_button;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.button_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (loaderA = b.a(view, (i = R.id.confirm_loader))) != null) {
                i = R.id.confirm_transparency;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    i = R.id.continue_button;
                    GlueTextHyperionButton glueTextHyperionButton2 = (GlueTextHyperionButton) b.a(view, i);
                    if (glueTextHyperionButton2 != null && (vistaRadialLoaderA = b.a(view, (i = R.id.family_and_friends_loader))) != null && (recyclerViewA = b.a(view, (i = R.id.recycler_view_find_match))) != null && (viewA = b.a(view, (i = R.id.scanned_guest_section))) != null) {
                        ScannedGuestSectionBinding scannedGuestSectionBindingBind = ScannedGuestSectionBinding.bind(viewA);
                        i = R.id.separator;
                        View viewA2 = b.a(view, i);
                        if (viewA2 != null) {
                            return new FragmentQrFindAMatchBinding((RelativeLayout) view, glueTextHyperionButton, linearLayout, loaderA, relativeLayout, glueTextHyperionButton2, vistaRadialLoaderA, recyclerViewA, scannedGuestSectionBindingBind, viewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentQrFindAMatchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentQrFindAMatchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_qr_find_a_match, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
