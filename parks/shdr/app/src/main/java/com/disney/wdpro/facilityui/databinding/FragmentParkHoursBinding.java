package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentParkHoursBinding implements ViewBinding {
    public final Loader parkHoursLoader;
    public final RecyclerView parkHoursRecycler;
    private final LinearLayout rootView;

    private FragmentParkHoursBinding(LinearLayout linearLayout, Loader loader, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.parkHoursLoader = loader;
        this.parkHoursRecycler = recyclerView;
    }

    public static FragmentParkHoursBinding bind(View view) {
        int i = R.id.park_hours_loader;
        Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
        if (loader != null) {
            i = R.id.park_hours_recycler;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                return new FragmentParkHoursBinding((LinearLayout) view, loader, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentParkHoursBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentParkHoursBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_park_hours, viewGroup, false);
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
