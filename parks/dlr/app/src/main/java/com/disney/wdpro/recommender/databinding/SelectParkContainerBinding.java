package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SelectParkContainerBinding implements a {
    public final ConstraintLayout additionalHours;
    public final TextView changeParkCta;
    public final TextView extraMagicHoursText;
    public final TextView parkHopperHoursText;
    public final ImageView parkImage;
    public final TextView parkName;
    public final TextView parkTime;
    private final LinearLayout rootView;
    public final LinearLayout selectParkContainer;
    public final ConstraintLayout selectParkItem;

    private SelectParkContainerBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, TextView textView5, LinearLayout linearLayout2, ConstraintLayout constraintLayout2) {
        this.rootView = linearLayout;
        this.additionalHours = constraintLayout;
        this.changeParkCta = textView;
        this.extraMagicHoursText = textView2;
        this.parkHopperHoursText = textView3;
        this.parkImage = imageView;
        this.parkName = textView4;
        this.parkTime = textView5;
        this.selectParkContainer = linearLayout2;
        this.selectParkItem = constraintLayout2;
    }

    public static SelectParkContainerBinding bind(View view) {
        int i = R.id.additional_hours;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.change_park_cta;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.extra_magic_hours_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.park_hopper_hours_text;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.park_image;
                        ImageView imageView = (ImageView) b.a(view, i);
                        if (imageView != null) {
                            i = R.id.park_name;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.park_time;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    LinearLayout linearLayout = (LinearLayout) view;
                                    i = R.id.select_park_item;
                                    ConstraintLayout constraintLayoutA2 = b.a(view, i);
                                    if (constraintLayoutA2 != null) {
                                        return new SelectParkContainerBinding(linearLayout, constraintLayoutA, textView, textView2, textView3, imageView, textView4, textView5, linearLayout, constraintLayoutA2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SelectParkContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectParkContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_park_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
