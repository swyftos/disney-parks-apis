package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.hkdlprofile.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HyperionTextFieldBinding implements a {
    public final TextInputEditText etContent;
    public final LinearLayout layoutAlert;
    private final LinearLayout rootView;
    public final View stateIndicator;
    public final TextInputLayout textInputLayoutContent;
    public final TextView tvError;
    public final TextView tvHideShow;

    private HyperionTextFieldBinding(LinearLayout linearLayout, TextInputEditText textInputEditText, LinearLayout linearLayout2, View view, TextInputLayout textInputLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.etContent = textInputEditText;
        this.layoutAlert = linearLayout2;
        this.stateIndicator = view;
        this.textInputLayoutContent = textInputLayout;
        this.tvError = textView;
        this.tvHideShow = textView2;
    }

    public static HyperionTextFieldBinding bind(View view) {
        View viewA;
        TextInputLayout textInputLayoutA;
        int i = R.id.et_content;
        TextInputEditText textInputEditTextA = b.a(view, i);
        if (textInputEditTextA != null) {
            i = R.id.layout_alert;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (viewA = b.a(view, (i = R.id.state_indicator))) != null && (textInputLayoutA = b.a(view, (i = R.id.text_input_layout_content))) != null) {
                i = R.id.tv_error;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_hide_show;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new HyperionTextFieldBinding((LinearLayout) view, textInputEditTextA, linearLayout, viewA, textInputLayoutA, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HyperionTextFieldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HyperionTextFieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hyperion_text_field, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
