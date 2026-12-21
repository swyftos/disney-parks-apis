package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2572b<O extends com.google.android.gms.common.api.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f26445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.d f26446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26447d;

    private C2572b(com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, String str) {
        this.f26445b = aVar;
        this.f26446c = dVar;
        this.f26447d = str;
        this.f26444a = C2607l.b(aVar, dVar, str);
    }

    public static <O extends com.google.android.gms.common.api.a.d> C2572b<O> a(com.google.android.gms.common.api.a<O> aVar, O o10, String str) {
        return new C2572b<>(aVar, o10, str);
    }

    public final String b() {
        return this.f26445b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2572b)) {
            return false;
        }
        C2572b c2572b = (C2572b) obj;
        return C2607l.a(this.f26445b, c2572b.f26445b) && C2607l.a(this.f26446c, c2572b.f26446c) && C2607l.a(this.f26447d, c2572b.f26447d);
    }

    public final int hashCode() {
        return this.f26444a;
    }
}
