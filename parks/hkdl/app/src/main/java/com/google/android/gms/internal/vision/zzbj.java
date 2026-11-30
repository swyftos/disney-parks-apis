package com.google.android.gms.internal.vision;

import android.net.Uri;
import androidx.collection.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzbj {
    private static final a<String, Uri> zza = new a<>();

    public static synchronized Uri zza(String str) {
        Uri uri;
        try {
            a<String, Uri> aVar = zza;
            uri = (Uri) aVar.get(str);
            if (uri == null) {
                String strValueOf = String.valueOf(Uri.encode(str));
                uri = Uri.parse(strValueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(strValueOf) : new String("content://com.google.android.gms.phenotype/"));
                aVar.put(str, uri);
            }
        } catch (Throwable th) {
            throw th;
        }
        return uri;
    }
}
