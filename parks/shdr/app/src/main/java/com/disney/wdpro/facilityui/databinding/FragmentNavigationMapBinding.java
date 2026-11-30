package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentNavigationMapBinding implements ViewBinding {
    public final MaterialTextView exitTitle;
    public final ViewNavigationMapLocationLayoutBinding navigationLocationLayout;
    public final ViewNavigationMapNotificationLayoutBinding navigationNotificationLayout;
    private final ConstraintLayout rootView;
    public final LinearLayoutCompat viewMapButtons;

    private FragmentNavigationMapBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, ViewNavigationMapLocationLayoutBinding viewNavigationMapLocationLayoutBinding, ViewNavigationMapNotificationLayoutBinding viewNavigationMapNotificationLayoutBinding, LinearLayoutCompat linearLayoutCompat) {
        this.rootView = constraintLayout;
        this.exitTitle = materialTextView;
        this.navigationLocationLayout = viewNavigationMapLocationLayoutBinding;
        this.navigationNotificationLayout = viewNavigationMapNotificationLayoutBinding;
        this.viewMapButtons = linearLayoutCompat;
    }

    public static FragmentNavigationMapBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.exitTitle;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.navigationLocationLayout))) != null) {
            ViewNavigationMapLocationLayoutBinding viewNavigationMapLocationLayoutBindingBind = ViewNavigationMapLocationLayoutBinding.bind(viewFindChildViewById);
            i = R.id.navigationNotificationLayout;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (viewFindChildViewById2 != null) {
                ViewNavigationMapNotificationLayoutBinding viewNavigationMapNotificationLayoutBindingBind = ViewNavigationMapNotificationLayoutBinding.bind(viewFindChildViewById2);
                i = R.id.viewMapButtons;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat != null) {
                    return new FragmentNavigationMapBinding((ConstraintLayout) view, materialTextView, viewNavigationMapLocationLayoutBindingBind, viewNavigationMapNotificationLayoutBindingBind, linearLayoutCompat);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentNavigationMapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentNavigationMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_navigation_map, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
