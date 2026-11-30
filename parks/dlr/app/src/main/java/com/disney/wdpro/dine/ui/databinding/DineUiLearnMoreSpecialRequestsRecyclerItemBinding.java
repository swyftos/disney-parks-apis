package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiLearnMoreSpecialRequestsRecyclerItemBinding implements a {
    private final FrameLayout rootView;
    public final TextView tvMoreAboutSpecialRequest;

    private DineUiLearnMoreSpecialRequestsRecyclerItemBinding(FrameLayout frameLayout, TextView textView) {
        this.rootView = frameLayout;
        this.tvMoreAboutSpecialRequest = textView;
    }

    public static DineUiLearnMoreSpecialRequestsRecyclerItemBinding bind(View view) {
        int i = R.id.tv_more_about_special_request;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new DineUiLearnMoreSpecialRequestsRecyclerItemBinding((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiLearnMoreSpecialRequestsRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiLearnMoreSpecialRequestsRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_learn_more_special_requests_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
