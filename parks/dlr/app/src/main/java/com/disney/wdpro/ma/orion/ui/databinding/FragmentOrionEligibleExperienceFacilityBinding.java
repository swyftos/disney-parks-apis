package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionEligibleExperienceFacilityBinding implements a {
    public final Barrier barrier;
    public final TextView height;
    public final ImageView image;
    public final TextView name;
    public final TextView park;
    private final ConstraintLayout rootView;

    private FragmentOrionEligibleExperienceFacilityBinding(ConstraintLayout constraintLayout, Barrier barrier, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.barrier = barrier;
        this.height = textView;
        this.image = imageView;
        this.name = textView2;
        this.park = textView3;
    }

    public static FragmentOrionEligibleExperienceFacilityBinding bind(View view) {
        int i = R.id.barrier;
        Barrier barrierA = b.a(view, i);
        if (barrierA != null) {
            i = R.id.height;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.image;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.name;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.park;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new FragmentOrionEligibleExperienceFacilityBinding((ConstraintLayout) view, barrierA, textView, imageView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionEligibleExperienceFacilityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionEligibleExperienceFacilityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_eligible_experience_facility, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
