package com.disney.wdpro.secommerce.util;

import android.widget.ImageView;
import com.squareup.picasso.c0;
import com.squareup.picasso.v;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ImageUtil {
    private static c0 getLoad(String str) {
        return v.h().l(str);
    }

    public static void loadImage(ImageView imageView, String str, int i) {
        if (android.text.TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
        } else {
            getLoad(str).q(i).d(i).j(imageView);
        }
    }

    public static void loadImage(ImageView imageView, String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return;
        }
        getLoad(str).o().j(imageView);
    }
}
