package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PullToRefreshPhotopassHeaderBinding implements a {
    public final LottieAnimationView galleryPtrSpinner;
    private final ConstraintLayout rootView;
    public final TextView textviewPtrMessage;

    private PullToRefreshPhotopassHeaderBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, TextView textView) {
        this.rootView = constraintLayout;
        this.galleryPtrSpinner = lottieAnimationView;
        this.textviewPtrMessage = textView;
    }

    public static PullToRefreshPhotopassHeaderBinding bind(View view) {
        int i = R.id.gallery_ptr_spinner;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            i = R.id.textview_ptr_message;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new PullToRefreshPhotopassHeaderBinding((ConstraintLayout) view, lottieAnimationViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PullToRefreshPhotopassHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PullToRefreshPhotopassHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pull_to_refresh_photopass_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
