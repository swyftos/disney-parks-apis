package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWaitTimeHeaderLayoutBinding implements a {
    public final ImageButton closeButtonImageView;
    public final TextView locationNameTextView;
    public final TextView locationParkLandTextView;
    private final ConstraintLayout rootView;

    private DineCheckInWaitTimeHeaderLayoutBinding(ConstraintLayout constraintLayout, ImageButton imageButton, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.closeButtonImageView = imageButton;
        this.locationNameTextView = textView;
        this.locationParkLandTextView = textView2;
    }

    public static DineCheckInWaitTimeHeaderLayoutBinding bind(View view) {
        int i = R.id.closeButtonImageView;
        ImageButton imageButton = (ImageButton) b.a(view, i);
        if (imageButton != null) {
            i = R.id.locationNameTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.locationParkLandTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new DineCheckInWaitTimeHeaderLayoutBinding((ConstraintLayout) view, imageButton, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInWaitTimeHeaderLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInWaitTimeHeaderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_wait_time_header_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
