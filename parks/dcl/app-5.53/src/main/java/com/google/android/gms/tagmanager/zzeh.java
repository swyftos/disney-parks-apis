package com.google.android.gms.tagmanager;

import android.net.Uri;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@ShowFirstParty
@VisibleForTesting
class zzeh {
    private static zzeh zzaip;
    private volatile zza zzaiq = zza.NONE;
    private volatile String zzair = null;
    private volatile String zzaec = null;
    private volatile String zzais = null;

    enum zza {
        NONE,
        CONTAINER,
        CONTAINER_DEBUG
    }

    zzeh() {
    }

    @ShowFirstParty
    static zzeh zziy() {
        zzeh zzehVar;
        synchronized (zzeh.class) {
            try {
                if (zzaip == null) {
                    zzaip = new zzeh();
                }
                zzehVar = zzaip;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzehVar;
    }

    final synchronized boolean zza(Uri uri) {
        try {
            try {
                String strDecode = URLDecoder.decode(uri.toString(), "UTF-8");
                if (strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_auth=\\S+&gtm_preview=\\d+(&gtm_debug=x)?$")) {
                    zzdi.zzab(strDecode.length() != 0 ? "Container preview url: ".concat(strDecode) : new String("Container preview url: "));
                    if (strDecode.matches(".*?&gtm_debug=x$")) {
                        this.zzaiq = zza.CONTAINER_DEBUG;
                    } else {
                        this.zzaiq = zza.CONTAINER;
                    }
                    this.zzais = uri.getQuery().replace("&gtm_debug=x", "");
                    if (this.zzaiq == zza.CONTAINER || this.zzaiq == zza.CONTAINER_DEBUG) {
                        String strValueOf = String.valueOf(this.zzais);
                        this.zzair = strValueOf.length() != 0 ? "/r?".concat(strValueOf) : new String("/r?");
                    }
                    this.zzaec = zzbh(this.zzais);
                    return true;
                }
                if (strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_preview=$")) {
                    if (!zzbh(uri.getQuery()).equals(this.zzaec)) {
                        return false;
                    }
                    String strValueOf2 = String.valueOf(this.zzaec);
                    zzdi.zzab(strValueOf2.length() != 0 ? "Exit preview mode for container: ".concat(strValueOf2) : new String("Exit preview mode for container: "));
                    this.zzaiq = zza.NONE;
                    this.zzair = null;
                    return true;
                }
                zzdi.zzac(strDecode.length() != 0 ? "Invalid preview uri: ".concat(strDecode) : new String("Invalid preview uri: "));
                return false;
            } catch (Throwable th) {
                throw th;
            }
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    final zza zziz() {
        return this.zzaiq;
    }

    final String zzja() {
        return this.zzair;
    }

    final String getContainerId() {
        return this.zzaec;
    }

    private static String zzbh(String str) {
        return str.split("&")[0].split("=")[1];
    }
}
