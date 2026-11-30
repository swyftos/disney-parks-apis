package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TimeButtonBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final AvenirTextView timeButton;

    private TimeButtonBinding(RelativeLayout relativeLayout, AvenirTextView avenirTextView) {
        this.rootView = relativeLayout;
        this.timeButton = avenirTextView;
    }

    public static TimeButtonBinding bind(View view) {
        int i = R.id.timeButton;
        AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
        if (avenirTextView != null) {
            return new TimeButtonBinding((RelativeLayout) view, avenirTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TimeButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TimeButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.time_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
