package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentMaintenanceBinding implements a {
    public final Button maintenanceCtaButton;
    public final TextView maintenanceDescription;
    public final TextView maintenanceTitle;
    private final ConstraintLayout rootView;

    private FragmentMaintenanceBinding(ConstraintLayout constraintLayout, Button button, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.maintenanceCtaButton = button;
        this.maintenanceDescription = textView;
        this.maintenanceTitle = textView2;
    }

    public static FragmentMaintenanceBinding bind(View view) {
        int i = R.id.maintenance_cta_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.maintenance_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.maintenance_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentMaintenanceBinding((ConstraintLayout) view, button, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMaintenanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMaintenanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_maintenance, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
