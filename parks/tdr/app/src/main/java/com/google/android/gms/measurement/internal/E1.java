package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E1 {

    @VisibleForTesting
    final String a;
    private final String b;
    private final String c;
    private final long d;
    final /* synthetic */ G1 e;

    /* synthetic */ E1(G1 g1, String str, long j, T4.g gVar) {
        this.e = g1;
        C0819m.f("health_monitor");
        C0819m.a(j > 0);
        this.a = "health_monitor:start";
        this.b = "health_monitor:count";
        this.c = "health_monitor:value";
        this.d = j;
    }

    private final long c() {
        return this.e.o().getLong(this.a, 0L);
    }

    private final void d() {
        this.e.h();
        long jA = this.e.a.c().a();
        SharedPreferences.Editor editorEdit = this.e.o().edit();
        editorEdit.remove(this.b);
        editorEdit.remove(this.c);
        editorEdit.putLong(this.a, jA);
        editorEdit.apply();
    }

    public final Pair a() {
        long jAbs;
        this.e.h();
        this.e.h();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - this.e.a.c().a());
        }
        long j = this.d;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > j + j) {
            d();
            return null;
        }
        String string = this.e.o().getString(this.c, null);
        long j2 = this.e.o().getLong(this.b, 0L);
        d();
        return (string == null || j2 <= 0) ? G1.x : new Pair(string, Long.valueOf(j2));
    }

    public final void b(String str, long j) {
        this.e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.e.o().getLong(this.b, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = this.e.o().edit();
            editorEdit.putString(this.c, str);
            editorEdit.putLong(this.b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.e.a.N().u().nextLong();
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.e.o().edit();
        if ((Long.MAX_VALUE & jNextLong) < j4) {
            editorEdit2.putString(this.c, str);
        }
        editorEdit2.putLong(this.b, j3);
        editorEdit2.apply();
    }
}
