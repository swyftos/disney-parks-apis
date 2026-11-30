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

/* JADX INFO: loaded from: classes5.dex */
public final class ActivityDclBinding implements ViewBinding {
    public final FrameLayout fragmentContainer;
    public final HeaderView headerView;
    private final LinearLayout rootView;
    public final TextView whiteCloseButton;

    private ActivityDclBinding(LinearLayout linearLayout, FrameLayout frameLayout, HeaderView headerView, TextView textView) {
        this.rootView = linearLayout;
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
        int i = R$id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R$id.header_view;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i);
            if (headerView != null) {
                i = R$id.whiteCloseButton;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new ActivityDclBinding((LinearLayout) view, frameLayout, headerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
