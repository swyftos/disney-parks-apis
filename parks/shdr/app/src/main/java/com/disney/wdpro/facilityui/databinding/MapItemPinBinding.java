package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.FontTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MapItemPinBinding implements ViewBinding {
    public final FontTextView fontFacilityType;
    public final AppCompatImageView imgFacilityType;
    public final FrameLayout layoutFacilityType;
    public final AppCompatImageView leftTopImg;
    public final AppCompatImageView rightTopImg;
    private final FrameLayout rootView;
    public final AppCompatImageView selectedImgFacilityType;

    private MapItemPinBinding(FrameLayout frameLayout, FontTextView fontTextView, AppCompatImageView appCompatImageView, FrameLayout frameLayout2, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4) {
        this.rootView = frameLayout;
        this.fontFacilityType = fontTextView;
        this.imgFacilityType = appCompatImageView;
        this.layoutFacilityType = frameLayout2;
        this.leftTopImg = appCompatImageView2;
        this.rightTopImg = appCompatImageView3;
        this.selectedImgFacilityType = appCompatImageView4;
    }

    public static MapItemPinBinding bind(View view) {
        int i = R.id.font_facility_type;
        FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
        if (fontTextView != null) {
            i = R.id.img_facility_type;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R.id.layout_facility_type;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.left_top_img;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView2 != null) {
                        i = R.id.right_top_img;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                        if (appCompatImageView3 != null) {
                            i = R.id.selected_img_facility_type;
                            AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                            if (appCompatImageView4 != null) {
                                return new MapItemPinBinding((FrameLayout) view, fontTextView, appCompatImageView, frameLayout, appCompatImageView2, appCompatImageView3, appCompatImageView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MapItemPinBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MapItemPinBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.map_item_pin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
