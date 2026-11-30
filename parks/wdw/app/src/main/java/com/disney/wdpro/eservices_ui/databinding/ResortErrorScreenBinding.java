package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortErrorScreenBinding implements a {
    public final LinearLayout errorResortReservation;
    public final ImageView resortErrorIcon;
    public final GlueTextView resortErrorMessage;
    private final LinearLayout rootView;

    private ResortErrorScreenBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.errorResortReservation = linearLayout2;
        this.resortErrorIcon = imageView;
        this.resortErrorMessage = glueTextView;
    }

    public static ResortErrorScreenBinding bind(View view) {
        GlueTextView glueTextViewA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.resort_error_icon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null || (glueTextViewA = b.a(view, (i = R.id.resort_error_message))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ResortErrorScreenBinding(linearLayout, linearLayout, imageView, glueTextViewA);
    }

    public static ResortErrorScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortErrorScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_error_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
