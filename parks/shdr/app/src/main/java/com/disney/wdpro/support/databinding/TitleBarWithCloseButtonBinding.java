package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TitleBarWithCloseButtonBinding implements ViewBinding {
    public final ImageView closeImage;
    private final RelativeLayout rootView;
    public final AutofitTextView titleTxt;

    private TitleBarWithCloseButtonBinding(RelativeLayout relativeLayout, ImageView imageView, AutofitTextView autofitTextView) {
        this.rootView = relativeLayout;
        this.closeImage = imageView;
        this.titleTxt = autofitTextView;
    }

    public static TitleBarWithCloseButtonBinding bind(View view) {
        int i = R.id.closeImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.titleTxt;
            AutofitTextView autofitTextView = (AutofitTextView) ViewBindings.findChildViewById(view, i);
            if (autofitTextView != null) {
                return new TitleBarWithCloseButtonBinding((RelativeLayout) view, imageView, autofitTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TitleBarWithCloseButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TitleBarWithCloseButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.title_bar_with_close_button, viewGroup, false);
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
