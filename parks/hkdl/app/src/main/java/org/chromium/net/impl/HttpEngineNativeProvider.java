package org.chromium.net.impl;

import android.content.Context;
import android.net.http.HttpEngine;
import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class HttpEngineNativeProvider extends org.chromium.net.g {
    public HttpEngineNativeProvider(Context context) {
        super(context);
    }

    static boolean i() {
        return Build.VERSION.SDK_INT >= 30 && SdkExtensions.getExtensionVersion(31) >= 7;
    }

    @Override // org.chromium.net.g
    public org.chromium.net.e.a c() {
        go0.c cVarA = go0.c.a("HttpEngineNativeProvider#createBuilder");
        try {
            j1.a();
            org.chromium.net.i.a aVar = new org.chromium.net.i.a(new f(i1.a(this.a)));
            if (cVarA != null) {
                cVarA.close();
            }
            return aVar;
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
    }

    @Override // org.chromium.net.g
    public String e() {
        return "HttpEngine-Native-Provider";
    }

    @Override // org.chromium.net.g
    public String f() {
        return HttpEngine.getVersionString();
    }

    @Override // org.chromium.net.g
    public boolean g() {
        return i();
    }
}
