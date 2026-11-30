package com.disney.wdpro.facility.flex;

import android.text.TextUtils;
import android.widget.ImageView;
import com.disney.wdpro.support.widget.b;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes12.dex */
public class f {
    public static void a(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
        } else {
            Picasso.get().load(str).placeholder(i).error(i).fit().transform(new b()).into(imageView);
        }
    }
}
