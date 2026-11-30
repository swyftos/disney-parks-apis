package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class OptInFacialRegistrationActivityBinding implements ViewBinding {
    public final ImageView entryPhotoImageView;
    public final LinearLayout entryPhotoLayout;
    public final TextView guestNameTextView;
    public final TextView idNumberTextView;
    public final Loader loader;
    public final RelativeLayout loaderLayout;
    public final TextView passTypeTextView;
    private final RelativeLayout rootView;
    public final LinearLayout submitLayout;
    public final TextView submitTextView;
    public final TextView takePhotoGuideTextView;
    public final View titleBar;
    public final ImageView uploadPhotoImage;
    public final LinearLayout uploadPhotoLayout;
    public final TextView uploadPhotoText;

    private OptInFacialRegistrationActivityBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, Loader loader, RelativeLayout relativeLayout2, TextView textView3, LinearLayout linearLayout2, TextView textView4, TextView textView5, View view, ImageView imageView2, LinearLayout linearLayout3, TextView textView6) {
        this.rootView = relativeLayout;
        this.entryPhotoImageView = imageView;
        this.entryPhotoLayout = linearLayout;
        this.guestNameTextView = textView;
        this.idNumberTextView = textView2;
        this.loader = loader;
        this.loaderLayout = relativeLayout2;
        this.passTypeTextView = textView3;
        this.submitLayout = linearLayout2;
        this.submitTextView = textView4;
        this.takePhotoGuideTextView = textView5;
        this.titleBar = view;
        this.uploadPhotoImage = imageView2;
        this.uploadPhotoLayout = linearLayout3;
        this.uploadPhotoText = textView6;
    }

    public static OptInFacialRegistrationActivityBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.entry_photo_image_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.entry_photo_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.guest_name_text_view;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.id_number_text_view;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.loader;
                        Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
                        if (loader != null) {
                            i = R.id.loader_layout;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.pass_type_text_view;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.submit_layout;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.submit_text_view;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.take_photo_guide_text_view;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                                i = R.id.upload_photo_image;
                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView2 != null) {
                                                    i = R.id.upload_photo_layout;
                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout3 != null) {
                                                        i = R.id.upload_photo_text;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView6 != null) {
                                                            return new OptInFacialRegistrationActivityBinding((RelativeLayout) view, imageView, linearLayout, textView, textView2, loader, relativeLayout, textView3, linearLayout2, textView4, textView5, viewFindChildViewById, imageView2, linearLayout3, textView6);
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    public static OptInFacialRegistrationActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OptInFacialRegistrationActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opt_in_facial_registration_activity, viewGroup, false);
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
