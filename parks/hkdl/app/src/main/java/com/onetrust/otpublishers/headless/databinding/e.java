package com.onetrust.otpublishers.headless.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e implements s9.a {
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
        View viewInflate = layoutInflater.inflate(nh0.e.o, viewGroup, false);
        int i = nh0.d.f2;
        ImageView imageView = (ImageView) s9.b.a(viewInflate, i);
        if (imageView != null && (switchCompatA = s9.b.a(viewInflate, (i = nh0.d.C5))) != null) {
            i = nh0.d.y7;
            TextView textView = (TextView) s9.b.a(viewInflate, i);
            if (textView != null && (viewA = s9.b.a(viewInflate, (i = nh0.d.L7))) != null) {
                i = nh0.d.U7;
                TextView textView2 = (TextView) s9.b.a(viewInflate, i);
                if (textView2 != null) {
                    i = nh0.d.Y7;
                    RelativeLayout relativeLayout = (RelativeLayout) s9.b.a(viewInflate, i);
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
