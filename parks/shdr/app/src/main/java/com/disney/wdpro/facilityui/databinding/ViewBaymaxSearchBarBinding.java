package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.TrackeableEditText;
import com.pnikosis.materialishprogress.ProgressWheel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewBaymaxSearchBarBinding implements ViewBinding {
    public final FrameLayout imgClose;
    public final ImageView imgSearch;
    public final ProgressWheel imgSearchSpinner;
    private final RelativeLayout rootView;
    public final View separator;
    public final Button txtCancel;
    public final TrackeableEditText txtSearchbox;
    public final FrameLayout viewSearchIcon;

    private ViewBaymaxSearchBarBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, ImageView imageView, ProgressWheel progressWheel, View view, Button button, TrackeableEditText trackeableEditText, FrameLayout frameLayout2) {
        this.rootView = relativeLayout;
        this.imgClose = frameLayout;
        this.imgSearch = imageView;
        this.imgSearchSpinner = progressWheel;
        this.separator = view;
        this.txtCancel = button;
        this.txtSearchbox = trackeableEditText;
        this.viewSearchIcon = frameLayout2;
    }

    public static ViewBaymaxSearchBarBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.img_close;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.img_search;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.img_search_spinner;
                ProgressWheel progressWheel = (ProgressWheel) ViewBindings.findChildViewById(view, i);
                if (progressWheel != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.separator))) != null) {
                    i = R.id.txt_cancel;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.txt_searchbox;
                        TrackeableEditText trackeableEditText = (TrackeableEditText) ViewBindings.findChildViewById(view, i);
                        if (trackeableEditText != null) {
                            i = R.id.view_search_icon;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout2 != null) {
                                return new ViewBaymaxSearchBarBinding((RelativeLayout) view, frameLayout, imageView, progressWheel, viewFindChildViewById, button, trackeableEditText, frameLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewBaymaxSearchBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewBaymaxSearchBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_baymax_search_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
