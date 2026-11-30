package com.disney.wdpro.ma.support.hyperion.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.ma.support.hyperion.R;
import com.google.android.material.card.MaterialCardView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
public final class MaLayoutHyperionTextFieldBinding implements a {
    public final ImageView rightIconCta;
    private final View rootView;
    public final View selectionMarkerView;
    public final MaterialCardView textInputContainer;
    public final EditText textInputEditText;
    public final TextView textInputHint;

    private MaLayoutHyperionTextFieldBinding(View view, ImageView imageView, View view2, MaterialCardView materialCardView, EditText editText, TextView textView) {
        this.rootView = view;
        this.rightIconCta = imageView;
        this.selectionMarkerView = view2;
        this.textInputContainer = materialCardView;
        this.textInputEditText = editText;
        this.textInputHint = textView;
    }

    public static MaLayoutHyperionTextFieldBinding bind(View view) {
        View viewA;
        MaterialCardView materialCardViewA;
        int i = R.id.rightIconCta;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (viewA = b.a(view, (i = R.id.selectionMarkerView))) != null && (materialCardViewA = b.a(view, (i = R.id.textInputContainer))) != null) {
            i = R.id.textInputEditText;
            EditText editText = (EditText) b.a(view, i);
            if (editText != null) {
                i = R.id.textInputHint;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new MaLayoutHyperionTextFieldBinding(view, imageView, viewA, materialCardViewA, editText, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaLayoutHyperionTextFieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ma_layout_hyperion_text_field, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
