package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentQrAddGuestBinding implements a {
    public final GlueTextHyperionButton addGuestBtn;
    public final RecyclerView recyclerViewAddAGuest;
    private final RelativeLayout rootView;
    public final ScannedGuestSectionBinding scannedGuestSection;
    public final View separator;

    private FragmentQrAddGuestBinding(RelativeLayout relativeLayout, GlueTextHyperionButton glueTextHyperionButton, RecyclerView recyclerView, ScannedGuestSectionBinding scannedGuestSectionBinding, View view) {
        this.rootView = relativeLayout;
        this.addGuestBtn = glueTextHyperionButton;
        this.recyclerViewAddAGuest = recyclerView;
        this.scannedGuestSection = scannedGuestSectionBinding;
        this.separator = view;
    }

    public static FragmentQrAddGuestBinding bind(View view) {
        RecyclerView recyclerViewA;
        View viewA;
        int i = R.id.add_guest_btn;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null && (recyclerViewA = b.a(view, (i = R.id.recycler_view_add_a_guest))) != null && (viewA = b.a(view, (i = R.id.scanned_guest_section))) != null) {
            ScannedGuestSectionBinding scannedGuestSectionBindingBind = ScannedGuestSectionBinding.bind(viewA);
            i = R.id.separator;
            View viewA2 = b.a(view, i);
            if (viewA2 != null) {
                return new FragmentQrAddGuestBinding((RelativeLayout) view, glueTextHyperionButton, recyclerViewA, scannedGuestSectionBindingBind, viewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentQrAddGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentQrAddGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_qr_add_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
