package com.disney.wdpro.facility.flex;

import android.text.TextUtils;
import android.widget.ImageView;
import com.disney.wdpro.support.widget.b;
import com.squareup.picasso.v;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class e {
    public static void a(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
        } else {
            v.h().l(str).q(i).d(i).g().u(new b()).j(imageView);
        }
    }
}
