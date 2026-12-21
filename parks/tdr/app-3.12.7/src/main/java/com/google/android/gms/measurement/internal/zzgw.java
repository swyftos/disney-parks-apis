package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C2653b;
import com.google.android.gms.internal.measurement.zzd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzgw extends zzej {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m4 f30428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f30429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f30430h;

    public zzgw(m4 m4Var, String str) {
        C2608m.l(m4Var);
        this.f30428f = m4Var;
        this.f30430h = null;
    }

    private final void S(C3212v c3212v, y4 y4Var) {
        this.f30428f.e();
        this.f30428f.j(c3212v, y4Var);
    }

    private final void v4(y4 y4Var, boolean z10) {
        C2608m.l(y4Var);
        C2608m.f(y4Var.f30392a);
        w4(y4Var.f30392a, false);
        this.f30428f.h0().L(y4Var.f30393b, y4Var.f30408q);
    }

    private final void w4(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            this.f30428f.b().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.f30429g == null) {
                    boolean z11 = true;
                    if (!"com.google.android.gms".equals(this.f30430h) && !A4.o.a(this.f30428f.f(), Binder.getCallingUid()) && !com.google.android.gms.common.h.a(this.f30428f.f()).c(Binder.getCallingUid())) {
                        z11 = false;
                    }
                    this.f30429g = Boolean.valueOf(z11);
                }
                if (this.f30429g.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                this.f30428f.b().r().b("Measurement Service called with invalid calling package. appId", C3199s1.z(str));
                throw e10;
            }
        }
        if (this.f30430h == null && com.google.android.gms.common.g.j(this.f30428f.f(), Binder.getCallingUid(), str)) {
            this.f30430h = str;
        }
        if (str.equals(this.f30430h)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void D1(y4 y4Var) {
        C2608m.f(y4Var.f30392a);
        C2608m.l(y4Var.f30413v);
        RunnableC3141g2 runnableC3141g2 = new RunnableC3141g2(this, y4Var);
        C2608m.l(runnableC3141g2);
        if (this.f30428f.a().C()) {
            runnableC3141g2.run();
        } else {
            this.f30428f.a().A(runnableC3141g2);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void E2(final Bundle bundle, y4 y4Var) {
        v4(y4Var, false);
        final String str = y4Var.f30392a;
        C2608m.l(str);
        u4(new Runnable() { // from class: com.google.android.gms.measurement.internal.X1
            @Override // java.lang.Runnable
            public final void run() {
                this.f29829a.t4(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List F3(String str, String str2, y4 y4Var) {
        v4(y4Var, false);
        String str3 = y4Var.f30392a;
        C2608m.l(str3);
        try {
            return (List) this.f30428f.a().s(new CallableC3117c2(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f30428f.b().r().b("Failed to get conditional user properties", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List G2(String str, String str2, String str3, boolean z10) {
        w4(str, true);
        try {
            List<r4> list = (List) this.f30428f.a().s(new CallableC3111b2(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (r4 r4Var : list) {
                if (z10 || !t4.W(r4Var.f30281c)) {
                    arrayList.add(new p4(r4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            this.f30428f.b().r().c("Failed to get user properties as. appId", C3199s1.z(str), e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List H1(String str, String str2, boolean z10, y4 y4Var) {
        v4(y4Var, false);
        String str3 = y4Var.f30392a;
        C2608m.l(str3);
        try {
            List<r4> list = (List) this.f30428f.a().s(new CallableC3105a2(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (r4 r4Var : list) {
                if (z10 || !t4.W(r4Var.f30281c)) {
                    arrayList.add(new p4(r4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            this.f30428f.b().r().c("Failed to query user properties. appId", C3199s1.z(y4Var.f30392a), e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void L1(p4 p4Var, y4 y4Var) {
        C2608m.l(p4Var);
        v4(y4Var, false);
        u4(new RunnableC3161k2(this, p4Var, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void L3(C3212v c3212v, String str, String str2) {
        C2608m.l(c3212v);
        C2608m.f(str);
        w4(str, true);
        u4(new RunnableC3151i2(this, c3212v, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void P1(y4 y4Var) {
        C2608m.f(y4Var.f30392a);
        w4(y4Var.f30392a, false);
        u4(new RunnableC3129e2(this, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final byte[] S2(C3212v c3212v, String str) {
        C2608m.f(str);
        C2608m.l(c3212v);
        w4(str, true);
        this.f30428f.b().q().b("Log and bundle. event", this.f30428f.X().d(c3212v.f30335a));
        long jB = this.f30428f.c().b() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f30428f.a().t(new CallableC3156j2(this, c3212v, str)).get();
            if (bArr == null) {
                this.f30428f.b().r().b("Log and bundle returned null. appId", C3199s1.z(str));
                bArr = new byte[0];
            }
            this.f30428f.b().q().d("Log and bundle processed. event, size, time_ms", this.f30428f.X().d(c3212v.f30335a), Integer.valueOf(bArr.length), Long.valueOf((this.f30428f.c().b() / 1000000) - jB));
            return bArr;
        } catch (InterruptedException | ExecutionException e10) {
            this.f30428f.b().r().d("Failed to log and bundle. appId, event, error", C3199s1.z(str), this.f30428f.X().d(c3212v.f30335a), e10);
            return null;
        }
    }

    @VisibleForTesting
    final C3212v V(C3212v c3212v, y4 y4Var) {
        C3202t c3202t;
        if ("_cmp".equals(c3212v.f30335a) && (c3202t = c3212v.f30336b) != null && c3202t.h() != 0) {
            String strC0 = c3212v.f30336b.c0("_cis");
            if ("referrer broadcast".equals(strC0) || "referrer API".equals(strC0)) {
                this.f30428f.b().u().b("Event has been filtered ", c3212v.toString());
                return new C3212v("_cmpx", c3212v.f30336b, c3212v.f30337c, c3212v.f30338d);
            }
        }
        return c3212v;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final String W2(y4 y4Var) {
        v4(y4Var, false);
        return this.f30428f.j0(y4Var);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void b1(C3212v c3212v, y4 y4Var) {
        C2608m.l(c3212v);
        v4(y4Var, false);
        u4(new RunnableC3146h2(this, c3212v, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List c3(String str, String str2, String str3) {
        w4(str, true);
        try {
            return (List) this.f30428f.a().s(new CallableC3123d2(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f30428f.b().r().b("Failed to get conditional user properties as", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void c4(C3120d c3120d, y4 y4Var) {
        C2608m.l(c3120d);
        C2608m.l(c3120d.f29894c);
        v4(y4Var, false);
        C3120d c3120d2 = new C3120d(c3120d);
        c3120d2.f29892a = y4Var.f30392a;
        u4(new Y1(this, c3120d2, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void d1(y4 y4Var) {
        v4(y4Var, false);
        u4(new RunnableC3171m2(this, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void m1(long j10, String str, String str2, String str3) {
        u4(new RunnableC3176n2(this, str2, str3, str, j10));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void p0(C3120d c3120d) {
        C2608m.l(c3120d);
        C2608m.l(c3120d.f29894c);
        C2608m.f(c3120d.f29892a);
        w4(c3120d.f29892a, true);
        u4(new Z1(this, new C3120d(c3120d)));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List r0(y4 y4Var, boolean z10) {
        v4(y4Var, false);
        String str = y4Var.f30392a;
        C2608m.l(str);
        try {
            List<r4> list = (List) this.f30428f.a().s(new CallableC3166l2(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (r4 r4Var : list) {
                if (z10 || !t4.W(r4Var.f30281c)) {
                    arrayList.add(new p4(r4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            this.f30428f.b().r().c("Failed to get user properties. appId", C3199s1.z(y4Var.f30392a), e10);
            return null;
        }
    }

    final void s4(C3212v c3212v, y4 y4Var) {
        if (!this.f30428f.a0().C(y4Var.f30392a)) {
            S(c3212v, y4Var);
            return;
        }
        this.f30428f.b().v().b("EES config found for", y4Var.f30392a);
        Q1 q1A0 = this.f30428f.a0();
        String str = y4Var.f30392a;
        com.google.android.gms.internal.measurement.X x10 = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.X) q1A0.f29702j.d(str);
        if (x10 == null) {
            this.f30428f.b().v().b("EES not loaded for", y4Var.f30392a);
            S(c3212v, y4Var);
            return;
        }
        try {
            Map mapI = this.f30428f.g0().I(c3212v.f30336b.Y(), true);
            String strA = S4.o.a(c3212v.f30335a);
            if (strA == null) {
                strA = c3212v.f30335a;
            }
            if (x10.e(new C2653b(strA, c3212v.f30338d, mapI))) {
                if (x10.g()) {
                    this.f30428f.b().v().b("EES edited event", c3212v.f30335a);
                    S(this.f30428f.g0().A(x10.a().b()), y4Var);
                } else {
                    S(c3212v, y4Var);
                }
                if (x10.f()) {
                    for (C2653b c2653b : x10.a().c()) {
                        this.f30428f.b().v().b("EES logging created event", c2653b.d());
                        S(this.f30428f.g0().A(c2653b), y4Var);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.f30428f.b().r().c("EES error. appId, eventName", y4Var.f30393b, c3212v.f30335a);
        }
        this.f30428f.b().v().b("EES was not applied to event", c3212v.f30335a);
        S(c3212v, y4Var);
    }

    final /* synthetic */ void t4(String str, Bundle bundle) {
        C3163l c3163lW = this.f30428f.W();
        c3163lW.h();
        c3163lW.i();
        byte[] bArrI = c3163lW.f29868b.g0().B(new C3188q(c3163lW.f30193a, "", str, "dep", 0L, 0L, bundle)).i();
        c3163lW.f30193a.b().v().c("Saving default event parameters, appId, data size", c3163lW.f30193a.D().d(str), Integer.valueOf(bArrI.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrI);
        try {
            if (c3163lW.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c3163lW.f30193a.b().r().b("Failed to insert default event parameters (got -1). appId", C3199s1.z(str));
            }
        } catch (SQLiteException e10) {
            c3163lW.f30193a.b().r().c("Error storing default event parameters. appId", C3199s1.z(str), e10);
        }
    }

    @VisibleForTesting
    final void u4(Runnable runnable) {
        C2608m.l(runnable);
        if (this.f30428f.a().C()) {
            runnable.run();
        } else {
            this.f30428f.a().z(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void w2(y4 y4Var) {
        v4(y4Var, false);
        u4(new RunnableC3135f2(this, y4Var));
    }
}
