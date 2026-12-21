package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f29564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ G1 f29565d;

    public F1(G1 g10, String str, String str2) {
        this.f29565d = g10;
        C2608m.f(str);
        this.f29562a = str;
    }

    public final String a() {
        if (!this.f29563b) {
            this.f29563b = true;
            this.f29564c = this.f29565d.o().getString(this.f29562a, null);
        }
        return this.f29564c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f29565d.o().edit();
        editorEdit.putString(this.f29562a, str);
        editorEdit.apply();
        this.f29564c = str;
    }
}
