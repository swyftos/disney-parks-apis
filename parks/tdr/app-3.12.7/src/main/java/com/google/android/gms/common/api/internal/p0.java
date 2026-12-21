package com.google.android.gms.common.api.internal;

import W4.C2003k;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S.a f26522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S.a f26523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2003k f26524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26526e;

    public final Set a() {
        return this.f26522a.keySet();
    }

    public final void b(C2572b c2572b, com.google.android.gms.common.b bVar, String str) {
        this.f26522a.put(c2572b, bVar);
        this.f26523b.put(c2572b, str);
        this.f26525d--;
        if (!bVar.a0()) {
            this.f26526e = true;
        }
        if (this.f26525d == 0) {
            if (!this.f26526e) {
                this.f26524c.c(this.f26523b);
            } else {
                this.f26524c.b(new AvailabilityException(this.f26522a));
            }
        }
    }
}
