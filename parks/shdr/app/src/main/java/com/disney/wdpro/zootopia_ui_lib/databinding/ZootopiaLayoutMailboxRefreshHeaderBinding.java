package com.disney.wdpro.zootopia_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaLayoutMailboxRefreshHeaderBinding implements ViewBinding {
    public final LottieAnimationView refreshHeaderLottieImageView;
    public final MaterialTextView refreshHeaderTextView;
    private final LinearLayoutCompat rootView;

    private ZootopiaLayoutMailboxRefreshHeaderBinding(LinearLayoutCompat linearLayoutCompat, LottieAnimationView lottieAnimationView, MaterialTextView materialTextView) {
        this.rootView = linearLayoutCompat;
        this.refreshHeaderLottieImageView = lottieAnimationView;
        this.refreshHeaderTextView = materialTextView;
    }

    public static ZootopiaLayoutMailboxRefreshHeaderBinding bind(View view) {
        int i = R.id.refreshHeaderLottieImageView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R.id.refreshHeaderTextView;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                return new ZootopiaLayoutMailboxRefreshHeaderBinding((LinearLayoutCompat) view, lottieAnimationView, materialTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ZootopiaLayoutMailboxRefreshHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZootopiaLayoutMailboxRefreshHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.zootopia_layout_mailbox_refresh_header, viewGroup, false);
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
