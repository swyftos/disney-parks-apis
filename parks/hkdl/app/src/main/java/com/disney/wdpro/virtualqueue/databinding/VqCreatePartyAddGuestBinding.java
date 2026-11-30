package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqCreatePartyAddGuestBinding implements a {
    public final Button addGuest;
    public final View addGuestTopLine;
    private final ConstraintLayout rootView;

    private VqCreatePartyAddGuestBinding(ConstraintLayout constraintLayout, Button button, View view) {
        this.rootView = constraintLayout;
        this.addGuest = button;
        this.addGuestTopLine = view;
    }

    public static VqCreatePartyAddGuestBinding bind(View view) {
        View viewA;
        int i = R.id.addGuest;
        Button button = (Button) b.a(view, i);
        if (button == null || (viewA = b.a(view, (i = R.id.addGuestTopLine))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new VqCreatePartyAddGuestBinding((ConstraintLayout) view, button, viewA);
    }

    public static VqCreatePartyAddGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCreatePartyAddGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_create_party_add_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
