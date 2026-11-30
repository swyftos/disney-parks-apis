package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.hkdlprofile.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class EmailMobileTextFieldBinding implements a {
    public final LinearLayout areaCodeLayout;
    public final TextInputEditText etEmailMobile;
    public final ImageView imgRemove;
    public final LinearLayout layoutAlert;
    private final LinearLayout rootView;
    public final View stateIndicator;
    public final TextInputLayout textInputLayoutEmailMobile;
    public final TextView tvAreaCode;
    public final TextView tvAreaCodeTitle;
    public final TextView tvError;

    private EmailMobileTextFieldBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextInputEditText textInputEditText, ImageView imageView, LinearLayout linearLayout3, View view, TextInputLayout textInputLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.areaCodeLayout = linearLayout2;
        this.etEmailMobile = textInputEditText;
        this.imgRemove = imageView;
        this.layoutAlert = linearLayout3;
        this.stateIndicator = view;
        this.textInputLayoutEmailMobile = textInputLayout;
        this.tvAreaCode = textView;
        this.tvAreaCodeTitle = textView2;
        this.tvError = textView3;
    }

    public static EmailMobileTextFieldBinding bind(View view) {
        TextInputEditText textInputEditTextA;
        View viewA;
        TextInputLayout textInputLayoutA;
        int i = R.id.area_code_layout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (textInputEditTextA = b.a(view, (i = R.id.et_email_mobile))) != null) {
            i = R.id.img_remove;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.layout_alert;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (viewA = b.a(view, (i = R.id.state_indicator))) != null && (textInputLayoutA = b.a(view, (i = R.id.text_input_layout_email_mobile))) != null) {
                    i = R.id.tv_area_code;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.tv_area_code_title;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.tv_error;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                return new EmailMobileTextFieldBinding((LinearLayout) view, linearLayout, textInputEditTextA, imageView, linearLayout2, viewA, textInputLayoutA, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static EmailMobileTextFieldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EmailMobileTextFieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.email_mobile_text_field, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
