package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceTextFieldV2Binding implements a {
    public final TextInputEditText editText;
    public final TextInputLayout editTextContainer;
    public final TextView error;
    public final LinearLayout errorContainer;
    public final View indicator;
    public final TextView label;
    private final LinearLayout rootView;
    public final TextView show;

    private CommerceTextFieldV2Binding(LinearLayout linearLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextView textView, LinearLayout linearLayout2, View view, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.editText = textInputEditText;
        this.editTextContainer = textInputLayout;
        this.error = textView;
        this.errorContainer = linearLayout2;
        this.indicator = view;
        this.label = textView2;
        this.show = textView3;
    }

    public static CommerceTextFieldV2Binding bind(View view) {
        TextInputLayout textInputLayoutA;
        View viewA;
        int i = R.id.editText;
        TextInputEditText textInputEditTextA = b.a(view, i);
        if (textInputEditTextA != null && (textInputLayoutA = b.a(view, (i = R.id.editTextContainer))) != null) {
            i = R.id.error;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.errorContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (viewA = b.a(view, (i = R.id.indicator))) != null) {
                    i = R.id.label;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.show;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new CommerceTextFieldV2Binding((LinearLayout) view, textInputEditTextA, textInputLayoutA, textView, linearLayout, viewA, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceTextFieldV2Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceTextFieldV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_text_field_v2, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
