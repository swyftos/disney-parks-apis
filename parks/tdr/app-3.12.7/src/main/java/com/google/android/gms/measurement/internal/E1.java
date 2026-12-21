package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final String f29546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G1 f29550e;

    /* synthetic */ E1(G1 g10, String str, long j10, S4.g gVar) {
        this.f29550e = g10;
        C2608m.f("health_monitor");
        C2608m.a(j10 > 0);
        this.f29546a = "health_monitor:start";
        this.f29547b = "health_monitor:count";
        this.f29548c = "health_monitor:value";
        this.f29549d = j10;
    }

    private final long c() {
        return this.f29550e.o().getLong(this.f29546a, 0L);
    }

    private final void d() {
        this.f29550e.h();
        long jA = this.f29550e.f30193a.c().a();
        SharedPreferences.Editor editorEdit = this.f29550e.o().edit();
        editorEdit.remove(this.f29547b);
        editorEdit.remove(this.f29548c);
        editorEdit.putLong(this.f29546a, jA);
        editorEdit.apply();
    }

    public final Pair a() {
        long jAbs;
        this.f29550e.h();
        this.f29550e.h();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - this.f29550e.f30193a.c().a());
        }
        long j10 = this.f29549d;
        if (jAbs < j10) {
            return null;
        }
        if (jAbs > j10 + j10) {
            d();
            return null;
        }
        String string = this.f29550e.o().getString(this.f29548c, null);
        long j11 = this.f29550e.o().getLong(this.f29547b, 0L);
        d();
        return (string == null || j11 <= 0) ? G1.f29577x : new Pair(string, Long.valueOf(j11));
    }

    public final void b(String str, long j10) {
        this.f29550e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j11 = this.f29550e.o().getLong(this.f29547b, 0L);
        if (j11 <= 0) {
            SharedPreferences.Editor editorEdit = this.f29550e.o().edit();
            editorEdit.putString(this.f29548c, str);
            editorEdit.putLong(this.f29547b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.f29550e.f30193a.N().u().nextLong();
        long j12 = j11 + 1;
        long j13 = Long.MAX_VALUE / j12;
        SharedPreferences.Editor editorEdit2 = this.f29550e.o().edit();
        if ((Long.MAX_VALUE & jNextLong) < j13) {
            editorEdit2.putString(this.f29548c, str);
        }
        editorEdit2.putLong(this.f29547b, j12);
        editorEdit2.apply();
    }
}
