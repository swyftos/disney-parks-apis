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
public final class ResortRoomTypeBinding implements a {
    public final AppCompatTextView roomTypeLabel;
    public final ConstraintLayout roomTypeLayout;
    public final AppCompatTextView roomTypeValue;
    private final ConstraintLayout rootView;

    private ResortRoomTypeBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.roomTypeLabel = appCompatTextView;
        this.roomTypeLayout = constraintLayout2;
        this.roomTypeValue = appCompatTextView2;
    }

    public static ResortRoomTypeBinding bind(View view) {
        int i = R.id.room_type_label;
        AppCompatTextView appCompatTextViewA = b.a(view, i);
        if (appCompatTextViewA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.room_type_value;
            AppCompatTextView appCompatTextViewA2 = b.a(view, i2);
            if (appCompatTextViewA2 != null) {
                return new ResortRoomTypeBinding(constraintLayout, appCompatTextViewA, constraintLayout, appCompatTextViewA2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortRoomTypeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortRoomTypeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_room_type, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
