package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ActionSectionBinding implements a {
    public final AppCompatTextView actionDescription;
    public final Button actionFindLocation;
    public final AppCompatTextView actionFindLocationManually;
    public final LottieAnimationView actionImage;
    public final AppCompatTextView actionTitle;
    public final GuestParkingInformationBinding includeGuestParkingInformation;
    private final ConstraintLayout rootView;

    private ActionSectionBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, Button button, AppCompatTextView appCompatTextView2, LottieAnimationView lottieAnimationView, AppCompatTextView appCompatTextView3, GuestParkingInformationBinding guestParkingInformationBinding) {
        this.rootView = constraintLayout;
        this.actionDescription = appCompatTextView;
        this.actionFindLocation = button;
        this.actionFindLocationManually = appCompatTextView2;
        this.actionImage = lottieAnimationView;
        this.actionTitle = appCompatTextView3;
        this.includeGuestParkingInformation = guestParkingInformationBinding;
    }

    public static ActionSectionBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        LottieAnimationView lottieAnimationViewA;
        AppCompatTextView appCompatTextViewA2;
        View viewA;
        int i = R.id.action_description;
        AppCompatTextView appCompatTextViewA3 = b.a(view, i);
        if (appCompatTextViewA3 != null) {
            i = R.id.action_find_location;
            Button button = (Button) b.a(view, i);
            if (button != null && (appCompatTextViewA = b.a(view, (i = R.id.action_find_location_manually))) != null && (lottieAnimationViewA = b.a(view, (i = R.id.action_image))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.action_title))) != null && (viewA = b.a(view, (i = R.id.include_guest_parking_information))) != null) {
                return new ActionSectionBinding((ConstraintLayout) view, appCompatTextViewA3, button, appCompatTextViewA, lottieAnimationViewA, appCompatTextViewA2, GuestParkingInformationBinding.bind(viewA));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActionSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActionSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.action_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
