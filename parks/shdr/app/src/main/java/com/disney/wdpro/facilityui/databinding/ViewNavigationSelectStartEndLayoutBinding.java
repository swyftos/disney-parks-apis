package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.TrackeableEditText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewNavigationSelectStartEndLayoutBinding implements ViewBinding {
    public final LinearLayoutCompat locationSelectCheckBoxLayout;
    public final TrackeableEditText locationSelectEnd;
    public final LinearLayoutCompat locationSelectImgLayout;
    public final TrackeableEditText locationSelectStart;
    private final View rootView;

    private ViewNavigationSelectStartEndLayoutBinding(View view, LinearLayoutCompat linearLayoutCompat, TrackeableEditText trackeableEditText, LinearLayoutCompat linearLayoutCompat2, TrackeableEditText trackeableEditText2) {
        this.rootView = view;
        this.locationSelectCheckBoxLayout = linearLayoutCompat;
        this.locationSelectEnd = trackeableEditText;
        this.locationSelectImgLayout = linearLayoutCompat2;
        this.locationSelectStart = trackeableEditText2;
    }

    public static ViewNavigationSelectStartEndLayoutBinding bind(View view) {
        int i = R.id.locationSelectCheckBoxLayout;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
        if (linearLayoutCompat != null) {
            i = R.id.locationSelectEnd;
            TrackeableEditText trackeableEditText = (TrackeableEditText) ViewBindings.findChildViewById(view, i);
            if (trackeableEditText != null) {
                i = R.id.locationSelectImgLayout;
                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat2 != null) {
                    i = R.id.locationSelectStart;
                    TrackeableEditText trackeableEditText2 = (TrackeableEditText) ViewBindings.findChildViewById(view, i);
                    if (trackeableEditText2 != null) {
                        return new ViewNavigationSelectStartEndLayoutBinding(view, linearLayoutCompat, trackeableEditText, linearLayoutCompat2, trackeableEditText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewNavigationSelectStartEndLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_navigation_select_start_end_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
