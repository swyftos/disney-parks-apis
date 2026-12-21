package com.google.android.gms.common.api.internal;

import W4.C2003k;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2589t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f26536a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f26537b = Collections.synchronizedMap(new WeakHashMap());

    private final void f(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f26536a) {
            map = new HashMap(this.f26536a);
        }
        synchronized (this.f26537b) {
            map2 = new HashMap(this.f26537b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C2003k) entry2.getKey()).d(new ApiException(status));
            }
        }
    }

    final void b(C2003k c2003k, boolean z10) {
        this.f26537b.put(c2003k, Boolean.valueOf(z10));
        c2003k.a().b(new C2588s(this, c2003k));
    }

    final void c(int i10, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        f(true, new Status(20, sb2.toString()));
    }

    public final void d() {
        f(false, C2575e.f26454p);
    }

    final boolean e() {
        return (this.f26536a.isEmpty() && this.f26537b.isEmpty()) ? false : true;
    }
}
