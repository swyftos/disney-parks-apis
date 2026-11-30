package com.disney.wdpro.ma.das.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.view.DasPrimaryPartyGuestView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartyPrimaryGuestWithCtaBinding implements a {
    public final TextView dasCtaText;
    public final ConstraintLayout dasPartyPrimaryGuestWithCtaContainer;
    public final DasPrimaryPartyGuestView dasPrimaryPartyGuest;
    private final ConstraintLayout rootView;

    private DasPartyPrimaryGuestWithCtaBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, DasPrimaryPartyGuestView dasPrimaryPartyGuestView) {
        this.rootView = constraintLayout;
        this.dasCtaText = textView;
        this.dasPartyPrimaryGuestWithCtaContainer = constraintLayout2;
        this.dasPrimaryPartyGuest = dasPrimaryPartyGuestView;
    }

    public static DasPartyPrimaryGuestWithCtaBinding bind(View view) {
        int i = R.id.dasCtaText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.dasPrimaryPartyGuest;
            DasPrimaryPartyGuestView dasPrimaryPartyGuestView = (DasPrimaryPartyGuestView) b.a(view, i2);
            if (dasPrimaryPartyGuestView != null) {
                return new DasPartyPrimaryGuestWithCtaBinding(constraintLayout, textView, constraintLayout, dasPrimaryPartyGuestView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DasPartyPrimaryGuestWithCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DasPartyPrimaryGuestWithCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.das_party_primary_guest_with_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
