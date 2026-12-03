package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0783b<O extends com.google.android.gms.common.api.a.d> {
    private final int a;
    private final com.google.android.gms.common.api.a b;
    private final com.google.android.gms.common.api.a.d c;
    private final String d;

    private C0783b(com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, String str) {
        this.b = aVar;
        this.c = dVar;
        this.d = str;
        this.a = C0818l.b(aVar, dVar, str);
    }

    public static <O extends com.google.android.gms.common.api.a.d> C0783b<O> a(com.google.android.gms.common.api.a<O> aVar, O o, String str) {
        return new C0783b<>(aVar, o, str);
    }

    public final String b() {
        return this.b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0783b)) {
            return false;
        }
        C0783b c0783b = (C0783b) obj;
        return C0818l.a(this.b, c0783b.b) && C0818l.a(this.c, c0783b.c) && C0818l.a(this.d, c0783b.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
