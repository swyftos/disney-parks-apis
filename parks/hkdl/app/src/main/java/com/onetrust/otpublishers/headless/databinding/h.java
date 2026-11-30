package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class h implements s9.a {
    public final RelativeLayout a;
    public final SwitchCompat b;
    public final ImageView c;
    public final SwitchCompat d;
    public final TextView e;
    public final View f;
    public final TextView g;
    public final RelativeLayout h;

    public h(RelativeLayout relativeLayout, SwitchCompat switchCompat, ImageView imageView, SwitchCompat switchCompat2, TextView textView, View view, TextView textView2, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = switchCompat;
        this.c = imageView;
        this.d = switchCompat2;
        this.e = textView;
        this.f = view;
        this.g = textView2;
        this.h = relativeLayout2;
    }

    public final View getRoot() {
        return this.a;
    }
}
