package com.disney.wdpro.support.util;

import android.text.TextUtils;
import android.widget.ImageView;
import com.disney.wdpro.support.widget.CropCircleTransformation;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AvatarUtil {
    private AvatarUtil() {
        throw new IllegalStateException("Utility class");
    }

    public static void loadAvatar(ImageView imageView, String avatarUrl, int placeholder) {
        if (!TextUtils.isEmpty(avatarUrl)) {
            Picasso.get().load(avatarUrl).placeholder(placeholder).error(placeholder).fit().transform(new CropCircleTransformation()).into(imageView);
        } else {
            imageView.setImageResource(placeholder);
        }
    }
}
