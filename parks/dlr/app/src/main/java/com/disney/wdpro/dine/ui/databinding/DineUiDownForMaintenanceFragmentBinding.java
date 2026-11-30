package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiDownForMaintenanceFragmentBinding implements a {
    public final ImageView dineDownScreenIcon;
    public final TextView dineDownScreenMessage;
    public final TextView dineDownScreenTitle;
    public final DineUiWhiteLoaderLayoutBinding flBlockerView;
    private final FrameLayout rootView;

    private DineUiDownForMaintenanceFragmentBinding(FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, DineUiWhiteLoaderLayoutBinding dineUiWhiteLoaderLayoutBinding) {
        this.rootView = frameLayout;
        this.dineDownScreenIcon = imageView;
        this.dineDownScreenMessage = textView;
        this.dineDownScreenTitle = textView2;
        this.flBlockerView = dineUiWhiteLoaderLayoutBinding;
    }

    public static DineUiDownForMaintenanceFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.dine_down_screen_icon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.dine_down_screen_message;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.dine_down_screen_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (viewA = b.a(view, (i = R.id.fl_blocker_view))) != null) {
                    return new DineUiDownForMaintenanceFragmentBinding((FrameLayout) view, imageView, textView, textView2, DineUiWhiteLoaderLayoutBinding.bind(viewA));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiDownForMaintenanceFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiDownForMaintenanceFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_down_for_maintenance_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
