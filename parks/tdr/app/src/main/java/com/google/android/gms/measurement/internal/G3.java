package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class G3 extends AbstractC1435x1 {
    private final F3 c;
    private zzek d;
    private volatile Boolean e;
    private final AbstractC1389o f;
    private final X3 g;
    private final List h;
    private final AbstractC1389o i;

    protected G3(W1 w1) {
        super(w1);
        this.h = new ArrayList();
        this.g = new X3(w1.c());
        this.c = new F3(this);
        this.f = new C1403q3(this, w1);
        this.i = new C1412s3(this, w1);
    }

    private final y4 C(boolean z) {
        Pair pairA;
        this.a.d();
        C1371k1 c1371k1B = this.a.B();
        String str = null;
        if (z) {
            C1410s1 c1410s1B = this.a.b();
            if (c1410s1B.a.F().d != null && (pairA = c1410s1B.a.F().d.a()) != null && pairA != G1.x) {
                str = String.valueOf(pairA.second) + ":" + ((String) pairA.first);
            }
        }
        return c1371k1B.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.a.b().v().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                this.a.b().r().b("Task exception while flushing queue", e);
            }
        }
        this.h.clear();
        this.i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.g.b();
        AbstractC1389o abstractC1389o = this.f;
        this.a.z();
        abstractC1389o.d(((Long) C1366j1.K.a(null)).longValue());
    }

    private final void F(Runnable runnable) throws IllegalStateException {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.h.size();
        this.a.z();
        if (size >= 1000) {
            this.a.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.d(60000L);
        P();
    }

    private final boolean G() {
        this.a.d();
        return true;
    }

    static /* bridge */ /* synthetic */ void M(G3 g3, ComponentName componentName) {
        g3.h();
        if (g3.d != null) {
            g3.d = null;
            g3.a.b().v().b("Disconnected from device MeasurementService", componentName);
            g3.h();
            g3.P();
        }
    }

    final boolean A() {
        h();
        i();
        return !B() || this.a.N().o0() >= ((Integer) C1366j1.h0.a(null)).intValue();
    }

    final boolean B() {
        h();
        i();
        if (this.e == null) {
            h();
            i();
            G1 g1F = this.a.F();
            g1F.h();
            boolean z = false;
            Boolean boolValueOf = !g1F.o().contains("use_service") ? null : Boolean.valueOf(g1F.o().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.a.d();
                if (this.a.B().o() == 1) {
                    z = true;
                } else {
                    this.a.b().v().a("Checking service availability");
                    int iP0 = this.a.N().p0(12451000);
                    if (iP0 == 0) {
                        this.a.b().v().a("Service available");
                    } else if (iP0 == 1) {
                        this.a.b().v().a("Service missing");
                    } else if (iP0 != 2) {
                        if (iP0 == 3) {
                            this.a.b().w().a("Service disabled");
                        } else if (iP0 == 9) {
                            this.a.b().w().a("Service invalid");
                        } else if (iP0 != 18) {
                            this.a.b().w().b("Unexpected service status", Integer.valueOf(iP0));
                        } else {
                            this.a.b().w().a("Service updating");
                        }
                        z2 = false;
                    } else {
                        this.a.b().q().a("Service container out of date");
                        if (this.a.N().o0() >= 17443) {
                            z = boolValueOf == null;
                            z2 = false;
                        }
                    }
                    z = true;
                }
                if (!z && this.a.z().G()) {
                    this.a.b().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    G1 g1F2 = this.a.F();
                    g1F2.h();
                    SharedPreferences.Editor editorEdit = g1F2.o().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.e = Boolean.valueOf(z2);
        }
        return this.e.booleanValue();
    }

    final Boolean J() {
        return this.e;
    }

    protected final void O() {
        h();
        i();
        y4 y4VarC = C(true);
        this.a.C().r();
        F(new RunnableC1388n3(this, y4VarC));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.c.c();
            return;
        }
        if (this.a.z().G()) {
            return;
        }
        this.a.d();
        List<ResolveInfo> listQueryIntentServices = this.a.f().getPackageManager().queryIntentServices(new Intent().setClassName(this.a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.a.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextF = this.a.f();
        this.a.d();
        intent.setComponent(new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
        this.c.b(intent);
    }

    public final void Q() {
        h();
        i();
        this.c.d();
        try {
            A4.a.b().c(this.a.f(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final void R(zzcf zzcfVar) {
        h();
        i();
        F(new RunnableC1383m3(this, C(false), zzcfVar));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new RunnableC1378l3(this, atomicReference, C(false)));
    }

    protected final void T(zzcf zzcfVar, String str, String str2) {
        h();
        i();
        F(new RunnableC1442y3(this, str, str2, C(false), zzcfVar));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new RunnableC1437x3(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(zzcf zzcfVar, String str, String str2, boolean z) {
        h();
        i();
        F(new RunnableC1358h3(this, str, str2, C(false), z, zzcfVar));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        h();
        i();
        F(new RunnableC1447z3(this, atomicReference, null, str2, str3, C(false), z));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1435x1
    protected final boolean n() {
        return false;
    }

    protected final void o(C1423v c1423v, String str) {
        C0819m.l(c1423v);
        h();
        i();
        G();
        F(new RunnableC1427v3(this, true, C(true), this.a.C().v(c1423v), c1423v, str));
    }

    public final void p(zzcf zzcfVar, C1423v c1423v, String str) {
        h();
        i();
        if (this.a.N().p0(12451000) == 0) {
            F(new RunnableC1407r3(this, c1423v, str, zzcfVar));
        } else {
            this.a.b().w().a("Not bundling data. Service unavailable or out of date");
            this.a.N().G(zzcfVar, new byte[0]);
        }
    }

    protected final void q() {
        h();
        i();
        y4 y4VarC = C(false);
        G();
        this.a.C().q();
        F(new RunnableC1373k3(this, y4VarC));
    }

    @VisibleForTesting
    final void r(zzek zzekVar, p074y4.a aVar, y4 y4Var) {
        int size;
        h();
        i();
        G();
        this.a.z();
        int i = 100;
        int i2 = 0;
        while (i2 < 1001 && i == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = this.a.C().p(100);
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
            for (int i3 = 0; i3 < size2; i3++) {
                p074y4.a aVar2 = (p074y4.a) arrayList.get(i3);
                if (aVar2 instanceof C1423v) {
                    try {
                        zzekVar.c1((C1423v) aVar2, y4Var);
                    } catch (RemoteException e) {
                        this.a.b().r().b("Failed to send event to the service", e);
                    }
                } else if (aVar2 instanceof p4) {
                    try {
                        zzekVar.L1((p4) aVar2, y4Var);
                    } catch (RemoteException e2) {
                        this.a.b().r().b("Failed to send user property to the service", e2);
                    }
                } else if (aVar2 instanceof C1331d) {
                    try {
                        zzekVar.d4((C1331d) aVar2, y4Var);
                    } catch (RemoteException e3) {
                        this.a.b().r().b("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    this.a.b().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i = size;
        }
    }

    protected final void s(C1331d c1331d) {
        C0819m.l(c1331d);
        h();
        i();
        this.a.d();
        F(new RunnableC1432w3(this, true, C(true), this.a.C().u(c1331d), new C1331d(c1331d), c1331d));
    }

    protected final void t(boolean z) {
        h();
        i();
        if (z) {
            G();
            this.a.C().q();
        }
        if (A()) {
            F(new RunnableC1422u3(this, C(false)));
        }
    }

    protected final void u(Z2 z2) {
        h();
        i();
        F(new RunnableC1393o3(this, z2));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new RunnableC1398p3(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new RunnableC1417t3(this, C(true)));
    }

    @VisibleForTesting
    protected final void x(zzek zzekVar) {
        h();
        C0819m.l(zzekVar);
        this.d = zzekVar;
        E();
        D();
    }

    protected final void y(p4 p4Var) {
        h();
        i();
        G();
        F(new RunnableC1368j3(this, C(true), this.a.C().w(p4Var), p4Var));
    }

    public final boolean z() {
        h();
        i();
        return this.d != null;
    }
}
