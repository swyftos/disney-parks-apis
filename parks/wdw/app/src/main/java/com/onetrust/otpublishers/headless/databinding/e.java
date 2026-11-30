package com.onetrust.otpublishers.headless.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements z9.a {
    public final RelativeLayout a;
    public final ImageView b;
    public final SwitchCompat c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final RelativeLayout g;

    public e(RelativeLayout relativeLayout, ImageView imageView, SwitchCompat switchCompat, TextView textView, View view, TextView textView2, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = switchCompat;
        this.d = textView;
        this.e = view;
        this.f = textView2;
        this.g = relativeLayout2;
    }

    public static e a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        SwitchCompat switchCompatA;
        View viewA;
        View viewInflate = layoutInflater.inflate(mi0.e.ot_google_vendor_list_item, viewGroup, false);
        int i = mi0.d.gv_show_more;
        ImageView imageView = (ImageView) z9.b.a(viewInflate, i);
        if (imageView != null && (switchCompatA = z9.b.a(viewInflate, (i = mi0.d.switchButton))) != null) {
            i = mi0.d.vendor_name;
            TextView textView = (TextView) z9.b.a(viewInflate, i);
            if (textView != null && (viewA = z9.b.a(viewInflate, (i = mi0.d.view3))) != null) {
                i = mi0.d.view_powered_by_logo;
                TextView textView2 = (TextView) z9.b.a(viewInflate, i);
                if (textView2 != null) {
                    i = mi0.d.vl_items;
                    RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(viewInflate, i);
                    if (relativeLayout != null) {
                        return new e((RelativeLayout) viewInflate, imageView, switchCompatA, textView, viewA, textView2, relativeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public final View getRoot() {
        return this.a;
    }
}
