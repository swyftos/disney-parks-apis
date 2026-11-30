package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCheckableButton;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInDietaryRequestListItemBinding implements a {
    public final CheckInCheckableButton dineCheckInDietaryRequestButton;
    private final CheckInCheckableButton rootView;

    private DineCheckInDietaryRequestListItemBinding(CheckInCheckableButton checkInCheckableButton, CheckInCheckableButton checkInCheckableButton2) {
        this.rootView = checkInCheckableButton;
        this.dineCheckInDietaryRequestButton = checkInCheckableButton2;
    }

    public static DineCheckInDietaryRequestListItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CheckInCheckableButton checkInCheckableButton = (CheckInCheckableButton) view;
        return new DineCheckInDietaryRequestListItemBinding(checkInCheckableButton, checkInCheckableButton);
    }

    public static DineCheckInDietaryRequestListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInDietaryRequestListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_dietary_request_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CheckInCheckableButton getRoot() {
        return this.rootView;
    }
}
