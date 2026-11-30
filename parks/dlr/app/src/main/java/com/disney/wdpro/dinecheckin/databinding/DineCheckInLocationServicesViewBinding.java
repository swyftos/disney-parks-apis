package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInLocationServicesViewBinding implements a {
    public final TextView errorIconTextView;
    public final TextView headerTextView;
    public final Button locationServicesButton;
    private final ConstraintLayout rootView;
    public final TextView subHeaderTextView;

    private DineCheckInLocationServicesViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, Button button, TextView textView3) {
        this.rootView = constraintLayout;
        this.errorIconTextView = textView;
        this.headerTextView = textView2;
        this.locationServicesButton = button;
        this.subHeaderTextView = textView3;
    }

    public static DineCheckInLocationServicesViewBinding bind(View view) {
        int i = R.id.errorIconTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.headerTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.locationServicesButton;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    i = R.id.subHeaderTextView;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new DineCheckInLocationServicesViewBinding((ConstraintLayout) view, textView, textView2, button, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInLocationServicesViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInLocationServicesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_location_services_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
