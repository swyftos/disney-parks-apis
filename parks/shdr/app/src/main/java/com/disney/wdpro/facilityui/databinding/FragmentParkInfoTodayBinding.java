package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.PinnedSectionListView;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentParkInfoTodayBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final PinnedSectionListView todayList;
    public final Loader todayLoader;
    public final View viewTopGradient;

    private FragmentParkInfoTodayBinding(LinearLayout linearLayout, PinnedSectionListView pinnedSectionListView, Loader loader, View view) {
        this.rootView = linearLayout;
        this.todayList = pinnedSectionListView;
        this.todayLoader = loader;
        this.viewTopGradient = view;
    }

    public static FragmentParkInfoTodayBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.today_list;
        PinnedSectionListView pinnedSectionListView = (PinnedSectionListView) ViewBindings.findChildViewById(view, i);
        if (pinnedSectionListView != null) {
            i = R.id.today_loader;
            Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
            if (loader != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_top_gradient))) != null) {
                return new FragmentParkInfoTodayBinding((LinearLayout) view, pinnedSectionListView, loader, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentParkInfoTodayBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentParkInfoTodayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_park_info_today, viewGroup, false);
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
