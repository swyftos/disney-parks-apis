package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentPinsBinding implements a {
    public final Button btnSave;
    public final LinearLayout pinsContainer;
    public final ScrollView pinsScroll;
    private final ConstraintLayout rootView;

    private FragmentPinsBinding(ConstraintLayout constraintLayout, Button button, LinearLayout linearLayout, ScrollView scrollView) {
        this.rootView = constraintLayout;
        this.btnSave = button;
        this.pinsContainer = linearLayout;
        this.pinsScroll = scrollView;
    }

    public static FragmentPinsBinding bind(View view) {
        int i = R.id.btn_save;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.pins_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.pins_scroll;
                ScrollView scrollView = (ScrollView) b.a(view, i);
                if (scrollView != null) {
                    return new FragmentPinsBinding((ConstraintLayout) view, button, linearLayout, scrollView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPinsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPinsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pins, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
