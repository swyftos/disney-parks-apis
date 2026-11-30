package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DetailDownloadCompleteToastBinding implements a {
    public final LinearLayout downloadCompleteToast;
    public final ImageButton downloadCompleteToastDismiss;
    public final GlueTextView downloadCompleteToastMessage;
    private final LinearLayout rootView;

    private DetailDownloadCompleteToastBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ImageButton imageButton, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.downloadCompleteToast = linearLayout2;
        this.downloadCompleteToastDismiss = imageButton;
        this.downloadCompleteToastMessage = glueTextView;
    }

    public static DetailDownloadCompleteToastBinding bind(View view) {
        GlueTextView glueTextViewA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.download_complete_toast_dismiss;
        ImageButton imageButton = (ImageButton) b.a(view, i);
        if (imageButton == null || (glueTextViewA = b.a(view, (i = R.id.download_complete_toast_message))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DetailDownloadCompleteToastBinding(linearLayout, linearLayout, imageButton, glueTextViewA);
    }

    public static DetailDownloadCompleteToastBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DetailDownloadCompleteToastBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.detail_download_complete_toast, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
