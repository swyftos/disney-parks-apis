package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInNotificationBottomSheetBinding implements a {
    public final LinearLayoutCompat notificationHalfStackBackground;
    public final Button notificationHalfStackButtonBottom;
    public final Button notificationHalfStackButtonTop;
    public final ConstraintLayout notificationHalfStackLayout;
    public final TextView notificationHalfStackText;
    private final ConstraintLayout rootView;

    private DineCheckInNotificationBottomSheetBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, Button button, Button button2, ConstraintLayout constraintLayout2, TextView textView) {
        this.rootView = constraintLayout;
        this.notificationHalfStackBackground = linearLayoutCompat;
        this.notificationHalfStackButtonBottom = button;
        this.notificationHalfStackButtonTop = button2;
        this.notificationHalfStackLayout = constraintLayout2;
        this.notificationHalfStackText = textView;
    }

    public static DineCheckInNotificationBottomSheetBinding bind(View view) {
        int i = R.id.notificationHalfStackBackground;
        LinearLayoutCompat linearLayoutCompatA = b.a(view, i);
        if (linearLayoutCompatA != null) {
            i = R.id.notificationHalfStackButtonBottom;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.notificationHalfStackButtonTop;
                Button button2 = (Button) b.a(view, i);
                if (button2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.notificationHalfStackText;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new DineCheckInNotificationBottomSheetBinding(constraintLayout, linearLayoutCompatA, button, button2, constraintLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInNotificationBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInNotificationBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_notification_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
