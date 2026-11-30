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
public final class DineCheckInSectionCheckInCtaLayoutBinding implements a {
    public final TextView checkInSectionTitle;
    private final ConstraintLayout rootView;
    public final Button startCheckInButton;

    private DineCheckInSectionCheckInCtaLayoutBinding(ConstraintLayout constraintLayout, TextView textView, Button button) {
        this.rootView = constraintLayout;
        this.checkInSectionTitle = textView;
        this.startCheckInButton = button;
    }

    public static DineCheckInSectionCheckInCtaLayoutBinding bind(View view) {
        int i = R.id.checkInSectionTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.startCheckInButton;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                return new DineCheckInSectionCheckInCtaLayoutBinding((ConstraintLayout) view, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInSectionCheckInCtaLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInSectionCheckInCtaLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_section_check_in_cta_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
