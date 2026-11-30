package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemFormAddGuestBinding implements a {
    private final ManagedGuestForm rootView;

    private ItemFormAddGuestBinding(ManagedGuestForm managedGuestForm) {
        this.rootView = managedGuestForm;
    }

    public static ItemFormAddGuestBinding bind(View view) {
        if (view != null) {
            return new ItemFormAddGuestBinding((ManagedGuestForm) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemFormAddGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFormAddGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_form_add_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ManagedGuestForm getRoot() {
        return this.rootView;
    }
}
