package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentLuckyDrawCurrentBinding implements ViewBinding {
    public final FrameLayout contentView;
    public final MaterialTextView emptyRetry;
    public final LinearLayoutCompat emptyView;
    public final ImageView historyRootView;
    public final RecyclerView luckyHistoryRecycleView;
    private final RelativeLayout rootView;
    public final LinearLayoutCompat shareLinearLayout;
    public final TextView sharingTitleText;

    private FragmentLuckyDrawCurrentBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat, ImageView imageView, RecyclerView recyclerView, LinearLayoutCompat linearLayoutCompat2, TextView textView) {
        this.rootView = relativeLayout;
        this.contentView = frameLayout;
        this.emptyRetry = materialTextView;
        this.emptyView = linearLayoutCompat;
        this.historyRootView = imageView;
        this.luckyHistoryRecycleView = recyclerView;
        this.shareLinearLayout = linearLayoutCompat2;
        this.sharingTitleText = textView;
    }

    public static FragmentLuckyDrawCurrentBinding bind(View view) {
        int i = R.id.content_view;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.empty_retry;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.empty_view;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat != null) {
                    i = R.id.history_root_view;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.lucky_history_recycle_view;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R.id.share_linear_layout;
                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                            if (linearLayoutCompat2 != null) {
                                i = R.id.sharing_title_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    return new FragmentLuckyDrawCurrentBinding((RelativeLayout) view, frameLayout, materialTextView, linearLayoutCompat, imageView, recyclerView, linearLayoutCompat2, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentLuckyDrawCurrentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLuckyDrawCurrentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_lucky_draw_current, viewGroup, false);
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
