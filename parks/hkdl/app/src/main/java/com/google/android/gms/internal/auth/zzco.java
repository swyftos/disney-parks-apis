package com.google.android.gms.internal.auth;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzco {
    private final Map<String, Map<String, String>> zza;

    zzco(Map<String, Map<String, String>> map) {
        this.zza = map;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        Map<String, String> map = this.zza.get(uri.toString());
        if (map == null) {
            return null;
        }
        String strValueOf = String.valueOf(str3);
        return map.get(strValueOf.length() != 0 ? C4Constants.LogDomain.DEFAULT.concat(strValueOf) : new String(C4Constants.LogDomain.DEFAULT));
    }
}
