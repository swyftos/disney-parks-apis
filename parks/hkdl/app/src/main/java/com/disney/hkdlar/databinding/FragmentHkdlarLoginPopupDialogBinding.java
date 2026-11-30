package com.disney.hkdlar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlar.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FragmentHkdlarLoginPopupDialogBinding implements a {
    public final ImageView boxImageView;
    public final HyperionButton cancelButton;
    public final TextView description;
    public final View hiddenSpacer;
    private final ConstraintLayout rootView;
    public final HyperionButton signInOrSignUpButton;
    public final HyperionButton skipButton;
    public final TextView title;

    private FragmentHkdlarLoginPopupDialogBinding(ConstraintLayout constraintLayout, ImageView imageView, HyperionButton hyperionButton, TextView textView, View view, HyperionButton hyperionButton2, HyperionButton hyperionButton3, TextView textView2) {
        this.rootView = constraintLayout;
        this.boxImageView = imageView;
        this.cancelButton = hyperionButton;
        this.description = textView;
        this.hiddenSpacer = view;
        this.signInOrSignUpButton = hyperionButton2;
        this.skipButton = hyperionButton3;
        this.title = textView2;
    }

    public static FragmentHkdlarLoginPopupDialogBinding bind(View view) {
        HyperionButton hyperionButtonA;
        View viewA;
        HyperionButton hyperionButtonA2;
        HyperionButton hyperionButtonA3;
        int i = R.id.boxImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (hyperionButtonA = b.a(view, (i = R.id.cancel_button))) != null) {
            i = R.id.description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA = b.a(view, (i = R.id.hiddenSpacer))) != null && (hyperionButtonA2 = b.a(view, (i = R.id.sign_in_or_sign_up_button))) != null && (hyperionButtonA3 = b.a(view, (i = R.id.skip_button))) != null) {
                i = R.id.title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentHkdlarLoginPopupDialogBinding((ConstraintLayout) view, imageView, hyperionButtonA, textView, viewA, hyperionButtonA2, hyperionButtonA3, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentHkdlarLoginPopupDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentHkdlarLoginPopupDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_hkdlar_login_popup_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
