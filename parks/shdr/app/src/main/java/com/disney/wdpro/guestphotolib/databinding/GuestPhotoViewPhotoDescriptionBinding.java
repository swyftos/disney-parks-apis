package com.disney.wdpro.guestphotolib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoViewPhotoDescriptionBinding implements ViewBinding {
    public final AvenirTextView fpViewPhotoDescription;
    private final LinearLayout rootView;

    private GuestPhotoViewPhotoDescriptionBinding(LinearLayout linearLayout, AvenirTextView avenirTextView) {
        this.rootView = linearLayout;
        this.fpViewPhotoDescription = avenirTextView;
    }

    public static GuestPhotoViewPhotoDescriptionBinding bind(View view) {
        int i = R.id.fp_view_photo_description;
        AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
        if (avenirTextView != null) {
            return new GuestPhotoViewPhotoDescriptionBinding((LinearLayout) view, avenirTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GuestPhotoViewPhotoDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestPhotoViewPhotoDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_photo_view_photo_description, viewGroup, false);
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
