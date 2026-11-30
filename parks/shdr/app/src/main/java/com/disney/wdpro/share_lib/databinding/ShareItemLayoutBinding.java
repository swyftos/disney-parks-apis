package com.disney.wdpro.share_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.share_lib.R;
import com.disney.wdpro.support.views.RoundedCornerImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ShareItemLayoutBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final RoundedCornerImageView shareIconIv;
    public final TextView shareTextTv;

    private ShareItemLayoutBinding(ConstraintLayout constraintLayout, RoundedCornerImageView roundedCornerImageView, TextView textView) {
        this.rootView = constraintLayout;
        this.shareIconIv = roundedCornerImageView;
        this.shareTextTv = textView;
    }

    public static ShareItemLayoutBinding bind(View view) {
        int i = R.id.shareIconIv;
        RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) ViewBindings.findChildViewById(view, i);
        if (roundedCornerImageView != null) {
            i = R.id.shareTextTv;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new ShareItemLayoutBinding((ConstraintLayout) view, roundedCornerImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShareItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShareItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.share_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
