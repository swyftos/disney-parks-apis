package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MapEntranceExitPinBinding implements ViewBinding {
    public final AppCompatImageView labelIv;
    public final AppCompatImageView leftTopImg;
    public final FrameLayout pinEntranceExitCL;
    public final AppCompatImageView pinEntranceExitIcon;
    public final TextView pinEntranceLabelTv;
    public final TextView pinEntranceTitleTv;
    private final FrameLayout rootView;
    public final AppCompatImageView selectedPinEntranceExitIcon;
    public final LinearLayout viewWaittime;
    public final TextView waitTimeLabelTv;
    public final TextView waitTimeTv;

    private MapEntranceExitPinBinding(FrameLayout frameLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FrameLayout frameLayout2, AppCompatImageView appCompatImageView3, TextView textView, TextView textView2, AppCompatImageView appCompatImageView4, LinearLayout linearLayout, TextView textView3, TextView textView4) {
        this.rootView = frameLayout;
        this.labelIv = appCompatImageView;
        this.leftTopImg = appCompatImageView2;
        this.pinEntranceExitCL = frameLayout2;
        this.pinEntranceExitIcon = appCompatImageView3;
        this.pinEntranceLabelTv = textView;
        this.pinEntranceTitleTv = textView2;
        this.selectedPinEntranceExitIcon = appCompatImageView4;
        this.viewWaittime = linearLayout;
        this.waitTimeLabelTv = textView3;
        this.waitTimeTv = textView4;
    }

    public static MapEntranceExitPinBinding bind(View view) {
        int i = R.id.labelIv;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.left_top_img;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView2 != null) {
                i = R.id.pinEntranceExitCL;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.pinEntranceExitIcon;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView3 != null) {
                        i = R.id.pinEntranceLabelTv;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.pinEntranceTitleTv;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.selectedPinEntranceExitIcon;
                                AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                if (appCompatImageView4 != null) {
                                    i = R.id.view_waittime;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.waitTimeLabelTv;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.waitTimeTv;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                return new MapEntranceExitPinBinding((FrameLayout) view, appCompatImageView, appCompatImageView2, frameLayout, appCompatImageView3, textView, textView2, appCompatImageView4, linearLayout, textView3, textView4);
                                            }
                                        }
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

    public static MapEntranceExitPinBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MapEntranceExitPinBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.map_entrance_exit_pin, viewGroup, false);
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
