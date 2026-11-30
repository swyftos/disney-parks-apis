package com.disney.wdpro.guestphotolib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoViewPhotoImageBinding implements ViewBinding {
    public final AvenirTextView fpViewPhotoHeaderTitle;
    private final LinearLayout rootView;
    public final ImageView viewPhotoImage;
    public final AvenirTextView viewPhotoImageBg;

    private GuestPhotoViewPhotoImageBinding(LinearLayout linearLayout, AvenirTextView avenirTextView, ImageView imageView, AvenirTextView avenirTextView2) {
        this.rootView = linearLayout;
        this.fpViewPhotoHeaderTitle = avenirTextView;
        this.viewPhotoImage = imageView;
        this.viewPhotoImageBg = avenirTextView2;
    }

    public static GuestPhotoViewPhotoImageBinding bind(View view) {
        int i = R.id.fp_view_photo_header_title;
        AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
        if (avenirTextView != null) {
            i = R.id.view_photo_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.view_photo_image_bg;
                AvenirTextView avenirTextView2 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                if (avenirTextView2 != null) {
                    return new GuestPhotoViewPhotoImageBinding((LinearLayout) view, avenirTextView, imageView, avenirTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GuestPhotoViewPhotoImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestPhotoViewPhotoImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_photo_view_photo_image, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
