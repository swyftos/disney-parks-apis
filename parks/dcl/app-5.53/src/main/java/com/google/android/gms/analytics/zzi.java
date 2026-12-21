package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.google.android.gms.analytics.zzi;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
public abstract class zzi<T extends zzi> {
    public abstract void zzb(T t);

    public static String zza(Map map) {
        return zza(map, 1);
    }

    public static String zza(Object obj) {
        return zza(obj, 0);
    }

    private static String zza(Object obj, int i) {
        if (i > 10) {
            return "ERROR: Recursive toString calls";
        }
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            if (TextUtils.isEmpty((String) obj)) {
                return "";
            }
            return obj.toString();
        }
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() == 0) {
                return "";
            }
            return obj.toString();
        }
        if (obj instanceof Long) {
            if (((Long) obj).longValue() == 0) {
                return "";
            }
            return obj.toString();
        }
        if (obj instanceof Double) {
            if (((Double) obj).doubleValue() == FolioConstants.AMOUNT_ZERO) {
                return "";
            }
            return obj.toString();
        }
        if (obj instanceof Boolean) {
            if (!((Boolean) obj).booleanValue()) {
                return "";
            }
            return obj.toString();
        }
        if (obj instanceof List) {
            StringBuilder sb = new StringBuilder();
            if (i > 0) {
                sb.append("[");
            }
            int length = sb.length();
            for (Object obj2 : (List) obj) {
                if (sb.length() > length) {
                    sb.append(", ");
                }
                sb.append(zza(obj2, i + 1));
            }
            if (i > 0) {
                sb.append("]");
            }
            return sb.toString();
        }
        if (obj instanceof Map) {
            StringBuilder sb2 = new StringBuilder();
            boolean z = false;
            int length2 = 0;
            for (Map.Entry entry : new TreeMap((Map) obj).entrySet()) {
                String strZza = zza(entry.getValue(), i + 1);
                if (!TextUtils.isEmpty(strZza)) {
                    if (i > 0 && !z) {
                        sb2.append("{");
                        length2 = sb2.length();
                        z = true;
                    }
                    if (sb2.length() > length2) {
                        sb2.append(", ");
                    }
                    sb2.append((String) entry.getKey());
                    sb2.append('=');
                    sb2.append(strZza);
                }
            }
            if (z) {
                sb2.append("}");
            }
            return sb2.toString();
        }
        return obj.toString();
    }
}
