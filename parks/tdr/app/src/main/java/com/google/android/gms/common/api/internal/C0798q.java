package com.google.android.gms.common.api.internal;

import X4.C0767k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C0807a;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0798q {
    public static void a(Status status, C0767k<Void> c0767k) {
        b(status, null, c0767k);
    }

    public static <ResultT> void b(Status status, ResultT resultt, C0767k<ResultT> c0767k) {
        if (status.b0()) {
            c0767k.c(resultt);
        } else {
            c0767k.b(C0807a.a(status));
        }
    }

    @ResultIgnorabilityUnspecified
    public static <ResultT> boolean c(Status status, ResultT resultt, C0767k<ResultT> c0767k) {
        return status.b0() ? c0767k.e(resultt) : c0767k.d(C0807a.a(status));
    }
}
