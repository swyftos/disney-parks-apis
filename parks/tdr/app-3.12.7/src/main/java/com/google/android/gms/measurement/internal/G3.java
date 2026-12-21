package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class G3 extends AbstractC3224x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F3 f29601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zzek f29602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f29603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC3178o f29604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X3 f29605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f29606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC3178o f29607i;

    protected G3(W1 w10) {
        super(w10);
        this.f29606h = new ArrayList();
        this.f29605g = new X3(w10.c());
        this.f29601c = new F3(this);
        this.f29604f = new C3192q3(this, w10);
        this.f29607i = new C3201s3(this, w10);
    }

    private final y4 C(boolean z10) {
        Pair pairA;
        this.f30193a.d();
        C3160k1 c3160k1B = this.f30193a.B();
        String str = null;
        if (z10) {
            C3199s1 c3199s1B = this.f30193a.b();
            if (c3199s1B.f30193a.F().f29579d != null && (pairA = c3199s1B.f30193a.F().f29579d.a()) != null && pairA != G1.f29577x) {
                str = String.valueOf(pairA.second) + ":" + ((String) pairA.first);
            }
        }
        return c3160k1B.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.f30193a.b().v().b("Processing queued up service tasks", Integer.valueOf(this.f29606h.size()));
        Iterator it = this.f29606h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                this.f30193a.b().r().b("Task exception while flushing queue", e10);
            }
        }
        this.f29606h.clear();
        this.f29607i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.f29605g.b();
        AbstractC3178o abstractC3178o = this.f29604f;
        this.f30193a.z();
        abstractC3178o.d(((Long) C3155j1.f30011K.a(null)).longValue());
    }

    private final void F(Runnable runnable) throws IllegalStateException {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.f29606h.size();
        this.f30193a.z();
        if (size >= 1000) {
            this.f30193a.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.f29606h.add(runnable);
        this.f29607i.d(60000L);
        P();
    }

    private final boolean G() {
        this.f30193a.d();
        return true;
    }

    static /* bridge */ /* synthetic */ void M(G3 g10, ComponentName componentName) {
        g10.h();
        if (g10.f29602d != null) {
            g10.f29602d = null;
            g10.f30193a.b().v().b("Disconnected from device MeasurementService", componentName);
            g10.h();
            g10.P();
        }
    }

    final boolean A() {
        h();
        i();
        return !B() || this.f30193a.N().o0() >= ((Integer) C3155j1.f30042h0.a(null)).intValue();
    }

    final boolean B() {
        h();
        i();
        if (this.f29603e == null) {
            h();
            i();
            G1 g1F = this.f30193a.F();
            g1F.h();
            boolean z10 = false;
            Boolean boolValueOf = !g1F.o().contains("use_service") ? null : Boolean.valueOf(g1F.o().getBoolean("use_service", false));
            boolean z11 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.f30193a.d();
                if (this.f30193a.B().o() == 1) {
                    z10 = true;
                } else {
                    this.f30193a.b().v().a("Checking service availability");
                    int iP0 = this.f30193a.N().p0(12451000);
                    if (iP0 == 0) {
                        this.f30193a.b().v().a("Service available");
                    } else if (iP0 == 1) {
                        this.f30193a.b().v().a("Service missing");
                    } else if (iP0 != 2) {
                        if (iP0 == 3) {
                            this.f30193a.b().w().a("Service disabled");
                        } else if (iP0 == 9) {
                            this.f30193a.b().w().a("Service invalid");
                        } else if (iP0 != 18) {
                            this.f30193a.b().w().b("Unexpected service status", Integer.valueOf(iP0));
                        } else {
                            this.f30193a.b().w().a("Service updating");
                        }
                        z11 = false;
                    } else {
                        this.f30193a.b().q().a("Service container out of date");
                        if (this.f30193a.N().o0() >= 17443) {
                            z10 = boolValueOf == null;
                            z11 = false;
                        }
                    }
                    z10 = true;
                }
                if (!z10 && this.f30193a.z().G()) {
                    this.f30193a.b().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z11) {
                    G1 g1F2 = this.f30193a.F();
                    g1F2.h();
                    SharedPreferences.Editor editorEdit = g1F2.o().edit();
                    editorEdit.putBoolean("use_service", z10);
                    editorEdit.apply();
                }
                z11 = z10;
            }
            this.f29603e = Boolean.valueOf(z11);
        }
        return this.f29603e.booleanValue();
    }

    final Boolean J() {
        return this.f29603e;
    }

    protected final void O() {
        h();
        i();
        y4 y4VarC = C(true);
        this.f30193a.C().r();
        F(new RunnableC3177n3(this, y4VarC));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.f29601c.c();
            return;
        }
        if (this.f30193a.z().G()) {
            return;
        }
        this.f30193a.d();
        List<ResolveInfo> listQueryIntentServices = this.f30193a.f().getPackageManager().queryIntentServices(new Intent().setClassName(this.f30193a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.f30193a.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextF = this.f30193a.f();
        this.f30193a.d();
        intent.setComponent(new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f29601c.b(intent);
    }

    public final void Q() {
        h();
        i();
        this.f29601c.d();
        try {
            p331z4.a.b().c(this.f30193a.f(), this.f29601c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f29602d = null;
    }

    public final void R(zzcf zzcfVar) {
        h();
        i();
        F(new RunnableC3172m3(this, C(false), zzcfVar));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new RunnableC3167l3(this, atomicReference, C(false)));
    }

    protected final void T(zzcf zzcfVar, String str, String str2) {
        h();
        i();
        F(new RunnableC3231y3(this, str, str2, C(false), zzcfVar));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new RunnableC3226x3(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(zzcf zzcfVar, String str, String str2, boolean z10) {
        h();
        i();
        F(new RunnableC3147h3(this, str, str2, C(false), z10, zzcfVar));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        h();
        i();
        F(new RunnableC3236z3(this, atomicReference, null, str2, str3, C(false), z10));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3224x1
    protected final boolean n() {
        return false;
    }

    protected final void o(C3212v c3212v, String str) {
        C2608m.l(c3212v);
        h();
        i();
        G();
        F(new RunnableC3216v3(this, true, C(true), this.f30193a.C().v(c3212v), c3212v, str));
    }

    public final void p(zzcf zzcfVar, C3212v c3212v, String str) {
        h();
        i();
        if (this.f30193a.N().p0(12451000) == 0) {
            F(new RunnableC3196r3(this, c3212v, str, zzcfVar));
        } else {
            this.f30193a.b().w().a("Not bundling data. Service unavailable or out of date");
            this.f30193a.N().G(zzcfVar, new byte[0]);
        }
    }

    protected final void q() {
        h();
        i();
        y4 y4VarC = C(false);
        G();
        this.f30193a.C().q();
        F(new RunnableC3162k3(this, y4VarC));
    }

    @VisibleForTesting
    final void r(zzek zzekVar, p305x4.a aVar, y4 y4Var) {
        int size;
        h();
        i();
        G();
        this.f30193a.z();
        int i10 = 100;
        int i11 = 0;
        while (i11 < 1001 && i10 == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = this.f30193a.C().p(100);
            if (listP != null) {
                arrayList.addAll(listP);
                size = listP.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList.add(aVar);
            }
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                p305x4.a aVar2 = (p305x4.a) arrayList.get(i12);
                if (aVar2 instanceof C3212v) {
                    try {
                        zzekVar.b1((C3212v) aVar2, y4Var);
                    } catch (RemoteException e10) {
                        this.f30193a.b().r().b("Failed to send event to the service", e10);
                    }
                } else if (aVar2 instanceof p4) {
                    try {
                        zzekVar.L1((p4) aVar2, y4Var);
                    } catch (RemoteException e11) {
                        this.f30193a.b().r().b("Failed to send user property to the service", e11);
                    }
                } else if (aVar2 instanceof C3120d) {
                    try {
                        zzekVar.c4((C3120d) aVar2, y4Var);
                    } catch (RemoteException e12) {
                        this.f30193a.b().r().b("Failed to send conditional user property to the service", e12);
                    }
                } else {
                    this.f30193a.b().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i11++;
            i10 = size;
        }
    }

    protected final void s(C3120d c3120d) {
        C2608m.l(c3120d);
        h();
        i();
        this.f30193a.d();
        F(new RunnableC3221w3(this, true, C(true), this.f30193a.C().u(c3120d), new C3120d(c3120d), c3120d));
    }

    protected final void t(boolean z10) {
        h();
        i();
        if (z10) {
            G();
            this.f30193a.C().q();
        }
        if (A()) {
            F(new RunnableC3211u3(this, C(false)));
        }
    }

    protected final void u(Z2 z10) {
        h();
        i();
        F(new RunnableC3182o3(this, z10));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new RunnableC3187p3(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new RunnableC3206t3(this, C(true)));
    }

    @VisibleForTesting
    protected final void x(zzek zzekVar) {
        h();
        C2608m.l(zzekVar);
        this.f29602d = zzekVar;
        E();
        D();
    }

    protected final void y(p4 p4Var) {
        h();
        i();
        G();
        F(new RunnableC3157j3(this, C(true), this.f30193a.C().w(p4Var), p4Var));
    }

    public final boolean z() {
        h();
        i();
        return this.f29602d != null;
    }
}
