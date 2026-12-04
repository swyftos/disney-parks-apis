package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C0864b;
import com.google.android.gms.internal.measurement.zzd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzgw extends zzej {
    private final m4 f;
    private Boolean g;
    private String h;

    public zzgw(m4 m4Var, String str) {
        C0819m.l(m4Var);
        this.f = m4Var;
        this.h = null;
    }

    private final void S(C1423v c1423v, y4 y4Var) {
        this.f.e();
        this.f.j(c1423v, y4Var);
    }

    private final void v4(y4 y4Var, boolean z) {
        C0819m.l(y4Var);
        C0819m.f(y4Var.a);
        w4(y4Var.a, false);
        this.f.h0().L(y4Var.b, y4Var.q);
    }

    private final void w4(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.f.b().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.g == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.h) && !B4.p.a(this.f.f(), Binder.getCallingUid()) && !com.google.android.gms.common.h.a(this.f.f()).c(Binder.getCallingUid())) {
                        z2 = false;
                    }
                    this.g = Boolean.valueOf(z2);
                }
                if (this.g.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.f.b().r().b("Measurement Service called with invalid calling package. appId", C1410s1.z(str));
                throw e;
            }
        }
        if (this.h == null && com.google.android.gms.common.g.j(this.f.f(), Binder.getCallingUid(), str)) {
            this.h = str;
        }
        if (str.equals(this.h)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void C2(final Bundle bundle, y4 y4Var) {
        v4(y4Var, false);
        final String str = y4Var.a;
        C0819m.l(str);
        u4(new Runnable() { // from class: com.google.android.gms.measurement.internal.X1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t4(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void E1(y4 y4Var) {
        C0819m.f(y4Var.a);
        C0819m.l(y4Var.v);
        RunnableC1352g2 runnableC1352g2 = new RunnableC1352g2(this, y4Var);
        C0819m.l(runnableC1352g2);
        if (this.f.a().C()) {
            runnableC1352g2.run();
        } else {
            this.f.a().A(runnableC1352g2);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List E2(String str, String str2, String str3, boolean z) {
        w4(str, true);
        try {
            List<r4> list = (List) this.f.a().s(new CallableC1322b2(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (r4 r4Var : list) {
                if (z || !t4.W(r4Var.c)) {
                    arrayList.add(new p4(r4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f.b().r().c("Failed to get user properties as. appId", C1410s1.z(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List G3(String str, String str2, y4 y4Var) {
        v4(y4Var, false);
        String str3 = y4Var.a;
        C0819m.l(str3);
        try {
            return (List) this.f.a().s(new CallableC1328c2(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f.b().r().b("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List I1(String str, String str2, boolean z, y4 y4Var) {
        v4(y4Var, false);
        String str3 = y4Var.a;
        C0819m.l(str3);
        try {
            List<r4> list = (List) this.f.a().s(new CallableC1316a2(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (r4 r4Var : list) {
                if (z || !t4.W(r4Var.c)) {
                    arrayList.add(new p4(r4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f.b().r().c("Failed to query user properties. appId", C1410s1.z(y4Var.a), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void L1(p4 p4Var, y4 y4Var) {
        C0819m.l(p4Var);
        v4(y4Var, false);
        u4(new RunnableC1372k2(this, p4Var, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void M3(C1423v c1423v, String str, String str2) {
        C0819m.l(c1423v);
        C0819m.f(str);
        w4(str, true);
        u4(new RunnableC1362i2(this, c1423v, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void P1(y4 y4Var) {
        C0819m.f(y4Var.a);
        w4(y4Var.a, false);
        u4(new RunnableC1340e2(this, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final byte[] R2(C1423v c1423v, String str) {
        C0819m.f(str);
        C0819m.l(c1423v);
        w4(str, true);
        this.f.b().q().b("Log and bundle. event", this.f.X().d(c1423v.a));
        long jB = this.f.c().b() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f.a().t(new CallableC1367j2(this, c1423v, str)).get();
            if (bArr == null) {
                this.f.b().r().b("Log and bundle returned null. appId", C1410s1.z(str));
                bArr = new byte[0];
            }
            this.f.b().q().d("Log and bundle processed. event, size, time_ms", this.f.X().d(c1423v.a), Integer.valueOf(bArr.length), Long.valueOf((this.f.c().b() / 1000000) - jB));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f.b().r().d("Failed to log and bundle. appId, event, error", C1410s1.z(str), this.f.X().d(c1423v.a), e);
            return null;
        }
    }

    @VisibleForTesting
    final C1423v V(C1423v c1423v, y4 y4Var) {
        C1413t c1413t;
        if ("_cmp".equals(c1423v.a) && (c1413t = c1423v.b) != null && c1413t.h() != 0) {
            String strC0 = c1423v.b.c0("_cis");
            if ("referrer broadcast".equals(strC0) || "referrer API".equals(strC0)) {
                this.f.b().u().b("Event has been filtered ", c1423v.toString());
                return new C1423v("_cmpx", c1423v.b, c1423v.c, c1423v.d);
            }
        }
        return c1423v;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final String V2(y4 y4Var) {
        v4(y4Var, false);
        return this.f.j0(y4Var);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void c1(C1423v c1423v, y4 y4Var) {
        C0819m.l(c1423v);
        v4(y4Var, false);
        u4(new RunnableC1357h2(this, c1423v, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List d3(String str, String str2, String str3) {
        w4(str, true);
        try {
            return (List) this.f.a().s(new CallableC1334d2(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f.b().r().b("Failed to get conditional user properties as", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void d4(C1331d c1331d, y4 y4Var) {
        C0819m.l(c1331d);
        C0819m.l(c1331d.c);
        v4(y4Var, false);
        C1331d c1331d2 = new C1331d(c1331d);
        c1331d2.a = y4Var.a;
        u4(new Y1(this, c1331d2, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void f1(y4 y4Var) {
        v4(y4Var, false);
        u4(new RunnableC1382m2(this, y4Var));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void n1(long j, String str, String str2, String str3) {
        u4(new RunnableC1387n2(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void p0(C1331d c1331d) {
        C0819m.l(c1331d);
        C0819m.l(c1331d.c);
        C0819m.f(c1331d.a);
        w4(c1331d.a, true);
        u4(new Z1(this, new C1331d(c1331d)));
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List r0(y4 y4Var, boolean z) {
        v4(y4Var, false);
        String str = y4Var.a;
        C0819m.l(str);
        try {
            List<r4> list = (List) this.f.a().s(new CallableC1377l2(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (r4 r4Var : list) {
                if (z || !t4.W(r4Var.c)) {
                    arrayList.add(new p4(r4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f.b().r().c("Failed to get user properties. appId", C1410s1.z(y4Var.a), e);
            return null;
        }
    }

    final void s4(C1423v c1423v, y4 y4Var) {
        if (!this.f.a0().C(y4Var.a)) {
            S(c1423v, y4Var);
            return;
        }
        this.f.b().v().b("EES config found for", y4Var.a);
        Q1 q1A0 = this.f.a0();
        String str = y4Var.a;
        com.google.android.gms.internal.measurement.X x = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.X) q1A0.j.d(str);
        if (x == null) {
            this.f.b().v().b("EES not loaded for", y4Var.a);
            S(c1423v, y4Var);
            return;
        }
        try {
            Map mapI = this.f.g0().I(c1423v.b.Y(), true);
            String strA = T4.o.a(c1423v.a);
            if (strA == null) {
                strA = c1423v.a;
            }
            if (x.e(new C0864b(strA, c1423v.d, mapI))) {
                if (x.g()) {
                    this.f.b().v().b("EES edited event", c1423v.a);
                    S(this.f.g0().A(x.a().b()), y4Var);
                } else {
                    S(c1423v, y4Var);
                }
                if (x.f()) {
                    for (C0864b c0864b : x.a().c()) {
                        this.f.b().v().b("EES logging created event", c0864b.d());
                        S(this.f.g0().A(c0864b), y4Var);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.f.b().r().c("EES error. appId, eventName", y4Var.b, c1423v.a);
        }
        this.f.b().v().b("EES was not applied to event", c1423v.a);
        S(c1423v, y4Var);
    }

    final /* synthetic */ void t4(String str, Bundle bundle) {
        C1374l c1374lW = this.f.W();
        c1374lW.h();
        c1374lW.i();
        byte[] bArrI = c1374lW.b.g0().B(new C1399q(c1374lW.a, "", str, "dep", 0L, 0L, bundle)).i();
        c1374lW.a.b().v().c("Saving default event parameters, appId, data size", c1374lW.a.D().d(str), Integer.valueOf(bArrI.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrI);
        try {
            if (c1374lW.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c1374lW.a.b().r().b("Failed to insert default event parameters (got -1). appId", C1410s1.z(str));
            }
        } catch (SQLiteException e) {
            c1374lW.a.b().r().c("Error storing default event parameters. appId", C1410s1.z(str), e);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void u2(y4 y4Var) {
        v4(y4Var, false);
        u4(new RunnableC1346f2(this, y4Var));
    }

    @VisibleForTesting
    final void u4(Runnable runnable) {
        C0819m.l(runnable);
        if (this.f.a().C()) {
            runnable.run();
        } else {
            this.f.a().z(runnable);
        }
    }
}
