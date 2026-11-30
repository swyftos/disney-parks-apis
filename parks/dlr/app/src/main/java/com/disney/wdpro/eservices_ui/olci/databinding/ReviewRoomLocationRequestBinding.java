package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewRoomLocationRequestBinding implements a {
    public final Button btnEditRoomLocation;
    public final TextView roomLocationRequestTitle;
    private final ConstraintLayout rootView;
    public final AppCompatTextView txtRoomLocationRequestOne;
    public final AppCompatTextView txtRoomLocationRequestTwo;
    public final AppCompatTextView txtRoomReadyOverLocation;

    private ReviewRoomLocationRequestBinding(ConstraintLayout constraintLayout, Button button, TextView textView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.btnEditRoomLocation = button;
        this.roomLocationRequestTitle = textView;
        this.txtRoomLocationRequestOne = appCompatTextView;
        this.txtRoomLocationRequestTwo = appCompatTextView2;
        this.txtRoomReadyOverLocation = appCompatTextView3;
    }

    public static ReviewRoomLocationRequestBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        int i = R.id.btn_edit_room_location;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.room_location_request_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (appCompatTextViewA = b.a(view, (i = R.id.txt_room_location_request_one))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.txt_room_location_request_two))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.txt_room_ready_over_location))) != null) {
                return new ReviewRoomLocationRequestBinding((ConstraintLayout) view, button, textView, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReviewRoomLocationRequestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReviewRoomLocationRequestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.review_room_location_request, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
