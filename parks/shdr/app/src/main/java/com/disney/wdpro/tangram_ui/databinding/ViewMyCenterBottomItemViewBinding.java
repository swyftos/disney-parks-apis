package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewMyCenterBottomItemViewBinding implements ViewBinding {
    public final AppCompatImageView bottomItemImageView;
    public final AppCompatImageView bottomItemRightArrow;
    public final AppCompatTextView bottomItemRightTextView;
    public final LinearLayoutCompat bottomItemRootView;
    public final AppCompatTextView bottomItemTextView;
    public final View dividerLine;
    private final LinearLayoutCompat rootView;

    private ViewMyCenterBottomItemViewBinding(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView, LinearLayoutCompat linearLayoutCompat2, AppCompatTextView appCompatTextView2, View view) {
        this.rootView = linearLayoutCompat;
        this.bottomItemImageView = appCompatImageView;
        this.bottomItemRightArrow = appCompatImageView2;
        this.bottomItemRightTextView = appCompatTextView;
        this.bottomItemRootView = linearLayoutCompat2;
        this.bottomItemTextView = appCompatTextView2;
        this.dividerLine = view;
    }

    public static ViewMyCenterBottomItemViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.bottomItemImageView;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.bottomItemRightArrow;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView2 != null) {
                i = R.id.bottomItemRightTextView;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                if (appCompatTextView != null) {
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
                    i = R.id.bottomItemTextView;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                    if (appCompatTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerLine))) != null) {
                        return new ViewMyCenterBottomItemViewBinding(linearLayoutCompat, appCompatImageView, appCompatImageView2, appCompatTextView, linearLayoutCompat, appCompatTextView2, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMyCenterBottomItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMyCenterBottomItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_my_center_bottom_item_view, viewGroup, false);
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
