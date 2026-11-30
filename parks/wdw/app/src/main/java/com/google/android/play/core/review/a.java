package com.google.android.play.core.review;

import android.content.Context;

/* JADX INFO: loaded from: classes30.dex */
public class a {
    public static nb0.b a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new c(new g(context));
    }
}
