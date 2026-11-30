package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class MulanAnimatedLaybelEditTextBinding implements ViewBinding {
    public final MaterialTextView hiddenLabelTv;
    public final AppCompatEditText innerEditText;
    public final MaterialTextView labelTv;
    private final View rootView;

    private MulanAnimatedLaybelEditTextBinding(View view, MaterialTextView materialTextView, AppCompatEditText appCompatEditText, MaterialTextView materialTextView2) {
        this.rootView = view;
        this.hiddenLabelTv = materialTextView;
        this.innerEditText = appCompatEditText;
        this.labelTv = materialTextView2;
    }

    public static MulanAnimatedLaybelEditTextBinding bind(View view) {
        int i = R.id.hiddenLabelTv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.innerEditText;
            AppCompatEditText appCompatEditText = (AppCompatEditText) ViewBindings.findChildViewById(view, i);
            if (appCompatEditText != null) {
                i = R.id.labelTv;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    return new MulanAnimatedLaybelEditTextBinding(view, materialTextView, appCompatEditText, materialTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MulanAnimatedLaybelEditTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mulan_animated_laybel_edit_text, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
