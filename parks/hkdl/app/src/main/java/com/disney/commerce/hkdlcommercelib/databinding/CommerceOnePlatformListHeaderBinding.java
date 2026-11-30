package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceOnePlatformListHeaderBinding implements a {
    public final TextView desc;
    public final LinearLayout headerLayout;
    public final TextView heading;
    public final ImageView iconMobileOrder;
    public final ImageView iconWaitTime;
    public final LinearLayout pickupMethodContainer;
    public final TextView pickupMethodTxt;
    private final LinearLayout rootView;
    public final TextView showMore;
    public final TextView waitTime;
    public final LinearLayout waitTimeContainer;

    private CommerceOnePlatformListHeaderBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout3, TextView textView3, TextView textView4, TextView textView5, LinearLayout linearLayout4) {
        this.rootView = linearLayout;
        this.desc = textView;
        this.headerLayout = linearLayout2;
        this.heading = textView2;
        this.iconMobileOrder = imageView;
        this.iconWaitTime = imageView2;
        this.pickupMethodContainer = linearLayout3;
        this.pickupMethodTxt = textView3;
        this.showMore = textView4;
        this.waitTime = textView5;
        this.waitTimeContainer = linearLayout4;
    }

    public static CommerceOnePlatformListHeaderBinding bind(View view) {
        int i = R.id.desc;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.heading;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.iconMobileOrder;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.iconWaitTime;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.pickupMethodContainer;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.pickupMethodTxt;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.showMore;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.waitTime;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.waitTimeContainer;
                                        LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                        if (linearLayout3 != null) {
                                            return new CommerceOnePlatformListHeaderBinding(linearLayout, textView, linearLayout, textView2, imageView, imageView2, linearLayout2, textView3, textView4, textView5, linearLayout3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceOnePlatformListHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOnePlatformListHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_one_platform_list_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
