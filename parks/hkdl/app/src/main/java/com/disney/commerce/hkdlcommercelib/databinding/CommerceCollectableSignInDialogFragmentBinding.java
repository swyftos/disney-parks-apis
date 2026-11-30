package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCollectableSignInDialogFragmentBinding implements a {
    public final ImageView crossButton;
    public final ConstraintLayout crossButtonLayout;
    public final TextView descTextView;
    public final ImageView logoImage;
    public final HyperionButton playButton;
    private final CardView rootView;
    public final HyperionButton skipButton;
    public final TextView titleTextView;

    private CommerceCollectableSignInDialogFragmentBinding(CardView cardView, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, ImageView imageView2, HyperionButton hyperionButton, HyperionButton hyperionButton2, TextView textView2) {
        this.rootView = cardView;
        this.crossButton = imageView;
        this.crossButtonLayout = constraintLayout;
        this.descTextView = textView;
        this.logoImage = imageView2;
        this.playButton = hyperionButton;
        this.skipButton = hyperionButton2;
        this.titleTextView = textView2;
    }

    public static CommerceCollectableSignInDialogFragmentBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        HyperionButton hyperionButtonA;
        HyperionButton hyperionButtonA2;
        int i = R.id.crossButton;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (constraintLayoutA = b.a(view, (i = R.id.crossButtonLayout))) != null) {
            i = R.id.descTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.logoImage;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null && (hyperionButtonA = b.a(view, (i = R.id.playButton))) != null && (hyperionButtonA2 = b.a(view, (i = R.id.skipButton))) != null) {
                    i = R.id.titleTextView;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new CommerceCollectableSignInDialogFragmentBinding((CardView) view, imageView, constraintLayoutA, textView, imageView2, hyperionButtonA, hyperionButtonA2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceCollectableSignInDialogFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCollectableSignInDialogFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_collectable_sign_in_dialog_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
