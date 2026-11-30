package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewTabGroupCalendarTimeBinding implements ViewBinding {
    private final LinearLayoutCompat rootView;
    public final MaterialTextView tabGroupCalendarTimeClose;
    public final LinearLayoutCompat tabGroupCalendarTimeCloseLayout;
    public final MaterialTextView tabGroupCalendarTimeEnd;
    public final LinearLayoutCompat tabGroupCalendarTimeLayout;
    public final LinearLayoutCompat tabGroupCalendarTimeOpenLayout;
    public final MaterialTextView tabGroupCalendarTimeStart;

    private ViewTabGroupCalendarTimeBinding(LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat3, LinearLayoutCompat linearLayoutCompat4, MaterialTextView materialTextView3) {
        this.rootView = linearLayoutCompat;
        this.tabGroupCalendarTimeClose = materialTextView;
        this.tabGroupCalendarTimeCloseLayout = linearLayoutCompat2;
        this.tabGroupCalendarTimeEnd = materialTextView2;
        this.tabGroupCalendarTimeLayout = linearLayoutCompat3;
        this.tabGroupCalendarTimeOpenLayout = linearLayoutCompat4;
        this.tabGroupCalendarTimeStart = materialTextView3;
    }

    public static ViewTabGroupCalendarTimeBinding bind(View view) {
        int i = R.id.tabGroupCalendarTimeClose;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.tabGroupCalendarTimeCloseLayout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.tabGroupCalendarTimeEnd;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) view;
                    i = R.id.tabGroupCalendarTimeOpenLayout;
                    LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat3 != null) {
                        i = R.id.tabGroupCalendarTimeStart;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null) {
                            return new ViewTabGroupCalendarTimeBinding(linearLayoutCompat2, materialTextView, linearLayoutCompat, materialTextView2, linearLayoutCompat2, linearLayoutCompat3, materialTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewTabGroupCalendarTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewTabGroupCalendarTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_tab_group_calendar_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
