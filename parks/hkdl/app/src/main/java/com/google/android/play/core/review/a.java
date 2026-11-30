package com.google.android.play.core.review;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class a {
    public static bb0.b a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new c(new g(context));
    }
}
