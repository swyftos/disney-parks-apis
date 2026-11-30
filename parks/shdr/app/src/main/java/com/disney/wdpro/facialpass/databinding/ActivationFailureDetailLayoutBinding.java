package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivationFailureDetailLayoutBinding implements ViewBinding {
    public final TextView activationFailureNameTextview;
    public final TextView activationFailurePassTypeTextview;
    public final TextView activationFailurePassValidTextview;
    public final TextView activationFailurePassportNumberTextview;
    public final TextView activationFailureReasonTextview;
    public final TextView activationFailureTitleTextview;
    public final LinearLayout activationInformationContentLinearlayout;
    public final ImageView activationProfilePhotoImageview;
    private final LinearLayout rootView;

    private ActivationFailureDetailLayoutBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout2, ImageView imageView) {
        this.rootView = linearLayout;
        this.activationFailureNameTextview = textView;
        this.activationFailurePassTypeTextview = textView2;
        this.activationFailurePassValidTextview = textView3;
        this.activationFailurePassportNumberTextview = textView4;
        this.activationFailureReasonTextview = textView5;
        this.activationFailureTitleTextview = textView6;
        this.activationInformationContentLinearlayout = linearLayout2;
        this.activationProfilePhotoImageview = imageView;
    }

    public static ActivationFailureDetailLayoutBinding bind(View view) {
        int i = R.id.activation_failure_name_textview;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.activation_failure_pass_type_textview;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.activation_failure_pass_valid_textview;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.activation_failure_passport_number_textview;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView4 != null) {
                        i = R.id.activation_failure_reason_textview;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView5 != null) {
                            i = R.id.activation_failure_title_textview;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView6 != null) {
                                i = R.id.activation_information_content_linearlayout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.activation_profile_photo_imageview;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        return new ActivationFailureDetailLayoutBinding((LinearLayout) view, textView, textView2, textView3, textView4, textView5, textView6, linearLayout, imageView);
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

    public static ActivationFailureDetailLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivationFailureDetailLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activation_failure_detail_layout, viewGroup, false);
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
