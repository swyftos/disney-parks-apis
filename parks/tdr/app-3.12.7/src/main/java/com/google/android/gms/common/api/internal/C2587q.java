package com.google.android.gms.common.api.internal;

import W4.C2003k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C2596a;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2587q {
    public static void a(Status status, C2003k<Void> c2003k) {
        b(status, null, c2003k);
    }

    public static <ResultT> void b(Status status, ResultT resultt, C2003k<ResultT> c2003k) {
        if (status.b0()) {
            c2003k.c(resultt);
        } else {
            c2003k.b(C2596a.a(status));
        }
    }

    @ResultIgnorabilityUnspecified
    public static <ResultT> boolean c(Status status, ResultT resultt, C2003k<ResultT> c2003k) {
        return status.b0() ? c2003k.e(resultt) : c2003k.d(C2596a.a(status));
    }
}
