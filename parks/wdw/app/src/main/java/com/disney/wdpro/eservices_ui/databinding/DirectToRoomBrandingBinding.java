package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomBrandingBinding implements a {
    public final FrameLayout brandingLinkContainer;
    public final ImageView imgBrandingIcon;
    private final LinearLayout rootView;
    public final TextView txtBrandingDescription;
    public final TextView txtBrandingLink;
    public final TextView txtBrandingTitle;

    private DirectToRoomBrandingBinding(LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.brandingLinkContainer = frameLayout;
        this.imgBrandingIcon = imageView;
        this.txtBrandingDescription = textView;
        this.txtBrandingLink = textView2;
        this.txtBrandingTitle = textView3;
    }

    public static DirectToRoomBrandingBinding bind(View view) {
        int i = R.id.branding_link_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.img_branding_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.txt_branding_description;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.txt_branding_link;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.txt_branding_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new DirectToRoomBrandingBinding((LinearLayout) view, frameLayout, imageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DirectToRoomBrandingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomBrandingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_branding, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
