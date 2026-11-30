package com.google.android.play.integrity.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes30.dex */
public final class h {
    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }
}
