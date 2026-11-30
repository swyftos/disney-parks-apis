package com.disney.wdpro.support.util;

import android.text.TextUtils;
import android.widget.ImageView;
import com.disney.wdpro.support.widget.CropCircleTransformation;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AvatarUtil {
    public static void loadAvatar(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
        } else {
            Picasso.get().load(str).placeholder(i).error(i).fit().transform(new CropCircleTransformation()).into(imageView);
        }
    }
}
