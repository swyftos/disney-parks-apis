package com.google.android.gms.common.api.internal;

import X4.AbstractC0766j;
import X4.C0767k;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0814h;
import com.google.android.gms.common.internal.C0817k;
import com.google.android.gms.common.internal.C0820n;
import com.google.android.gms.common.internal.C0821o;
import com.google.android.gms.common.internal.C0823q;
import com.google.android.gms.common.internal.InterfaceC0824s;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0786e implements Handler.Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status q = new Status(4, "The user must be signed in to make this API call.");
    private static final Object r = new Object();
    private static C0786e s;
    private C0823q c;
    private InterfaceC0824s d;
    private final Context e;
    private final GoogleApiAvailability f;
    private final com.google.android.gms.common.internal.F g;

    @NotOnlyInitialized
    private final Handler n;
    private volatile boolean o;
    private long a = 10000;
    private boolean b = false;
    private final AtomicInteger h = new AtomicInteger(1);
    private final AtomicInteger i = new AtomicInteger(0);
    private final Map j = new ConcurrentHashMap(5, 0.75f, 1);
    private C0801u k = null;
    private final Set l = new S.b();
    private final Set m = new S.b();

    private C0786e(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.o = true;
        this.e = context;
        H4.h hVar = new H4.h(looper, this);
        this.n = hVar;
        this.f = googleApiAvailability;
        this.g = new com.google.android.gms.common.internal.F(googleApiAvailability);
        if (B4.i.a(context)) {
            this.o = false;
        }
        hVar.sendMessage(hVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status f(C0783b c0783b, com.google.android.gms.common.b bVar) {
        return new Status(bVar, "API: " + c0783b.b() + " is not available on this device. Connection failed with: " + String.valueOf(bVar));
    }

    @ResultIgnorabilityUnspecified
    private final I g(com.google.android.gms.common.api.b bVar) {
        Map map = this.j;
        C0783b c0783bP = bVar.p();
        I i = (I) map.get(c0783bP);
        if (i == null) {
            i = new I(this, bVar);
            this.j.put(c0783bP, i);
        }
        if (i.a()) {
            this.m.add(c0783bP);
        }
        i.C();
        return i;
    }

    private final InterfaceC0824s h() {
        if (this.d == null) {
            this.d = com.google.android.gms.common.internal.r.a(this.e);
        }
        return this.d;
    }

    private final void i() {
        C0823q c0823q = this.c;
        if (c0823q != null) {
            if (c0823q.h() > 0 || d()) {
                h().d(c0823q);
            }
            this.c = null;
        }
    }

    private final void j(C0767k c0767k, int i, com.google.android.gms.common.api.b bVar) {
        T tB;
        if (i == 0 || (tB = T.b(this, i, bVar.p())) == null) {
            return;
        }
        AbstractC0766j abstractC0766jA = c0767k.a();
        final Handler handler = this.n;
        handler.getClass();
        abstractC0766jA.c(new Executor() { // from class: com.google.android.gms.common.api.internal.C
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, tB);
    }

    @ResultIgnorabilityUnspecified
    public static C0786e t(Context context) {
        C0786e c0786e;
        synchronized (r) {
            try {
                if (s == null) {
                    s = new C0786e(context.getApplicationContext(), AbstractC0814h.c().getLooper(), GoogleApiAvailability.m());
                }
                c0786e = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0786e;
    }

    public final void B(com.google.android.gms.common.api.b bVar, int i, AbstractC0797p abstractC0797p, C0767k c0767k, InterfaceC0796o interfaceC0796o) {
        j(c0767k, abstractC0797p.d(), bVar);
        this.n.sendMessage(this.n.obtainMessage(4, new X(new m0(i, abstractC0797p, c0767k, interfaceC0796o), this.i.get(), bVar)));
    }

    final void C(C0817k c0817k, int i, long j, int i2) {
        this.n.sendMessage(this.n.obtainMessage(18, new U(c0817k, i, j, i2)));
    }

    public final void D(com.google.android.gms.common.b bVar, int i) {
        if (e(bVar, i)) {
            return;
        }
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(5, i, 0, bVar));
    }

    public final void E() {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void F(com.google.android.gms.common.api.b bVar) {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(7, bVar));
    }

    public final void a(C0801u c0801u) {
        synchronized (r) {
            try {
                if (this.k != c0801u) {
                    this.k = c0801u;
                    this.l.clear();
                }
                this.l.addAll(c0801u.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void b(C0801u c0801u) {
        synchronized (r) {
            try {
                if (this.k == c0801u) {
                    this.k = null;
                    this.l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean d() {
        if (this.b) {
            return false;
        }
        C0821o c0821oA = C0820n.b().a();
        if (c0821oA != null && !c0821oA.Y()) {
            return false;
        }
        int iA = this.g.a(this.e, 203400000);
        return iA == -1 || iA == 0;
    }

    @ResultIgnorabilityUnspecified
    final boolean e(com.google.android.gms.common.b bVar, int i) {
        return this.f.w(this.e, bVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x022d  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ef, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x022d, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        I i2 = null;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.n.removeMessages(12);
                for (C0783b c0783b : this.j.keySet()) {
                    Handler handler = this.n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c0783b), this.a);
                }
                return true;
            case 2:
                p0 p0Var = (p0) message.obj;
                for (C0783b c0783b2 : p0Var.a()) {
                    I i3 = (I) this.j.get(c0783b2);
                    if (i3 == null) {
                        p0Var.b(c0783b2, new com.google.android.gms.common.b(13), null);
                        return true;
                    }
                    if (i3.O()) {
                        p0Var.b(c0783b2, com.google.android.gms.common.b.e, i3.t().e());
                    } else {
                        com.google.android.gms.common.b bVarR = i3.r();
                        if (bVarR != null) {
                            p0Var.b(c0783b2, bVarR, null);
                        } else {
                            i3.I(p0Var);
                            i3.C();
                        }
                    }
                }
                return true;
            case 3:
                for (I i4 : this.j.values()) {
                    i4.B();
                    i4.C();
                }
                return true;
            case 4:
            case 8:
            case 13:
                X x = (X) message.obj;
                I iG = (I) this.j.get(x.c.p());
                if (iG == null) {
                    iG = g(x.c);
                }
                if (!iG.a() || this.i.get() == x.b) {
                    iG.D(x.a);
                } else {
                    x.a.a(p);
                    iG.K();
                }
                return true;
            case 5:
                int i9 = message.arg1;
                com.google.android.gms.common.b bVar = (com.google.android.gms.common.b) message.obj;
                for (I i10 : this.j.values()) {
                    if (i10.p() == i9) {
                        i2 = i10;
                        if (i2 != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i9 + " while trying to fail enqueued calls.", new Exception());
                        } else if (bVar.h() == 13) {
                            i2.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(bVar.h()) + ": " + bVar.X()));
                        } else {
                            i2.e(f(i2.h, bVar));
                        }
                        return true;
                    }
                }
                if (i2 != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i9 + " while trying to fail enqueued calls.", new Exception());
                } else if (bVar.h() == 13) {
                    i2.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(bVar.h()) + ": " + bVar.X()));
                } else {
                    i2.e(f(i2.h, bVar));
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C0784c.c((Application) this.e.getApplicationContext());
                    ComponentCallbacks2C0784c.b().a(new D(this));
                    if (!ComponentCallbacks2C0784c.b().e(true)) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                g((com.google.android.gms.common.api.b) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    ((I) this.j.get(message.obj)).J();
                }
                return true;
            case 10:
                Iterator it = this.m.iterator();
                while (it.hasNext()) {
                    I i11 = (I) this.j.remove((C0783b) it.next());
                    if (i11 != null) {
                        i11.K();
                    }
                }
                this.m.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    ((I) this.j.get(message.obj)).L();
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    ((I) this.j.get(message.obj)).b();
                }
                return true;
            case 14:
                C0802v c0802v = (C0802v) message.obj;
                C0783b c0783bA = c0802v.a();
                if (this.j.containsKey(c0783bA)) {
                    c0802v.b().c(Boolean.valueOf(((I) this.j.get(c0783bA)).o(false)));
                } else {
                    c0802v.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                K k = (K) message.obj;
                if (this.j.containsKey(k.a)) {
                    I.z((I) this.j.get(k.a), k);
                }
                return true;
            case 16:
                K k2 = (K) message.obj;
                if (this.j.containsKey(k2.a)) {
                    I.A((I) this.j.get(k2.a), k2);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                U u = (U) message.obj;
                if (u.c == 0) {
                    h().d(new C0823q(u.b, Arrays.asList(u.a)));
                } else {
                    C0823q c0823q = this.c;
                    if (c0823q != null) {
                        List listX = c0823q.X();
                        if (c0823q.h() != u.b || (listX != null && listX.size() >= u.d)) {
                            this.n.removeMessages(17);
                            i();
                        } else {
                            this.c.Y(u.a);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(u.a);
                        this.c = new C0823q(u.b, arrayList);
                        Handler handler2 = this.n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), u.c);
                    }
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    public final int k() {
        return this.h.getAndIncrement();
    }

    final I s(C0783b c0783b) {
        return (I) this.j.get(c0783b);
    }

    public final AbstractC0766j v(com.google.android.gms.common.api.b bVar, AbstractC0793l abstractC0793l, r rVar, Runnable runnable) {
        C0767k c0767k = new C0767k();
        j(c0767k, abstractC0793l.e(), bVar);
        this.n.sendMessage(this.n.obtainMessage(8, new X(new l0(new Y(abstractC0793l, rVar, runnable), c0767k), this.i.get(), bVar)));
        return c0767k.a();
    }

    public final AbstractC0766j w(com.google.android.gms.common.api.b bVar, C0789h.a aVar, int i) {
        C0767k c0767k = new C0767k();
        j(c0767k, i, bVar);
        this.n.sendMessage(this.n.obtainMessage(13, new X(new n0(aVar, c0767k), this.i.get(), bVar)));
        return c0767k.a();
    }
}
