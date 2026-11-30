package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortReservationInfoBinding implements a {
    public final AppCompatTextView reservationDates;
    public final ConstraintLayout reservationInfoContainer;
    public final AppCompatTextView resortArea;
    public final AppCompatTextView resortName;
    private final ConstraintLayout rootView;

    private ResortReservationInfoBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.reservationDates = appCompatTextView;
        this.reservationInfoContainer = constraintLayout2;
        this.resortArea = appCompatTextView2;
        this.resortName = appCompatTextView3;
    }

    public static ResortReservationInfoBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.reservation_dates;
        AppCompatTextView appCompatTextViewA2 = b.a(view, i);
        if (appCompatTextViewA2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.resort_area;
            AppCompatTextView appCompatTextViewA3 = b.a(view, i);
            if (appCompatTextViewA3 != null && (appCompatTextViewA = b.a(view, (i = R.id.resort_name))) != null) {
                return new ResortReservationInfoBinding(constraintLayout, appCompatTextViewA2, constraintLayout, appCompatTextViewA3, appCompatTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortReservationInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortReservationInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_reservation_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
