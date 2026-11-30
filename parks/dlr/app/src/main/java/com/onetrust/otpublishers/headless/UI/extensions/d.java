package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.drawable.Drawable;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.jetbrains.annotations.Nullable;
import zg.q;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class d implements com.bumptech.glide.request.h<Drawable> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public d(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final void a() {
        OTLogger.c("OneTrust", "Logo shown for " + this.a + " for url " + this.b);
    }

    public final boolean onLoadFailed(@Nullable q qVar, @Nullable Object obj, @Nullable ph.j<Drawable> jVar, boolean z) {
        OTLogger.c("OneTrust", "Logo shown for " + this.a + " failed for url " + this.b);
        return false;
    }

    public final /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, ph.j jVar, xg.a aVar, boolean z) {
        a();
        return false;
    }
}
