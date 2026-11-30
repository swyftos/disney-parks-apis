package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentOwnedGuestEditBinding implements a {
    public final GlueTextHyperionButton ownedGuestEditBtn;
    public final ManagedGuestForm ownedGuestEditForm;
    private final RelativeLayout rootView;

    private FragmentOwnedGuestEditBinding(RelativeLayout relativeLayout, GlueTextHyperionButton glueTextHyperionButton, ManagedGuestForm managedGuestForm) {
        this.rootView = relativeLayout;
        this.ownedGuestEditBtn = glueTextHyperionButton;
        this.ownedGuestEditForm = managedGuestForm;
    }

    public static FragmentOwnedGuestEditBinding bind(View view) {
        int i = R.id.owned_guest_edit_btn;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.owned_guest_edit_form;
            ManagedGuestForm managedGuestForm = (ManagedGuestForm) b.a(view, i);
            if (managedGuestForm != null) {
                return new FragmentOwnedGuestEditBinding((RelativeLayout) view, glueTextHyperionButton, managedGuestForm);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOwnedGuestEditBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOwnedGuestEditBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_owned_guest_edit, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
