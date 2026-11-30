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
public final class FragmentUnavailableBinding implements a {
    public final Button ctaButton1;
    public final Button ctaButton2;
    private final ConstraintLayout rootView;
    public final TextView unavailableDescription;
    public final TextView unavailableTitle;

    private FragmentUnavailableBinding(ConstraintLayout constraintLayout, Button button, Button button2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ctaButton1 = button;
        this.ctaButton2 = button2;
        this.unavailableDescription = textView;
        this.unavailableTitle = textView2;
    }

    public static FragmentUnavailableBinding bind(View view) {
        int i = R.id.cta_button_1;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.cta_button_2;
            Button button2 = (Button) b.a(view, i);
            if (button2 != null) {
                i = R.id.unavailable_description;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.unavailable_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new FragmentUnavailableBinding((ConstraintLayout) view, button, button2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentUnavailableBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentUnavailableBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_unavailable, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
