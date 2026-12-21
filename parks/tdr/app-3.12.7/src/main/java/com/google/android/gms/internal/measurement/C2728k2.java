package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2728k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S.k f27508a;

    C2728k2(S.k kVar) {
        this.f27508a = kVar;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        S.k kVar = (S.k) this.f27508a.get(uri.toString());
        if (kVar == null) {
            return null;
        }
        return (String) kVar.get("".concat(String.valueOf(str3)));
    }
}
