package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ProgressDialogBinding implements a {
    public final ImageView imgMdxSpinner;
    public final ImageView imgSpinnerRing;
    public final LinearLayout progressDialogId;
    private final LinearLayout rootView;
    public final GlueTextView txtMessage;

    private ProgressDialogBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.imgMdxSpinner = imageView;
        this.imgSpinnerRing = imageView2;
        this.progressDialogId = linearLayout2;
        this.txtMessage = glueTextView;
    }

    public static ProgressDialogBinding bind(View view) {
        int i = R.id.img_mdx_spinner;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.img_spinner_ring;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.txt_message;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    return new ProgressDialogBinding(linearLayout, imageView, imageView2, linearLayout, glueTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ProgressDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ProgressDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.progress_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
