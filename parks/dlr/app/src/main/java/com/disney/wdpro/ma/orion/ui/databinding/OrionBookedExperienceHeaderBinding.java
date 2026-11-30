package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceHeaderBinding implements a {
    public final ConstraintLayout bookedExperienceHeader;
    private final ConstraintLayout rootView;
    public final TextView tvExperienceDate;
    public final TextView tvExperienceSubtitle;
    public final TextView tvExperienceTitle;

    private OrionBookedExperienceHeaderBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.bookedExperienceHeader = constraintLayout2;
        this.tvExperienceDate = textView;
        this.tvExperienceSubtitle = textView2;
        this.tvExperienceTitle = textView3;
    }

    public static OrionBookedExperienceHeaderBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.tvExperienceDate;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tvExperienceSubtitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.tvExperienceTitle;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new OrionBookedExperienceHeaderBinding(constraintLayout, constraintLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionBookedExperienceHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionBookedExperienceHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_booked_experience_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
