package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f29535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f29537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G1 f29538e;

    public D1(G1 g10, String str, long j10) {
        this.f29538e = g10;
        C2608m.f(str);
        this.f29534a = str;
        this.f29535b = j10;
    }

    public final long a() {
        if (!this.f29536c) {
            this.f29536c = true;
            this.f29537d = this.f29538e.o().getLong(this.f29534a, this.f29535b);
        }
        return this.f29537d;
    }

    public final void b(long j10) {
        SharedPreferences.Editor editorEdit = this.f29538e.o().edit();
        editorEdit.putLong(this.f29534a, j10);
        editorEdit.apply();
        this.f29537d = j10;
    }
}
