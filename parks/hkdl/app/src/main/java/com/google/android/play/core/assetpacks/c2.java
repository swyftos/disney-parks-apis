package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class c2 {
    private static wa0.c a;

    static synchronized wa0.c a(Context context) {
        try {
            if (a == null) {
                f1 f1Var = new f1(null);
                f1Var.b(new c4(xa0.h.a(context)));
                a = f1Var.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
