package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import zg.q;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class f implements com.bumptech.glide.request.h<Drawable> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ImageView d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public f(int i, int i2, ImageView imageView, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = imageView;
        this.e = i;
        this.f = i2;
    }

    public static final void b(ImageView imageView, String str, int i, int i2, String str2) {
        Intrinsics.checkNotNullParameter(imageView, "$this_loadLogo");
        Intrinsics.checkNotNullParameter(str2, "$navigatedFrom");
        g.c(imageView, str, i2, str2);
    }

    public final void a() {
        OTLogger.c("OneTrust", "Logo shown for " + this.a + " for url " + this.b);
    }

    public final boolean onLoadFailed(@Nullable q qVar, @Nullable Object obj, @Nullable ph.j<Drawable> jVar, boolean z) {
        OTLogger.c("OneTrust", "Logo shown for " + this.a + " failed for url " + this.b);
        if (Intrinsics.areEqual(this.b, this.c)) {
            return false;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final ImageView imageView = this.d;
        final String str = this.c;
        final int i = this.e;
        final int i2 = this.f;
        final String str2 = this.a;
        handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.extensions.e
            @Override // java.lang.Runnable
            public final void run() {
                f.b(imageView, str, i, i2, str2);
            }
        });
        return false;
    }

    public final /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, ph.j jVar, xg.a aVar, boolean z) {
        a();
        return false;
    }
}
