package com.go.disney.disneycruise.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.HeaderView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ActivityDclBinding implements ViewBinding {
    public final LinearLayout dclActivityRoot;
    public final FrameLayout fragmentContainer;
    public final HeaderView headerView;
    private final LinearLayout rootView;
    public final TextView whiteCloseButton;

    private ActivityDclBinding(LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, HeaderView headerView, TextView textView) {
        this.rootView = linearLayout;
        this.dclActivityRoot = linearLayout2;
        this.fragmentContainer = frameLayout;
        this.headerView = headerView;
        this.whiteCloseButton = textView;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDclBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDclBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_dcl, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDclBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R$id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R$id.header_view;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i);
            if (headerView != null) {
                i = R$id.whiteCloseButton;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new ActivityDclBinding(linearLayout, linearLayout, frameLayout, headerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
