package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f26615a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f26616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f26617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f26618d;

    public static int a(Context context) {
        b(context);
        return f26618d;
    }

    private static void b(Context context) {
        synchronized (f26615a) {
            try {
                if (f26616b) {
                    return;
                }
                f26616b = true;
                try {
                    Bundle bundle = C4.c.a(context).c(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f26617c = bundle.getString("com.google.app.id");
                    f26618d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
