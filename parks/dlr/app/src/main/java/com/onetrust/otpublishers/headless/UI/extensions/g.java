package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.Color;
import android.widget.ImageView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class g {
    public static final void a(int i, int i2, @NotNull ImageView imageView, @Nullable String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str3, "navigatedFrom");
        f fVar = new f(i, i2, imageView, str3, str, str2);
        if (str == null || str.length() == 0) {
            c(imageView, str2, i2, str3);
        } else {
            com.bumptech.glide.b.u(imageView).l(str).j().t0(new com.bumptech.glide.request.i().j0(i2)).F0(fVar).D0(imageView);
        }
    }

    public static final void b(@NotNull ImageView imageView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static final void c(ImageView imageView, String str, int i, String str2) {
        try {
            com.bumptech.glide.b.u(imageView).l(str).j().t0(new com.bumptech.glide.request.i().j0(i)).F0(new d(str2, str)).D0(imageView);
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error on showing " + str2 + " logo, " + e);
        }
    }
}
