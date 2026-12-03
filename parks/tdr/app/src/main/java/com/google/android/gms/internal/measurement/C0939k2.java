package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0939k2 {
    private final S.k a;

    C0939k2(S.k kVar) {
        this.a = kVar;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        S.k kVar = (S.k) this.a.get(uri.toString());
        if (kVar == null) {
            return null;
        }
        return (String) kVar.get("".concat(String.valueOf(str3)));
    }
}
