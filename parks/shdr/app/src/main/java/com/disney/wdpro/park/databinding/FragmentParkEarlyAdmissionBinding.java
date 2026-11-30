package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.park.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentParkEarlyAdmissionBinding implements ViewBinding {
    private final LinearLayout rootView;

    private FragmentParkEarlyAdmissionBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static FragmentParkEarlyAdmissionBinding bind(View view) {
        if (view != null) {
            return new FragmentParkEarlyAdmissionBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static FragmentParkEarlyAdmissionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentParkEarlyAdmissionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_park_early_admission, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
