package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityLuckyDrawResultBinding implements ViewBinding {
    public final ImageView luckyResultImage;
    public final RecyclerView luckyResultRecycleView;
    public final ImageView resultRootView;
    public final MaterialTextView resultStatement;
    private final FrameLayout rootView;
    public final LinearLayoutCompat shareLinearLayout;
    public final TextView sharingTitleText;
    public final ImageView titleBackImageView;
    public final LinearLayoutCompat titleBackLinearLayout;

    private ActivityLuckyDrawResultBinding(FrameLayout frameLayout, ImageView imageView, RecyclerView recyclerView, ImageView imageView2, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat, TextView textView, ImageView imageView3, LinearLayoutCompat linearLayoutCompat2) {
        this.rootView = frameLayout;
        this.luckyResultImage = imageView;
        this.luckyResultRecycleView = recyclerView;
        this.resultRootView = imageView2;
        this.resultStatement = materialTextView;
        this.shareLinearLayout = linearLayoutCompat;
        this.sharingTitleText = textView;
        this.titleBackImageView = imageView3;
        this.titleBackLinearLayout = linearLayoutCompat2;
    }

    public static ActivityLuckyDrawResultBinding bind(View view) {
        int i = R.id.lucky_result_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.lucky_result_recycle_view;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.result_root_view;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.result_statement;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.shareLinearLayout;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                        if (linearLayoutCompat != null) {
                            i = R.id.sharingTitleText;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.titleBackImageView;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R.id.titleBackLinearLayout;
                                    LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                    if (linearLayoutCompat2 != null) {
                                        return new ActivityLuckyDrawResultBinding((FrameLayout) view, imageView, recyclerView, imageView2, materialTextView, linearLayoutCompat, textView, imageView3, linearLayoutCompat2);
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

    public static ActivityLuckyDrawResultBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLuckyDrawResultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_lucky_draw_result, viewGroup, false);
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
