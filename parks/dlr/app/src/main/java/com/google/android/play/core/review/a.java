package com.google.android.play.core.review;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class a {
    public static fa0.b a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new c(new g(context));
    }
}
