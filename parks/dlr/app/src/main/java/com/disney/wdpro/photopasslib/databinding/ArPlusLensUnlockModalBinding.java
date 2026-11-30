package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusLensUnlockModalBinding implements a {
    private final ConstraintLayout rootView;
    public final ImageButton unlockLensCloseButton;
    public final ImageView unlockLensIcon;
    public final HyperionButton unlockLensModalButton;
    public final ConstraintLayout unlockLensModalContainer;
    public final ImageView unlockModalContentImageOutline;
    public final GlueTextView unlockModalMessage;

    private ArPlusLensUnlockModalBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageView imageView, HyperionButton hyperionButton, ConstraintLayout constraintLayout2, ImageView imageView2, GlueTextView glueTextView) {
        this.rootView = constraintLayout;
        this.unlockLensCloseButton = imageButton;
        this.unlockLensIcon = imageView;
        this.unlockLensModalButton = hyperionButton;
        this.unlockLensModalContainer = constraintLayout2;
        this.unlockModalContentImageOutline = imageView2;
        this.unlockModalMessage = glueTextView;
    }

    public static ArPlusLensUnlockModalBinding bind(View view) {
        HyperionButton hyperionButtonA;
        ConstraintLayout constraintLayoutA;
        GlueTextView glueTextViewA;
        int i = R.id.unlock_lens_close_button;
        ImageButton imageButton = (ImageButton) b.a(view, i);
        if (imageButton != null) {
            i = R.id.unlock_lens_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (hyperionButtonA = b.a(view, (i = R.id.unlock_lens_modal_button))) != null && (constraintLayoutA = b.a(view, (i = R.id.unlock_lens_modal_container))) != null) {
                i = R.id.unlock_modal_content_image_outline;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null && (glueTextViewA = b.a(view, (i = R.id.unlock_modal_message))) != null) {
                    return new ArPlusLensUnlockModalBinding((ConstraintLayout) view, imageButton, imageView, hyperionButtonA, constraintLayoutA, imageView2, glueTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ArPlusLensUnlockModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusLensUnlockModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_lens_unlock_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
