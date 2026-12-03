package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I implements com.google.android.gms.common.api.c.a, com.google.android.gms.common.api.c.b {

    @NotOnlyInitialized
    private final com.google.android.gms.common.api.a.f g;
    private final C0783b h;
    private final C0800t i;
    private final int l;
    private final zact m;
    private boolean n;
    final /* synthetic */ C0786e r;
    private final Queue f = new LinkedList();
    private final Set j = new HashSet();
    private final Map k = new HashMap();
    private final List o = new ArrayList();
    private com.google.android.gms.common.b p = null;
    private int q = 0;

    public I(C0786e c0786e, com.google.android.gms.common.api.b bVar) {
        this.r = c0786e;
        com.google.android.gms.common.api.a.f fVarT = bVar.t(c0786e.n.getLooper(), this);
        this.g = fVarT;
        this.h = bVar.p();
        this.i = new C0800t();
        this.l = bVar.s();
        if (fVarT.h()) {
            this.m = bVar.u(c0786e.e, c0786e.n);
        } else {
            this.m = null;
        }
    }

    static /* bridge */ /* synthetic */ void A(I i, K k) {
        com.google.android.gms.common.d[] dVarArrG;
        if (i.o.remove(k)) {
            i.r.n.removeMessages(15, k);
            i.r.n.removeMessages(16, k);
            com.google.android.gms.common.d dVar = k.b;
            ArrayList arrayList = new ArrayList(i.f.size());
            for (o0 o0Var : i.f) {
                if ((o0Var instanceof Q) && (dVarArrG = ((Q) o0Var).g(i)) != null && B4.b.c(dVarArrG, dVar)) {
                    arrayList.add(o0Var);
                }
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                o0 o0Var2 = (o0) arrayList.get(i2);
                i.f.remove(o0Var2);
                o0Var2.b(new UnsupportedApiCallException(dVar));
            }
        }
    }

    private final com.google.android.gms.common.d c(com.google.android.gms.common.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            com.google.android.gms.common.d[] dVarArrO = this.g.o();
            if (dVarArrO == null) {
                dVarArrO = new com.google.android.gms.common.d[0];
            }
            S.a aVar = new S.a(dVarArrO.length);
            for (com.google.android.gms.common.d dVar : dVarArrO) {
                aVar.put(dVar.h(), Long.valueOf(dVar.X()));
            }
            for (com.google.android.gms.common.d dVar2 : dVarArr) {
                Long l = (Long) aVar.get(dVar2.h());
                if (l == null || l.longValue() < dVar2.X()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    private final void d(com.google.android.gms.common.b bVar) {
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((p0) it.next()).b(this.h, bVar, C0818l.a(bVar, com.google.android.gms.common.b.e) ? this.g.e() : null);
        }
        this.j.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Status status) {
        C0819m.d(this.r.n);
        f(status, null, false);
    }

    private final void f(Status status, Exception exc, boolean z) {
        C0819m.d(this.r.n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            o0 o0Var = (o0) it.next();
            if (!z || o0Var.a == 2) {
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
        ArrayList arrayList = new ArrayList(this.f);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            o0 o0Var = (o0) arrayList.get(i);
            if (!this.g.b()) {
                return;
            }
            if (m(o0Var)) {
                this.f.remove(o0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        B();
        d(com.google.android.gms.common.b.e);
        l();
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            Y y = (Y) it.next();
            if (c(y.a.c()) != null) {
                it.remove();
            } else {
                try {
                    y.a.d(this.g, new C0767k<>());
                } catch (DeadObjectException unused) {
                    S(3);
                    this.g.c("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        g();
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(int i) {
        B();
        this.n = true;
        this.i.c(i, this.g.p());
        C0783b c0783b = this.h;
        C0786e c0786e = this.r;
        c0786e.n.sendMessageDelayed(Message.obtain(c0786e.n, 9, c0783b), 5000L);
        C0783b c0783b2 = this.h;
        C0786e c0786e2 = this.r;
        c0786e2.n.sendMessageDelayed(Message.obtain(c0786e2.n, 11, c0783b2), 120000L);
        this.r.g.c();
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            ((Y) it.next()).c.run();
        }
    }

    private final void j() {
        this.r.n.removeMessages(12, this.h);
        C0783b c0783b = this.h;
        C0786e c0786e = this.r;
        c0786e.n.sendMessageDelayed(c0786e.n.obtainMessage(12, c0783b), this.r.a);
    }

    private final void k(o0 o0Var) {
        o0Var.d(this.i, a());
        try {
            o0Var.c(this);
        } catch (DeadObjectException unused) {
            S(1);
            this.g.c("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void l() {
        if (this.n) {
            C0786e c0786e = this.r;
            c0786e.n.removeMessages(11, this.h);
            C0786e c0786e2 = this.r;
            c0786e2.n.removeMessages(9, this.h);
            this.n = false;
        }
    }

    private final boolean m(o0 o0Var) {
        if (!(o0Var instanceof Q)) {
            k(o0Var);
            return true;
        }
        Q q = (Q) o0Var;
        com.google.android.gms.common.d dVarC = c(q.g(this));
        if (dVarC == null) {
            k(o0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.g.getClass().getName() + " could not execute call because it requires feature (" + dVarC.h() + ", " + dVarC.X() + ").");
        if (!this.r.o || !q.f(this)) {
            q.b(new UnsupportedApiCallException(dVarC));
            return true;
        }
        K k = new K(this.h, dVarC, null);
        int iIndexOf = this.o.indexOf(k);
        if (iIndexOf >= 0) {
            K k2 = (K) this.o.get(iIndexOf);
            this.r.n.removeMessages(15, k2);
            C0786e c0786e = this.r;
            c0786e.n.sendMessageDelayed(Message.obtain(c0786e.n, 15, k2), 5000L);
            return false;
        }
        this.o.add(k);
        C0786e c0786e2 = this.r;
        c0786e2.n.sendMessageDelayed(Message.obtain(c0786e2.n, 15, k), 5000L);
        C0786e c0786e3 = this.r;
        c0786e3.n.sendMessageDelayed(Message.obtain(c0786e3.n, 16, k), 120000L);
        com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(2, null);
        if (n(bVar)) {
            return false;
        }
        this.r.e(bVar, this.l);
        return false;
    }

    private final boolean n(com.google.android.gms.common.b bVar) {
        synchronized (C0786e.r) {
            try {
                C0786e c0786e = this.r;
                if (c0786e.k == null || !c0786e.l.contains(this.h)) {
                    return false;
                }
                this.r.k.s(bVar, this.l);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(boolean z) {
        C0819m.d(this.r.n);
        if (!this.g.b() || !this.k.isEmpty()) {
            return false;
        }
        if (!this.i.e()) {
            this.g.c("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        j();
        return false;
    }

    static /* bridge */ /* synthetic */ void z(I i, K k) {
        if (i.o.contains(k) && !i.n) {
            if (i.g.b()) {
                i.g();
            } else {
                i.C();
            }
        }
    }

    public final void B() {
        C0819m.d(this.r.n);
        this.p = null;
    }

    public final void C() {
        C0819m.d(this.r.n);
        if (this.g.b() || this.g.d()) {
            return;
        }
        try {
            C0786e c0786e = this.r;
            int iB = c0786e.g.b(c0786e.e, this.g);
            if (iB == 0) {
                C0786e c0786e2 = this.r;
                com.google.android.gms.common.api.a.f fVar = this.g;
                M m = new M(c0786e2, fVar, this.h);
                if (fVar.h()) {
                    ((zact) C0819m.l(this.m)).u4(m);
                }
                try {
                    this.g.f(m);
                    return;
                } catch (SecurityException e) {
                    F(new com.google.android.gms.common.b(10), e);
                    return;
                }
            }
            com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.g.getClass().getName() + " is not available: " + bVar.toString());
            F(bVar, null);
        } catch (IllegalStateException e2) {
            F(new com.google.android.gms.common.b(10), e2);
        }
    }

    public final void D(o0 o0Var) {
        C0819m.d(this.r.n);
        if (this.g.b()) {
            if (m(o0Var)) {
                j();
                return;
            } else {
                this.f.add(o0Var);
                return;
            }
        }
        this.f.add(o0Var);
        com.google.android.gms.common.b bVar = this.p;
        if (bVar == null || !bVar.Z()) {
            C();
        } else {
            F(this.p, null);
        }
    }

    final void E() {
        this.q++;
    }

    public final void F(com.google.android.gms.common.b bVar, Exception exc) {
        C0819m.d(this.r.n);
        zact zactVar = this.m;
        if (zactVar != null) {
            zactVar.v4();
        }
        B();
        this.r.g.c();
        d(bVar);
        if ((this.g instanceof com.google.android.gms.common.internal.service.d) && bVar.h() != 24) {
            this.r.b = true;
            C0786e c0786e = this.r;
            c0786e.n.sendMessageDelayed(c0786e.n.obtainMessage(19), 300000L);
        }
        if (bVar.h() == 4) {
            e(C0786e.q);
            return;
        }
        if (this.f.isEmpty()) {
            this.p = bVar;
            return;
        }
        if (exc != null) {
            C0819m.d(this.r.n);
            f(null, exc, false);
            return;
        }
        if (!this.r.o) {
            e(C0786e.f(this.h, bVar));
            return;
        }
        f(C0786e.f(this.h, bVar), null, true);
        if (this.f.isEmpty() || n(bVar) || this.r.e(bVar, this.l)) {
            return;
        }
        if (bVar.h() == 18) {
            this.n = true;
        }
        if (!this.n) {
            e(C0786e.f(this.h, bVar));
            return;
        }
        C0786e c0786e2 = this.r;
        c0786e2.n.sendMessageDelayed(Message.obtain(c0786e2.n, 9, this.h), 5000L);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0785d
    public final void G(Bundle bundle) {
        if (Looper.myLooper() == this.r.n.getLooper()) {
            h();
        } else {
            this.r.n.post(new E(this));
        }
    }

    public final void H(com.google.android.gms.common.b bVar) {
        C0819m.d(this.r.n);
        com.google.android.gms.common.api.a.f fVar = this.g;
        fVar.c("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(bVar));
        F(bVar, null);
    }

    public final void I(p0 p0Var) {
        C0819m.d(this.r.n);
        this.j.add(p0Var);
    }

    public final void J() {
        C0819m.d(this.r.n);
        if (this.n) {
            C();
        }
    }

    public final void K() {
        C0819m.d(this.r.n);
        e(C0786e.p);
        this.i.d();
        for (C0789h.a aVar : (C0789h.a[]) this.k.keySet().toArray(new C0789h.a[0])) {
            D(new n0(aVar, new C0767k()));
        }
        d(new com.google.android.gms.common.b(4));
        if (this.g.b()) {
            this.g.l(new H(this));
        }
    }

    public final void L() {
        C0819m.d(this.r.n);
        if (this.n) {
            l();
            C0786e c0786e = this.r;
            e(c0786e.f.g(c0786e.e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.g.c("Timing out connection while resuming.");
        }
    }

    final boolean O() {
        return this.g.b();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0785d
    public final void S(int i) {
        if (Looper.myLooper() == this.r.n.getLooper()) {
            i(i);
        } else {
            this.r.n.post(new F(this, i));
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0792k
    public final void V(com.google.android.gms.common.b bVar) {
        F(bVar, null);
    }

    public final boolean a() {
        return this.g.h();
    }

    @ResultIgnorabilityUnspecified
    public final boolean b() {
        return o(true);
    }

    public final int p() {
        return this.l;
    }

    final int q() {
        return this.q;
    }

    public final com.google.android.gms.common.b r() {
        C0819m.d(this.r.n);
        return this.p;
    }

    public final com.google.android.gms.common.api.a.f t() {
        return this.g;
    }

    public final Map v() {
        return this.k;
    }
}
