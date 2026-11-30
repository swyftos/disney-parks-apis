package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.profile_ui.ui.views.DisneyTextView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.textfield.TextInputLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeFragmentBinding implements a {
    public final HyperionButton buttonSubmitSKU;
    public final DisneyEditText editTextBarcodeNumber;
    public final ImageView imageIconBarCodeBlue;
    public final LinearLayout linearIconTextError;
    private final ConstraintLayout rootView;
    public final TextInputLayout textInputLayoutBarcodeScanAndGo;
    public final TextView textScanBarCode;
    public final TextView textViewBarcodeLength;
    public final TextView textViewErrorBarcode;
    public final DisneyTextView textViewMainText;
    public final TextView textViewRequiredBarcodeScanAndGo;
    public final View viewScanBarCode;

    private ManualEnterCodeFragmentBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, DisneyEditText disneyEditText, ImageView imageView, LinearLayout linearLayout, TextInputLayout textInputLayout, TextView textView, TextView textView2, TextView textView3, DisneyTextView disneyTextView, TextView textView4, View view) {
        this.rootView = constraintLayout;
        this.buttonSubmitSKU = hyperionButton;
        this.editTextBarcodeNumber = disneyEditText;
        this.imageIconBarCodeBlue = imageView;
        this.linearIconTextError = linearLayout;
        this.textInputLayoutBarcodeScanAndGo = textInputLayout;
        this.textScanBarCode = textView;
        this.textViewBarcodeLength = textView2;
        this.textViewErrorBarcode = textView3;
        this.textViewMainText = disneyTextView;
        this.textViewRequiredBarcodeScanAndGo = textView4;
        this.viewScanBarCode = view;
    }

    public static ManualEnterCodeFragmentBinding bind(View view) {
        DisneyEditText disneyEditTextA;
        TextInputLayout textInputLayoutA;
        DisneyTextView disneyTextViewA;
        View viewA;
        int i = R.id.buttonSubmitSKU;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null && (disneyEditTextA = b.a(view, (i = R.id.editTextBarcodeNumber))) != null) {
            i = R.id.imageIconBarCodeBlue;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.linearIconTextError;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (textInputLayoutA = b.a(view, (i = R.id.textInputLayoutBarcodeScanAndGo))) != null) {
                    i = R.id.textScanBarCode;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.textViewBarcodeLength;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.textViewErrorBarcode;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null && (disneyTextViewA = b.a(view, (i = R.id.textViewMainText))) != null) {
                                i = R.id.textViewRequiredBarcodeScanAndGo;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null && (viewA = b.a(view, (i = R.id.viewScanBarCode))) != null) {
                                    return new ManualEnterCodeFragmentBinding((ConstraintLayout) view, hyperionButtonA, disneyEditTextA, imageView, linearLayout, textInputLayoutA, textView, textView2, textView3, disneyTextViewA, textView4, viewA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ManualEnterCodeFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ManualEnterCodeFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.manual_enter_code_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
