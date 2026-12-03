package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.C0818l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class K {
    private final C0783b a;
    private final com.google.android.gms.common.d b;

    /* synthetic */ K(C0783b c0783b, com.google.android.gms.common.d dVar, J j) {
        this.a = c0783b;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof K)) {
            K k = (K) obj;
            if (C0818l.a(this.a, k.a) && C0818l.a(this.b, k.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C0818l.b(this.a, this.b);
    }

    public final String toString() {
        return C0818l.c(this).a("key", this.a).a("feature", this.b).toString();
    }
}
