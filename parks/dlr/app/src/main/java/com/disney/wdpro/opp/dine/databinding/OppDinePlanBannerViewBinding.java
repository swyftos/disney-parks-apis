package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanBannerViewBinding implements a {
    public final ImageView iconImageView;
    public final TextView linkTextView;
    public final TextView messageTextView;
    private final View rootView;

    private OppDinePlanBannerViewBinding(View view, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = view;
        this.iconImageView = imageView;
        this.linkTextView = textView;
        this.messageTextView = textView2;
    }

    public static OppDinePlanBannerViewBinding bind(View view) {
        int i = R.id.icon_image_view;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.link_text_view;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.message_text_view;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDinePlanBannerViewBinding(view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanBannerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.opp_dine_plan_banner_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
