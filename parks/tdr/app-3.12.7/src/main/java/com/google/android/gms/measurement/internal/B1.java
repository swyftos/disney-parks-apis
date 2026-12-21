package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f29499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G1 f29502e;

    public B1(G1 g10, String str, boolean z10) {
        this.f29502e = g10;
        C2608m.f(str);
        this.f29498a = str;
        this.f29499b = z10;
    }

    public final void a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f29502e.o().edit();
        editorEdit.putBoolean(this.f29498a, z10);
        editorEdit.apply();
        this.f29501d = z10;
    }

    public final boolean b() {
        if (!this.f29500c) {
            this.f29500c = true;
            this.f29501d = this.f29502e.o().getBoolean(this.f29498a, this.f29499b);
        }
        return this.f29501d;
    }
}
