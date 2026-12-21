package com.google.android.gms.common.api.internal;

import W4.AbstractC2002j;
import W4.C2003k;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC2603h;
import com.google.android.gms.common.internal.C2606k;
import com.google.android.gms.common.internal.C2609n;
import com.google.android.gms.common.internal.C2610o;
import com.google.android.gms.common.internal.C2612q;
import com.google.android.gms.common.internal.InterfaceC2613s;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2575e implements Handler.Callback {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f26454p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Status f26455q = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f26456r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static C2575e f26457s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2612q f26460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC2613s f26461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f26462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GoogleApiAvailability f26463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.common.internal.F f26464g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotOnlyInitialized
    private final Handler f26471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f26472o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f26458a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26459b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f26465h = new AtomicInteger(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f26466i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f26467j = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C2590u f26468k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f26469l = new S.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f26470m = new S.b();

    private C2575e(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.f26472o = true;
        this.f26462e = context;
        G4.h hVar = new G4.h(looper, this);
        this.f26471n = hVar;
        this.f26463f = googleApiAvailability;
        this.f26464g = new com.google.android.gms.common.internal.F(googleApiAvailability);
        if (A4.h.a(context)) {
            this.f26472o = false;
        }
        hVar.sendMessage(hVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status f(C2572b c2572b, com.google.android.gms.common.b bVar) {
        return new Status(bVar, "API: " + c2572b.b() + " is not available on this device. Connection failed with: " + String.valueOf(bVar));
    }

    @ResultIgnorabilityUnspecified
    private final I g(com.google.android.gms.common.api.b bVar) {
        Map map = this.f26467j;
        C2572b c2572bP = bVar.p();
        I i10 = (I) map.get(c2572bP);
        if (i10 == null) {
            i10 = new I(this, bVar);
            this.f26467j.put(c2572bP, i10);
        }
        if (i10.a()) {
            this.f26470m.add(c2572bP);
        }
        i10.C();
        return i10;
    }

    private final InterfaceC2613s h() {
        if (this.f26461d == null) {
            this.f26461d = com.google.android.gms.common.internal.r.a(this.f26462e);
        }
        return this.f26461d;
    }

    private final void i() {
        C2612q c2612q = this.f26460c;
        if (c2612q != null) {
            if (c2612q.h() > 0 || d()) {
                h().c(c2612q);
            }
            this.f26460c = null;
        }
    }

    private final void j(C2003k c2003k, int i10, com.google.android.gms.common.api.b bVar) {
        T tB;
        if (i10 == 0 || (tB = T.b(this, i10, bVar.p())) == null) {
            return;
        }
        AbstractC2002j abstractC2002jA = c2003k.a();
        final Handler handler = this.f26471n;
        handler.getClass();
        abstractC2002jA.c(new Executor() { // from class: com.google.android.gms.common.api.internal.C
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, tB);
    }

    @ResultIgnorabilityUnspecified
    public static C2575e t(Context context) {
        C2575e c2575e;
        synchronized (f26456r) {
            try {
                if (f26457s == null) {
                    f26457s = new C2575e(context.getApplicationContext(), AbstractC2603h.c().getLooper(), GoogleApiAvailability.m());
                }
                c2575e = f26457s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2575e;
    }

    public final void B(com.google.android.gms.common.api.b bVar, int i10, AbstractC2586p abstractC2586p, C2003k c2003k, InterfaceC2585o interfaceC2585o) {
        j(c2003k, abstractC2586p.d(), bVar);
        this.f26471n.sendMessage(this.f26471n.obtainMessage(4, new X(new m0(i10, abstractC2586p, c2003k, interfaceC2585o), this.f26466i.get(), bVar)));
    }

    final void C(C2606k c2606k, int i10, long j10, int i11) {
        this.f26471n.sendMessage(this.f26471n.obtainMessage(18, new U(c2606k, i10, j10, i11)));
    }

    public final void D(com.google.android.gms.common.b bVar, int i10) {
        if (e(bVar, i10)) {
            return;
        }
        Handler handler = this.f26471n;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, bVar));
    }

    public final void E() {
        Handler handler = this.f26471n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void F(com.google.android.gms.common.api.b bVar) {
        Handler handler = this.f26471n;
        handler.sendMessage(handler.obtainMessage(7, bVar));
    }

    public final void a(C2590u c2590u) {
        synchronized (f26456r) {
            try {
                if (this.f26468k != c2590u) {
                    this.f26468k = c2590u;
                    this.f26469l.clear();
                }
                this.f26469l.addAll(c2590u.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void b(C2590u c2590u) {
        synchronized (f26456r) {
            try {
                if (this.f26468k == c2590u) {
                    this.f26468k = null;
                    this.f26469l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean d() {
        if (this.f26459b) {
            return false;
        }
        C2610o c2610oA = C2609n.b().a();
        if (c2610oA != null && !c2610oA.Y()) {
            return false;
        }
        int iA = this.f26464g.a(this.f26462e, 203400000);
        return iA == -1 || iA == 0;
    }

    @ResultIgnorabilityUnspecified
    final boolean e(com.google.android.gms.common.b bVar, int i10) {
        return this.f26463f.w(this.f26462e, bVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x022d  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ef, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x022d, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        I i11 = null;
        switch (i10) {
            case 1:
                this.f26458a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f26471n.removeMessages(12);
                for (C2572b c2572b : this.f26467j.keySet()) {
                    Handler handler = this.f26471n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c2572b), this.f26458a);
                }
                return true;
            case 2:
                p0 p0Var = (p0) message.obj;
                for (C2572b c2572b2 : p0Var.a()) {
                    I i12 = (I) this.f26467j.get(c2572b2);
                    if (i12 == null) {
                        p0Var.b(c2572b2, new com.google.android.gms.common.b(13), null);
                        return true;
                    }
                    if (i12.O()) {
                        p0Var.b(c2572b2, com.google.android.gms.common.b.f26569e, i12.t().e());
                    } else {
                        com.google.android.gms.common.b bVarR = i12.r();
                        if (bVarR != null) {
                            p0Var.b(c2572b2, bVarR, null);
                        } else {
                            i12.I(p0Var);
                            i12.C();
                        }
                    }
                }
                return true;
            case 3:
                for (I i13 : this.f26467j.values()) {
                    i13.B();
                    i13.C();
                }
                return true;
            case 4:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 13:
                X x10 = (X) message.obj;
                I iG = (I) this.f26467j.get(x10.f26438c.p());
                if (iG == null) {
                    iG = g(x10.f26438c);
                }
                if (!iG.a() || this.f26466i.get() == x10.f26437b) {
                    iG.D(x10.f26436a);
                } else {
                    x10.f26436a.a(f26454p);
                    iG.K();
                }
                return true;
            case 5:
                int i14 = message.arg1;
                com.google.android.gms.common.b bVar = (com.google.android.gms.common.b) message.obj;
                for (I i15 : this.f26467j.values()) {
                    if (i15.p() == i14) {
                        i11 = i15;
                        if (i11 != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i14 + " while trying to fail enqueued calls.", new Exception());
                        } else if (bVar.h() == 13) {
                            i11.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f26463f.e(bVar.h()) + ": " + bVar.X()));
                        } else {
                            i11.e(f(i11.f26397h, bVar));
                        }
                        return true;
                    }
                }
                if (i11 != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i14 + " while trying to fail enqueued calls.", new Exception());
                } else if (bVar.h() == 13) {
                    i11.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f26463f.e(bVar.h()) + ": " + bVar.X()));
                } else {
                    i11.e(f(i11.f26397h, bVar));
                }
                return true;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (this.f26462e.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C2573c.c((Application) this.f26462e.getApplicationContext());
                    ComponentCallbacks2C2573c.b().a(new D(this));
                    if (!ComponentCallbacks2C2573c.b().e(true)) {
                        this.f26458a = 300000L;
                    }
                }
                return true;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                g((com.google.android.gms.common.api.b) message.obj);
                return true;
            case 9:
                if (this.f26467j.containsKey(message.obj)) {
                    ((I) this.f26467j.get(message.obj)).J();
                }
                return true;
            case 10:
                Iterator it = this.f26470m.iterator();
                while (it.hasNext()) {
                    I i16 = (I) this.f26467j.remove((C2572b) it.next());
                    if (i16 != null) {
                        i16.K();
                    }
                }
                this.f26470m.clear();
                return true;
            case 11:
                if (this.f26467j.containsKey(message.obj)) {
                    ((I) this.f26467j.get(message.obj)).L();
                }
                return true;
            case 12:
                if (this.f26467j.containsKey(message.obj)) {
                    ((I) this.f26467j.get(message.obj)).b();
                }
                return true;
            case 14:
                C2591v c2591v = (C2591v) message.obj;
                C2572b c2572bA = c2591v.a();
                if (this.f26467j.containsKey(c2572bA)) {
                    c2591v.b().c(Boolean.valueOf(((I) this.f26467j.get(c2572bA)).o(false)));
                } else {
                    c2591v.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                K k10 = (K) message.obj;
                if (this.f26467j.containsKey(k10.f26408a)) {
                    I.z((I) this.f26467j.get(k10.f26408a), k10);
                }
                return true;
            case 16:
                K k11 = (K) message.obj;
                if (this.f26467j.containsKey(k11.f26408a)) {
                    I.A((I) this.f26467j.get(k11.f26408a), k11);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                U u10 = (U) message.obj;
                if (u10.f26431c == 0) {
                    h().c(new C2612q(u10.f26430b, Arrays.asList(u10.f26429a)));
                } else {
                    C2612q c2612q = this.f26460c;
                    if (c2612q != null) {
                        List listX = c2612q.X();
                        if (c2612q.h() != u10.f26430b || (listX != null && listX.size() >= u10.f26432d)) {
                            this.f26471n.removeMessages(17);
                            i();
                        } else {
                            this.f26460c.Y(u10.f26429a);
                        }
                    }
                    if (this.f26460c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(u10.f26429a);
                        this.f26460c = new C2612q(u10.f26430b, arrayList);
                        Handler handler2 = this.f26471n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), u10.f26431c);
                    }
                }
                return true;
            case 19:
                this.f26459b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
    }

    public final int k() {
        return this.f26465h.getAndIncrement();
    }

    final I s(C2572b c2572b) {
        return (I) this.f26467j.get(c2572b);
    }

    public final AbstractC2002j v(com.google.android.gms.common.api.b bVar, AbstractC2582l abstractC2582l, r rVar, Runnable runnable) {
        C2003k c2003k = new C2003k();
        j(c2003k, abstractC2582l.e(), bVar);
        this.f26471n.sendMessage(this.f26471n.obtainMessage(8, new X(new l0(new Y(abstractC2582l, rVar, runnable), c2003k), this.f26466i.get(), bVar)));
        return c2003k.a();
    }

    public final AbstractC2002j w(com.google.android.gms.common.api.b bVar, C2578h.a aVar, int i10) {
        C2003k c2003k = new C2003k();
        j(c2003k, i10, bVar);
        this.f26471n.sendMessage(this.f26471n.obtainMessage(13, new X(new n0(aVar, c2003k), this.f26466i.get(), bVar)));
        return c2003k.a();
    }
}
