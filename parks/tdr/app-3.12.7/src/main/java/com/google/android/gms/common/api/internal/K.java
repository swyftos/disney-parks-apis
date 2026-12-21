package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2572b f26408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.d f26409b;

    /* synthetic */ K(C2572b c2572b, com.google.android.gms.common.d dVar, J j10) {
        this.f26408a = c2572b;
        this.f26409b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof K)) {
            K k10 = (K) obj;
            if (C2607l.a(this.f26408a, k10.f26408a) && C2607l.a(this.f26409b, k10.f26409b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C2607l.b(this.f26408a, this.f26409b);
    }

    public final String toString() {
        return C2607l.c(this).a("key", this.f26408a).a("feature", this.f26409b).toString();
    }
}
