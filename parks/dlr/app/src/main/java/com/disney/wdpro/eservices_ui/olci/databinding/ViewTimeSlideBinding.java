package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ViewTimeSlideBinding implements a {
    public final AppCompatButton modifyTimeButton;
    private final AppCompatButton rootView;

    private ViewTimeSlideBinding(AppCompatButton appCompatButton, AppCompatButton appCompatButton2) {
        this.rootView = appCompatButton;
        this.modifyTimeButton = appCompatButton2;
    }

    public static ViewTimeSlideBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        AppCompatButton appCompatButton = (AppCompatButton) view;
        return new ViewTimeSlideBinding(appCompatButton, appCompatButton);
    }

    public static ViewTimeSlideBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewTimeSlideBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_time_slide, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public AppCompatButton getRoot() {
        return this.rootView;
    }
}
