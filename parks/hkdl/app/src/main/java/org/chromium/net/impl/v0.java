package org.chromium.net.impl;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class v0 {
    private static final Object a = new Object();

    @SuppressLint({"StaticFieldLeak"})
    private static Context b;
    private static Bundle c;

    private static Bundle a(Context context) {
        Bundle bundle;
        ServiceInfo serviceInfo;
        Bundle bundle2;
        Context applicationContext = context.getApplicationContext();
        synchronized (a) {
            if (applicationContext != b) {
                go0.c cVarA = go0.c.a("CronetManifest#getMetaData fetching info");
                try {
                    try {
                        serviceInfo = applicationContext.getPackageManager().getServiceInfo(new ComponentName(applicationContext, "android.net.http.MetaDataHolder"), 787072);
                    } catch (Throwable th) {
                        if (cVarA != null) {
                            try {
                                cVarA.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                    serviceInfo = null;
                }
                if (serviceInfo == null || (bundle2 = serviceInfo.metaData) == null) {
                    bundle2 = new Bundle();
                }
                c = bundle2;
                b = applicationContext;
                if (cVarA != null) {
                    cVarA.close();
                }
            }
            bundle = c;
        }
        return bundle;
    }

    public static boolean b(Context context, t0.d dVar) {
        return a(context).getBoolean("android.net.http.EnableTelemetry", dVar == t0.d.CRONET_SOURCE_PLATFORM || dVar == t0.d.CRONET_SOURCE_PLAY_SERVICES);
    }

    public static boolean c(Context context) {
        return a(context).getBoolean("android.net.http.ReadHttpFlags", true);
    }

    public static boolean d(Context context) {
        return a(context).getBoolean("android.net.http.UsePerfetto", true);
    }
}
