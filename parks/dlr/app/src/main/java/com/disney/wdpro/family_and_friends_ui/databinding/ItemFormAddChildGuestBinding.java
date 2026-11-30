package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestChildForm;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemFormAddChildGuestBinding implements a {
    private final ManagedGuestChildForm rootView;

    private ItemFormAddChildGuestBinding(ManagedGuestChildForm managedGuestChildForm) {
        this.rootView = managedGuestChildForm;
    }

    public static ItemFormAddChildGuestBinding bind(View view) {
        if (view != null) {
            return new ItemFormAddChildGuestBinding((ManagedGuestChildForm) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemFormAddChildGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFormAddChildGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_form_add_child_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ManagedGuestChildForm getRoot() {
        return this.rootView;
    }
}
