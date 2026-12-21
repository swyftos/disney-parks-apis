package com.onetrust.otpublishers.headless.cmp.ui.extensions;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class e implements RequestListener<Drawable> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ImageView d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public e(int i, int i2, ImageView imageView, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = imageView;
        this.e = i;
        this.f = i2;
    }

    public static final void a(ImageView imageView, String str, int i, int i2, String str2) {
        Intrinsics.checkNotNullParameter(imageView, "$this_loadLogo");
        Intrinsics.checkNotNullParameter(str2, "$navigatedFrom");
        f.a(imageView, str, i2, str2);
    }

    public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
        OTLogger.a("OneTrust", "Logo shown for " + this.a + " failed for url " + this.b);
        if (Intrinsics.areEqual(this.b, this.c)) {
            return false;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final ImageView imageView = this.d;
        final String str = this.c;
        final int i = this.e;
        final int i2 = this.f;
        final String str2 = this.a;
        handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.extensions.e$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e.a(imageView, str, i, i2, str2);
            }
        });
        return false;
    }

    public final /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
        a();
        return false;
    }

    public final void a() {
        OTLogger.a("OneTrust", "Logo shown for " + this.a + " for url " + this.b);
    }
}
