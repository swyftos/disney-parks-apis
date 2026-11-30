package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqTripsIneligibleGuestItemBinding implements a {
    public final CheckBox guestCheckBox;
    public final TextView guestConflict;
    public final ImageView guestIcon;
    public final ConstraintLayout guestItem;
    public final TextView guestName;
    public final LinearLayout guestNameContainer;
    public final TextView guestPeptasiaIcon;
    private final ConstraintLayout rootView;

    private VqTripsIneligibleGuestItemBinding(ConstraintLayout constraintLayout, CheckBox checkBox, TextView textView, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView2, LinearLayout linearLayout, TextView textView3) {
        this.rootView = constraintLayout;
        this.guestCheckBox = checkBox;
        this.guestConflict = textView;
        this.guestIcon = imageView;
        this.guestItem = constraintLayout2;
        this.guestName = textView2;
        this.guestNameContainer = linearLayout;
        this.guestPeptasiaIcon = textView3;
    }

    public static VqTripsIneligibleGuestItemBinding bind(View view) {
        int i = R.id.guestCheckBox;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            i = R.id.guestConflict;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.guestIcon;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.guestName;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.guestNameContainer;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.guestPeptasiaIcon;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                return new VqTripsIneligibleGuestItemBinding(constraintLayout, checkBox, textView, imageView, constraintLayout, textView2, linearLayout, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqTripsIneligibleGuestItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqTripsIneligibleGuestItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_trips_ineligible_guest_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
