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
public final class ViewParkHourItemBinding implements ViewBinding {
    public final MaterialTextView dateTextView;
    public final LinearLayoutCompat rootView;
    private final LinearLayoutCompat rootView_;
    public final MaterialTextView subTitleTextView;
    public final LinearLayoutCompat timeCloseLayout;
    public final MaterialTextView timeCloseTextView;
    public final MaterialTextView timeEnd;
    public final LinearLayoutCompat timeOpenLayout;
    public final MaterialTextView timeStart;
    public final MaterialTextView titleTextView;

    private ViewParkHourItemBinding(LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat3, MaterialTextView materialTextView3, MaterialTextView materialTextView4, LinearLayoutCompat linearLayoutCompat4, MaterialTextView materialTextView5, MaterialTextView materialTextView6) {
        this.rootView_ = linearLayoutCompat;
        this.dateTextView = materialTextView;
        this.rootView = linearLayoutCompat2;
        this.subTitleTextView = materialTextView2;
        this.timeCloseLayout = linearLayoutCompat3;
        this.timeCloseTextView = materialTextView3;
        this.timeEnd = materialTextView4;
        this.timeOpenLayout = linearLayoutCompat4;
        this.timeStart = materialTextView5;
        this.titleTextView = materialTextView6;
    }

    public static ViewParkHourItemBinding bind(View view) {
        int i = R.id.date_text_view;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
            i = R.id.sub_title_text_view;
            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView2 != null) {
                i = R.id.time_close_layout;
                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat2 != null) {
                    i = R.id.time_close_text_view;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.time_end;
                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView4 != null) {
                            i = R.id.time_open_layout;
                            LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                            if (linearLayoutCompat3 != null) {
                                i = R.id.time_start;
                                MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView5 != null) {
                                    i = R.id.title_text_view;
                                    MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView6 != null) {
                                        return new ViewParkHourItemBinding(linearLayoutCompat, materialTextView, linearLayoutCompat, materialTextView2, linearLayoutCompat2, materialTextView3, materialTextView4, linearLayoutCompat3, materialTextView5, materialTextView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewParkHourItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewParkHourItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_park_hour_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView_;
    }
}
