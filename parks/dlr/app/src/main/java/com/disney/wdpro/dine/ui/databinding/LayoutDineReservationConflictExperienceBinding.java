package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineReservationConflictExperienceBinding implements a {
    public final HyperionButton buttonDineExperienceConflict;
    private final LinearLayout rootView;
    public final TextView textviewDineExperienceConflict;

    private LayoutDineReservationConflictExperienceBinding(LinearLayout linearLayout, HyperionButton hyperionButton, TextView textView) {
        this.rootView = linearLayout;
        this.buttonDineExperienceConflict = hyperionButton;
        this.textviewDineExperienceConflict = textView;
    }

    public static LayoutDineReservationConflictExperienceBinding bind(View view) {
        int i = R.id.button_dine_experience_conflict;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.textview_dine_experience_conflict;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new LayoutDineReservationConflictExperienceBinding((LinearLayout) view, hyperionButtonA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineReservationConflictExperienceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineReservationConflictExperienceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_reservation_conflict_experience, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
