package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityLuckyDrawPastDetailBinding implements ViewBinding {
    public final RecyclerView luckyPastDetailRecycleView;
    public final ImageView pastRootView;
    private final LinearLayoutCompat rootView;
    public final LinearLayoutCompat shareLinearLayout;
    public final TextView sharingTitleText;
    public final View titleBar;

    private ActivityLuckyDrawPastDetailBinding(LinearLayoutCompat linearLayoutCompat, RecyclerView recyclerView, ImageView imageView, LinearLayoutCompat linearLayoutCompat2, TextView textView, View view) {
        this.rootView = linearLayoutCompat;
        this.luckyPastDetailRecycleView = recyclerView;
        this.pastRootView = imageView;
        this.shareLinearLayout = linearLayoutCompat2;
        this.sharingTitleText = textView;
        this.titleBar = view;
    }

    public static ActivityLuckyDrawPastDetailBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.luckyPastDetailRecycleView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.pastRootView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.shareLinearLayout;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat != null) {
                    i = R.id.sharingTitleText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                        return new ActivityLuckyDrawPastDetailBinding((LinearLayoutCompat) view, recyclerView, imageView, linearLayoutCompat, textView, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityLuckyDrawPastDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLuckyDrawPastDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_lucky_draw_past_detail, viewGroup, false);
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
