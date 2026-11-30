package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.Color;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f {
    public static final void a(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static final void a(int i, int i2, ImageView imageView, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str3, "navigatedFrom");
        e eVar = new e(i, i2, imageView, str3, str, str2);
        if (str != null && str.length() != 0) {
            Glide.with(imageView).load(str).fitCenter().apply((BaseRequestOptions<?>) new RequestOptions().timeout(i2)).listener(eVar).into(imageView);
        } else {
            a(imageView, str2, i2, str3);
        }
    }

    public static final void a(ImageView imageView, String str, int i, String str2) {
        try {
            Glide.with(imageView).load(str).fitCenter().apply((BaseRequestOptions<?>) new RequestOptions().timeout(i)).listener(new d(str2, str)).into(imageView);
        } catch (Exception e) {
            OTLogger.a("OneTrust", "error on showing " + str2 + " logo, " + e);
        }
    }
}
