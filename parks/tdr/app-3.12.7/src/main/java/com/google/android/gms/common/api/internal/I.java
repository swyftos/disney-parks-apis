package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I implements com.google.android.gms.common.api.c.a, com.google.android.gms.common.api.c.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotOnlyInitialized
    private final com.google.android.gms.common.api.a.f f26396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2572b f26397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C2589t f26398i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f26401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final zact f26402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26403n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ C2575e f26407r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Queue f26395f = new LinkedList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f26399j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f26400k = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f26404o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.gms.common.b f26405p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f26406q = 0;

    public I(C2575e c2575e, com.google.android.gms.common.api.b bVar) {
        this.f26407r = c2575e;
        com.google.android.gms.common.api.a.f fVarT = bVar.t(c2575e.f26471n.getLooper(), this);
        this.f26396g = fVarT;
        this.f26397h = bVar.p();
        this.f26398i = new C2589t();
        this.f26401l = bVar.s();
        if (fVarT.h()) {
            this.f26402m = bVar.u(c2575e.f26462e, c2575e.f26471n);
        } else {
            this.f26402m = null;
        }
    }

    static /* bridge */ /* synthetic */ void A(I i10, K k10) {
        com.google.android.gms.common.d[] dVarArrG;
        if (i10.f26404o.remove(k10)) {
            i10.f26407r.f26471n.removeMessages(15, k10);
            i10.f26407r.f26471n.removeMessages(16, k10);
            com.google.android.gms.common.d dVar = k10.f26409b;
            ArrayList arrayList = new ArrayList(i10.f26395f.size());
            for (o0 o0Var : i10.f26395f) {
                if ((o0Var instanceof Q) && (dVarArrG = ((Q) o0Var).g(i10)) != null && A4.b.c(dVarArrG, dVar)) {
                    arrayList.add(o0Var);
                }
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                o0 o0Var2 = (o0) arrayList.get(i11);
                i10.f26395f.remove(o0Var2);
                o0Var2.b(new UnsupportedApiCallException(dVar));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.google.android.gms.common.d c(com.google.android.gms.common.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            com.google.android.gms.common.d[] dVarArrO = this.f26396g.o();
            if (dVarArrO == null) {
                dVarArrO = new com.google.android.gms.common.d[0];
            }
            S.a aVar = new S.a(dVarArrO.length);
            for (com.google.android.gms.common.d dVar : dVarArrO) {
                aVar.put(dVar.h(), Long.valueOf(dVar.X()));
            }
            for (com.google.android.gms.common.d dVar2 : dVarArr) {
                Long l10 = (Long) aVar.get(dVar2.h());
                if (l10 == null || l10.longValue() < dVar2.X()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    private final void d(com.google.android.gms.common.b bVar) {
        Iterator it = this.f26399j.iterator();
        while (it.hasNext()) {
            ((p0) it.next()).b(this.f26397h, bVar, C2607l.a(bVar, com.google.android.gms.common.b.f26569e) ? this.f26396g.e() : null);
        }
        this.f26399j.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Status status) {
        C2608m.d(this.f26407r.f26471n);
        f(status, null, false);
    }

    private final void f(Status status, Exception exc, boolean z10) {
        C2608m.d(this.f26407r.f26471n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f26395f.iterator();
        while (it.hasNext()) {
            o0 o0Var = (o0) it.next();
            if (!z10 || o0Var.f26514a == 2) {
                if (status != null) {
                    o0Var.a(status);
                } else {
                    o0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void g() {
        ArrayList arrayList = new ArrayList(this.f26395f);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            o0 o0Var = (o0) arrayList.get(i10);
            if (!this.f26396g.b()) {
                return;
            }
            if (m(o0Var)) {
                this.f26395f.remove(o0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        B();
        d(com.google.android.gms.common.b.f26569e);
        l();
        Iterator it = this.f26400k.values().iterator();
        while (it.hasNext()) {
            Y y10 = (Y) it.next();
            if (c(y10.f26439a.c()) != null) {
                it.remove();
            } else {
                try {
                    y10.f26439a.d(this.f26396g, new C2003k<>());
                } catch (DeadObjectException unused) {
                    S(3);
                    this.f26396g.c("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        g();
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(int i10) {
        B();
        this.f26403n = true;
        this.f26398i.c(i10, this.f26396g.p());
        C2572b c2572b = this.f26397h;
        C2575e c2575e = this.f26407r;
        c2575e.f26471n.sendMessageDelayed(Message.obtain(c2575e.f26471n, 9, c2572b), 5000L);
        C2572b c2572b2 = this.f26397h;
        C2575e c2575e2 = this.f26407r;
        c2575e2.f26471n.sendMessageDelayed(Message.obtain(c2575e2.f26471n, 11, c2572b2), 120000L);
        this.f26407r.f26464g.c();
        Iterator it = this.f26400k.values().iterator();
        while (it.hasNext()) {
            ((Y) it.next()).f26441c.run();
        }
    }

    private final void j() {
        this.f26407r.f26471n.removeMessages(12, this.f26397h);
        C2572b c2572b = this.f26397h;
        C2575e c2575e = this.f26407r;
        c2575e.f26471n.sendMessageDelayed(c2575e.f26471n.obtainMessage(12, c2572b), this.f26407r.f26458a);
    }

    private final void k(o0 o0Var) {
        o0Var.d(this.f26398i, a());
        try {
            o0Var.c(this);
        } catch (DeadObjectException unused) {
            S(1);
            this.f26396g.c("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void l() {
        if (this.f26403n) {
            C2575e c2575e = this.f26407r;
            c2575e.f26471n.removeMessages(11, this.f26397h);
            C2575e c2575e2 = this.f26407r;
            c2575e2.f26471n.removeMessages(9, this.f26397h);
            this.f26403n = false;
        }
    }

    private final boolean m(o0 o0Var) {
        if (!(o0Var instanceof Q)) {
            k(o0Var);
            return true;
        }
        Q q10 = (Q) o0Var;
        com.google.android.gms.common.d dVarC = c(q10.g(this));
        if (dVarC == null) {
            k(o0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f26396g.getClass().getName() + " could not execute call because it requires feature (" + dVarC.h() + ", " + dVarC.X() + ").");
        if (!this.f26407r.f26472o || !q10.f(this)) {
            q10.b(new UnsupportedApiCallException(dVarC));
            return true;
        }
        K k10 = new K(this.f26397h, dVarC, null);
        int iIndexOf = this.f26404o.indexOf(k10);
        if (iIndexOf >= 0) {
            K k11 = (K) this.f26404o.get(iIndexOf);
            this.f26407r.f26471n.removeMessages(15, k11);
            C2575e c2575e = this.f26407r;
            c2575e.f26471n.sendMessageDelayed(Message.obtain(c2575e.f26471n, 15, k11), 5000L);
            return false;
        }
        this.f26404o.add(k10);
        C2575e c2575e2 = this.f26407r;
        c2575e2.f26471n.sendMessageDelayed(Message.obtain(c2575e2.f26471n, 15, k10), 5000L);
        C2575e c2575e3 = this.f26407r;
        c2575e3.f26471n.sendMessageDelayed(Message.obtain(c2575e3.f26471n, 16, k10), 120000L);
        com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(2, null);
        if (n(bVar)) {
            return false;
        }
        this.f26407r.e(bVar, this.f26401l);
        return false;
    }

    private final boolean n(com.google.android.gms.common.b bVar) {
        synchronized (C2575e.f26456r) {
            try {
                C2575e c2575e = this.f26407r;
                if (c2575e.f26468k == null || !c2575e.f26469l.contains(this.f26397h)) {
                    return false;
                }
                this.f26407r.f26468k.s(bVar, this.f26401l);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(boolean z10) {
        C2608m.d(this.f26407r.f26471n);
        if (!this.f26396g.b() || !this.f26400k.isEmpty()) {
            return false;
        }
        if (!this.f26398i.e()) {
            this.f26396g.c("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        j();
        return false;
    }

    static /* bridge */ /* synthetic */ void z(I i10, K k10) {
        if (i10.f26404o.contains(k10) && !i10.f26403n) {
            if (i10.f26396g.b()) {
                i10.g();
            } else {
                i10.C();
            }
        }
    }

    public final void B() {
        C2608m.d(this.f26407r.f26471n);
        this.f26405p = null;
    }

    public final void C() {
        C2608m.d(this.f26407r.f26471n);
        if (this.f26396g.b() || this.f26396g.d()) {
            return;
        }
        try {
            C2575e c2575e = this.f26407r;
            int iB = c2575e.f26464g.b(c2575e.f26462e, this.f26396g);
            if (iB == 0) {
                C2575e c2575e2 = this.f26407r;
                com.google.android.gms.common.api.a.f fVar = this.f26396g;
                M m10 = new M(c2575e2, fVar, this.f26397h);
                if (fVar.h()) {
                    ((zact) C2608m.l(this.f26402m)).u4(m10);
                }
                try {
                    this.f26396g.f(m10);
                    return;
                } catch (SecurityException e10) {
                    F(new com.google.android.gms.common.b(10), e10);
                    return;
                }
            }
            com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f26396g.getClass().getName() + " is not available: " + bVar.toString());
            F(bVar, null);
        } catch (IllegalStateException e11) {
            F(new com.google.android.gms.common.b(10), e11);
        }
    }

    public final void D(o0 o0Var) {
        C2608m.d(this.f26407r.f26471n);
        if (this.f26396g.b()) {
            if (m(o0Var)) {
                j();
                return;
            } else {
                this.f26395f.add(o0Var);
                return;
            }
        }
        this.f26395f.add(o0Var);
        com.google.android.gms.common.b bVar = this.f26405p;
        if (bVar == null || !bVar.Z()) {
            C();
        } else {
            F(this.f26405p, null);
        }
    }

    final void E() {
        this.f26406q++;
    }

    public final void F(com.google.android.gms.common.b bVar, Exception exc) {
        C2608m.d(this.f26407r.f26471n);
        zact zactVar = this.f26402m;
        if (zactVar != null) {
            zactVar.v4();
        }
        B();
        this.f26407r.f26464g.c();
        d(bVar);
        if ((this.f26396g instanceof com.google.android.gms.common.internal.service.d) && bVar.h() != 24) {
            this.f26407r.f26459b = true;
            C2575e c2575e = this.f26407r;
            c2575e.f26471n.sendMessageDelayed(c2575e.f26471n.obtainMessage(19), 300000L);
        }
        if (bVar.h() == 4) {
            e(C2575e.f26455q);
            return;
        }
        if (this.f26395f.isEmpty()) {
            this.f26405p = bVar;
            return;
        }
        if (exc != null) {
            C2608m.d(this.f26407r.f26471n);
            f(null, exc, false);
            return;
        }
        if (!this.f26407r.f26472o) {
            e(C2575e.f(this.f26397h, bVar));
            return;
        }
        f(C2575e.f(this.f26397h, bVar), null, true);
        if (this.f26395f.isEmpty() || n(bVar) || this.f26407r.e(bVar, this.f26401l)) {
            return;
        }
        if (bVar.h() == 18) {
            this.f26403n = true;
        }
        if (!this.f26403n) {
            e(C2575e.f(this.f26397h, bVar));
            return;
        }
        C2575e c2575e2 = this.f26407r;
        c2575e2.f26471n.sendMessageDelayed(Message.obtain(c2575e2.f26471n, 9, this.f26397h), 5000L);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2574d
    public final void G(Bundle bundle) {
        if (Looper.myLooper() == this.f26407r.f26471n.getLooper()) {
            h();
        } else {
            this.f26407r.f26471n.post(new E(this));
        }
    }

    public final void H(com.google.android.gms.common.b bVar) {
        C2608m.d(this.f26407r.f26471n);
        com.google.android.gms.common.api.a.f fVar = this.f26396g;
        fVar.c("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(bVar));
        F(bVar, null);
    }

    public final void I(p0 p0Var) {
        C2608m.d(this.f26407r.f26471n);
        this.f26399j.add(p0Var);
    }

    public final void J() {
        C2608m.d(this.f26407r.f26471n);
        if (this.f26403n) {
            C();
        }
    }

    public final void K() {
        C2608m.d(this.f26407r.f26471n);
        e(C2575e.f26454p);
        this.f26398i.d();
        for (C2578h.a aVar : (C2578h.a[]) this.f26400k.keySet().toArray(new C2578h.a[0])) {
            D(new n0(aVar, new C2003k()));
        }
        d(new com.google.android.gms.common.b(4));
        if (this.f26396g.b()) {
            this.f26396g.l(new H(this));
        }
    }

    public final void L() {
        C2608m.d(this.f26407r.f26471n);
        if (this.f26403n) {
            l();
            C2575e c2575e = this.f26407r;
            e(c2575e.f26463f.g(c2575e.f26462e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f26396g.c("Timing out connection while resuming.");
        }
    }

    final boolean O() {
        return this.f26396g.b();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2574d
    public final void S(int i10) {
        if (Looper.myLooper() == this.f26407r.f26471n.getLooper()) {
            i(i10);
        } else {
            this.f26407r.f26471n.post(new F(this, i10));
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2581k
    public final void V(com.google.android.gms.common.b bVar) {
        F(bVar, null);
    }

    public final boolean a() {
        return this.f26396g.h();
    }

    @ResultIgnorabilityUnspecified
    public final boolean b() {
        return o(true);
    }

    public final int p() {
        return this.f26401l;
    }

    final int q() {
        return this.f26406q;
    }

    public final com.google.android.gms.common.b r() {
        C2608m.d(this.f26407r.f26471n);
        return this.f26405p;
    }

    public final com.google.android.gms.common.api.a.f t() {
        return this.f26396g;
    }

    public final Map v() {
        return this.f26400k;
    }
}
