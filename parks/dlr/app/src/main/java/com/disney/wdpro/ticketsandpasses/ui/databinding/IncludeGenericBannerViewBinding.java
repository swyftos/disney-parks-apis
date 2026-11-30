package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeGenericBannerViewBinding implements a {
    public final Button bannerButton;
    public final TextView bannerDescription;
    public final TextView bannerFooter;
    public final TextView bannerIcon;
    public final TextView bannerTitle;
    private final LinearLayout rootView;

    private IncludeGenericBannerViewBinding(LinearLayout linearLayout, Button button, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.bannerButton = button;
        this.bannerDescription = textView;
        this.bannerFooter = textView2;
        this.bannerIcon = textView3;
        this.bannerTitle = textView4;
    }

    public static IncludeGenericBannerViewBinding bind(View view) {
        int i = R.id.banner_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.banner_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.banner_footer;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.banner_icon;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.banner_title;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            return new IncludeGenericBannerViewBinding((LinearLayout) view, button, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeGenericBannerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeGenericBannerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_generic_banner_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
