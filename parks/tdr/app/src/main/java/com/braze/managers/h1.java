package com.braze.managers;

import Xa.L;
import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c1 f14607k = new c1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3 f14608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f14609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d1 f14610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f14613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantLock f14615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Xa.w0 f14616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f14617j;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public h1(b3 b3Var, com.braze.events.d dVar, Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(dVar, "internalPublisher");
        kotlin.jvm.internal.t.f(context, "context");
        this.f14608a = b3Var;
        this.f14609b = dVar;
        this.f14610c = new d1();
        this.f14611d = DateTimeUtils.nowInSeconds();
        this.f14613f = new ArrayList();
        this.f14615h = new ReentrantLock();
        this.f14617j = new AtomicInteger(0);
        if (g()) {
            c();
        }
        dVar.c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: M2.B0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.h1.a(this.f2848a, (com.braze.events.internal.q) obj);
            }
        });
        dVar.c(com.braze.events.internal.t.class, new IEventSubscriber() { // from class: M2.D0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.h1.a(this.f2851a, (com.braze.events.internal.t) obj);
            }
        });
    }

    public static final void a(h1 h1Var, com.braze.events.internal.q qVar) {
        kotlin.jvm.internal.t.f(qVar, "it");
        if (qVar.f14484a instanceof com.braze.requests.x) {
            h1Var.f14617j.decrementAndGet();
            Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new b1(h1Var, null), 3, (Object) null);
        }
    }

    public static final String b() {
        return "Shutting down SDK Debugger due to being past expiration time";
    }

    public static final String d() {
        return "Initializing SDK Debugger";
    }

    public static final String e() {
        return "SDK Debugger transitioned from disabled to enabled. Initializing SDK Debugger.";
    }

    public static final String f() {
        return "SDK Debugger transitioned from enabled to disabled. Shutting down SDK Debugger.";
    }

    public static final String h() {
        return "Debugging session has expired. Disabling SDK Debugger.";
    }

    public static final String j() {
        return "Shutting down SDK Debugger";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.J0
            public final Object invoke() {
                return com.braze.managers.h1.d();
            }
        }, 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(new f1(this));
        this.f14609b.b(new com.braze.events.internal.u(), com.braze.events.internal.u.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:10:0x006e  */
    public final boolean g() throws NoWhenBranchMatchedException {
        h1 h1Var;
        this.f14610c.f14582a = this.f14608a.M();
        d1 d1Var = this.f14610c;
        if (d1Var.f14582a) {
            d1Var.f14584c = this.f14608a.y();
            this.f14610c.f14585d = this.f14608a.A();
            this.f14610c.f14586e = this.f14608a.B();
            this.f14610c.f14587f = this.f14608a.C();
            this.f14610c.f14583b = Long.valueOf(this.f14608a.z());
        }
        Long l5 = this.f14610c.f14583b;
        if (l5 != null) {
            if (DateTimeUtils.nowInSeconds() > l5.longValue()) {
                h1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.L0
                    public final Object invoke() {
                        return com.braze.managers.h1.h();
                    }
                }, 7, (Object) null);
                h1Var.f14610c = new d1();
            } else {
                h1Var = this;
            }
        } else {
            h1Var = this;
        }
        return h1Var.f14610c.f14582a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.C0
            public final Object invoke() {
                return com.braze.managers.h1.j();
            }
        }, 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(null);
        this.f14610c = new d1();
        ReentrantLock reentrantLock = this.f14615h;
        reentrantLock.lock();
        try {
            this.f14613f.clear();
            this.f14614g = 0;
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(h1 h1Var, final com.braze.events.internal.t tVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(tVar, "newConfig");
        final d1 d1Var = h1Var.f14610c;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.E0
            public final Object invoke() {
                return com.braze.managers.h1.a(tVar, d1Var);
            }
        }, 7, (Object) null);
        if (tVar.f14486a.f14583b == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.F0
                public final Object invoke() {
                    return com.braze.managers.h1.a(d1Var);
                }
            }, 7, (Object) null);
            tVar.f14486a.f14583b = d1Var.f14583b;
        }
        d1 d1Var2 = tVar.f14486a;
        if (d1Var2.f14584c == null) {
            d1Var2.f14584c = d1Var.f14584c;
        }
        h1Var.f14610c = d1Var2;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, new Ka.a() { // from class: M2.G0
            public final Object invoke() {
                return com.braze.managers.h1.a(tVar);
            }
        }, 6, (Object) null);
        h1Var.f14608a.a(tVar.f14486a);
        boolean z4 = d1Var.f14582a;
        if (!z4 && h1Var.f14610c.f14582a) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, new Ka.a() { // from class: M2.H0
                public final Object invoke() {
                    return com.braze.managers.h1.e();
                }
            }, 6, (Object) null);
            h1Var.c();
        } else {
            if (!z4 || h1Var.f14610c.f14582a) {
                return;
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, new Ka.a() { // from class: M2.I0
                public final Object invoke() {
                    return com.braze.managers.h1.f();
                }
            }, 6, (Object) null);
            h1Var.i();
        }
    }

    public static final String a(com.braze.events.internal.t tVar, d1 d1Var) {
        return "Received SdkDebuggerConfigUpdateEvent. Updating SDK Debugger config with " + tVar.a() + ".\nOld config " + d1Var;
    }

    public static final String a(d1 d1Var) {
        return "updating expiration time to " + d1Var.b();
    }

    public static final String a(com.braze.events.internal.t tVar) {
        return "Updating SDK Debugger config with " + tVar.a();
    }

    public final void a(String str, BrazeLogger.Priority priority, String str2, Throwable th) {
        Object obj;
        kotlin.jvm.internal.t.f(str, "tag");
        kotlin.jvm.internal.t.f(priority, "priority");
        kotlin.jvm.internal.t.f(str2, "message");
        if (!this.f14610c.f() || Ua.s.T(str2, "Braze v41.0.0 .", false, 2, (Object) null)) {
            return;
        }
        String str3 = "";
        if (th == null) {
            obj = th;
            obj = "";
        }
        obj = th;
        for (String str4 : Ua.s.I0(priority + " " + str + ": " + str2 + " " + obj, new String[]{"\n"}, false, 0, 6, (Object) null)) {
            if (str4.length() + str3.length() > this.f14610c.e()) {
                a(priority + ": " + ((Object) str3));
                str3 = str4;
            } else {
                str3 = ((Object) str3) + "\n" + str4;
            }
        }
        if (str3.length() > 0) {
            a(str3);
        }
        Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new g1(this, null), 3, (Object) null);
    }

    public final void a(String str) {
        com.braze.models.o oVar = new com.braze.models.o(str);
        ReentrantLock reentrantLock = this.f14615h;
        reentrantLock.lock();
        try {
            this.f14613f.add(oVar);
            int length = this.f14614g + oVar.f14795a.length();
            this.f14614g = length;
            if (length > 1048576) {
                while (this.f14614g > 838860) {
                    this.f14614g -= ((com.braze.models.o) this.f14613f.remove(0)).f14795a.length();
                    this.f14612e++;
                }
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final G a() throws NoWhenBranchMatchedException {
        Long lB;
        if (this.f14610c.f() && this.f14610c.a() != null && this.f14610c.b() != null && (((lB = this.f14610c.b()) == null || lB.longValue() != 0) && this.f14617j.get() <= 0)) {
            Long lB2 = this.f14610c.b();
            if (lB2 != null) {
                if (DateTimeUtils.nowInSeconds() > lB2.longValue()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.K0
                        public final Object invoke() {
                            return com.braze.managers.h1.b();
                        }
                    }, 7, (Object) null);
                    i();
                    return G.a;
                }
            }
            if (DateTimeUtils.nowInSeconds() <= this.f14610c.d() + this.f14611d && this.f14614g <= this.f14610c.c()) {
                if (this.f14616i == null) {
                    this.f14616i = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, kotlin.coroutines.jvm.internal.b.c(TimeUnit.SECONDS.toMillis((this.f14610c.d() + this.f14611d) - DateTimeUtils.nowInSeconds())), null, new e1(this, null), 2, null);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                ReentrantLock reentrantLock = this.f14615h;
                reentrantLock.lock();
                try {
                    int length = 0;
                    int length2 = 0;
                    for (com.braze.models.o oVar : this.f14613f) {
                        int i5 = this.f14612e;
                        if (i5 != 0) {
                            String str = "Removed " + i5 + " logs due to buffer overflow";
                            arrayList.add(new com.braze.models.o(str));
                            this.f14612e = 0;
                            length2 += str.length();
                        }
                        int length3 = oVar.c().length() + length2;
                        if (length3 <= this.f14610c.e()) {
                            arrayList.add(oVar);
                            length2 = length3;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.f14613f.remove((com.braze.models.o) it.next());
                    }
                    Iterator it2 = this.f14613f.iterator();
                    while (it2.hasNext()) {
                        length += ((com.braze.models.o) it2.next()).c().length();
                    }
                    this.f14614g = length;
                    this.f14611d = DateTimeUtils.nowInSeconds();
                    G g5 = G.a;
                    reentrantLock.unlock();
                    Xa.w0 w0Var = this.f14616i;
                    if (w0Var != null) {
                        Xa.w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
                    }
                    this.f14616i = null;
                    if (!arrayList.isEmpty()) {
                        this.f14617j.incrementAndGet();
                        this.f14609b.b(new com.braze.events.internal.v(arrayList), com.braze.events.internal.v.class);
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            return G.a;
        }
        return G.a;
    }
}
