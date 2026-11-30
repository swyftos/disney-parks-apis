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
public final class IncludeMagicMobileBannerViewBinding implements a {
    public final Button magicMobileBannerButton;
    public final TextView magicMobileBannerDescription;
    public final TextView magicMobileBannerFooter;
    public final LinearLayout magicMobileBannerTextLayout;
    public final TextView magicMobileBannerTitle;
    private final LinearLayout rootView;

    private IncludeMagicMobileBannerViewBinding(LinearLayout linearLayout, Button button, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3) {
        this.rootView = linearLayout;
        this.magicMobileBannerButton = button;
        this.magicMobileBannerDescription = textView;
        this.magicMobileBannerFooter = textView2;
        this.magicMobileBannerTextLayout = linearLayout2;
        this.magicMobileBannerTitle = textView3;
    }

    public static IncludeMagicMobileBannerViewBinding bind(View view) {
        int i = R.id.magic_mobile_banner_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.magic_mobile_banner_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.magic_mobile_banner_footer;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.magic_mobile_banner_text_layout;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.magic_mobile_banner_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new IncludeMagicMobileBannerViewBinding((LinearLayout) view, button, textView, textView2, linearLayout, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeMagicMobileBannerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeMagicMobileBannerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_magic_mobile_banner_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
