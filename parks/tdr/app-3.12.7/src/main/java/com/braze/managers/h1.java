package com.braze.managers;

import Xa.C2057k;
import Xa.InterfaceC2085y0;
import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c1 f24085k = new c1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3 f24086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d1 f24088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f24091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantLock f24093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC2085y0 f24094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f24095j;

    public h1(b3 serverConfigStorageProvider, com.braze.events.d internalPublisher, Context context) {
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(internalPublisher, "internalPublisher");
        C4448t.f(context, "context");
        this.f24086a = serverConfigStorageProvider;
        this.f24087b = internalPublisher;
        this.f24088c = new d1();
        this.f24089d = DateTimeUtils.nowInSeconds();
        this.f24091f = new ArrayList();
        this.f24093h = new ReentrantLock();
        this.f24095j = new AtomicInteger(0);
        if (g()) {
            c();
        }
        internalPublisher.c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: L2.B0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.h1.a(this.f5171a, (com.braze.events.internal.q) obj);
            }
        });
        internalPublisher.c(com.braze.events.internal.t.class, new IEventSubscriber() { // from class: L2.D0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.h1.a(this.f5174a, (com.braze.events.internal.t) obj);
            }
        });
    }

    public static final void a(h1 h1Var, com.braze.events.internal.q it) {
        C4448t.f(it, "it");
        if (it.f23962a instanceof com.braze.requests.x) {
            h1Var.f24095j.decrementAndGet();
            C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new b1(h1Var, null), 3, null);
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

    public final void c() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.J0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.h1.d();
            }
        }, 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(new f1(this));
        this.f24087b.b(new com.braze.events.internal.u(), com.braze.events.internal.u.class);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006e  */
    public final boolean g() {
        h1 h1Var;
        this.f24088c.f24060a = this.f24086a.M();
        d1 d1Var = this.f24088c;
        if (d1Var.f24060a) {
            d1Var.f24062c = this.f24086a.y();
            this.f24088c.f24063d = this.f24086a.A();
            this.f24088c.f24064e = this.f24086a.B();
            this.f24088c.f24065f = this.f24086a.C();
            this.f24088c.f24061b = Long.valueOf(this.f24086a.z());
        }
        Long l10 = this.f24088c.f24061b;
        if (l10 != null) {
            if (DateTimeUtils.nowInSeconds() > l10.longValue()) {
                h1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.L0
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.h1.h();
                    }
                }, 7, (Object) null);
                h1Var.f24088c = new d1();
            } else {
                h1Var = this;
            }
        } else {
            h1Var = this;
        }
        return h1Var.f24088c.f24060a;
    }

    public final void i() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.C0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.h1.j();
            }
        }, 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(null);
        this.f24088c = new d1();
        ReentrantLock reentrantLock = this.f24093h;
        reentrantLock.lock();
        try {
            this.f24091f.clear();
            this.f24092g = 0;
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void a(h1 h1Var, final com.braze.events.internal.t newConfig) {
        C4448t.f(newConfig, "newConfig");
        final d1 d1Var = h1Var.f24088c;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.E0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.h1.a(newConfig, d1Var);
            }
        }, 7, (Object) null);
        if (newConfig.f23964a.f24061b == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.F0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.h1.a(d1Var);
                }
            }, 7, (Object) null);
            newConfig.f23964a.f24061b = d1Var.f24061b;
        }
        d1 d1Var2 = newConfig.f23964a;
        if (d1Var2.f24062c == null) {
            d1Var2.f24062c = d1Var.f24062c;
        }
        h1Var.f24088c = d1Var2;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, new Ka.a() { // from class: L2.G0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.h1.a(newConfig);
            }
        }, 6, (Object) null);
        h1Var.f24086a.a(newConfig.f23964a);
        boolean z10 = d1Var.f24060a;
        if (!z10 && h1Var.f24088c.f24060a) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, new Ka.a() { // from class: L2.H0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.h1.e();
                }
            }, 6, (Object) null);
            h1Var.c();
        } else {
            if (!z10 || h1Var.f24088c.f24060a) {
                return;
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, new Ka.a() { // from class: L2.I0
                @Override // Ka.a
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

    public final void a(String tag, BrazeLogger.Priority priority, String message, Throwable th) {
        Object obj;
        C4448t.f(tag, "tag");
        C4448t.f(priority, "priority");
        C4448t.f(message, "message");
        if (!this.f24088c.f() || Ua.s.T(message, "Braze v41.0.0 .", false, 2, null)) {
            return;
        }
        String str = "";
        if (th == null) {
            obj = th;
            obj = "";
        }
        obj = th;
        for (String str2 : Ua.s.I0(priority + " " + tag + ": " + message + " " + obj, new String[]{"\n"}, false, 0, 6, null)) {
            if (str2.length() + str.length() > this.f24088c.e()) {
                a(priority + ": " + ((Object) str));
                str = str2;
            } else {
                str = ((Object) str) + "\n" + str2;
            }
        }
        if (str.length() > 0) {
            a(str);
        }
        C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new g1(this, null), 3, null);
    }

    public final void a(String str) {
        com.braze.models.o oVar = new com.braze.models.o(str);
        ReentrantLock reentrantLock = this.f24093h;
        reentrantLock.lock();
        try {
            this.f24091f.add(oVar);
            int length = this.f24092g + oVar.f24273a.length();
            this.f24092g = length;
            if (length > 1048576) {
                while (this.f24092g > 838860) {
                    this.f24092g -= ((com.braze.models.o) this.f24091f.remove(0)).f24273a.length();
                    this.f24090e++;
                }
            }
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final G a() {
        Long lB;
        if (this.f24088c.f() && this.f24088c.a() != null && this.f24088c.b() != null && (((lB = this.f24088c.b()) == null || lB.longValue() != 0) && this.f24095j.get() <= 0)) {
            Long lB2 = this.f24088c.b();
            if (lB2 != null) {
                if (DateTimeUtils.nowInSeconds() > lB2.longValue()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.K0
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.h1.b();
                        }
                    }, 7, (Object) null);
                    i();
                    return G.f62060a;
                }
            }
            if (DateTimeUtils.nowInSeconds() <= this.f24088c.d() + this.f24089d && this.f24092g <= this.f24088c.c()) {
                if (this.f24094i == null) {
                    this.f24094i = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, p144kotlin.coroutines.jvm.internal.b.c(TimeUnit.SECONDS.toMillis((this.f24088c.d() + this.f24089d) - DateTimeUtils.nowInSeconds())), null, new e1(this, null), 2, null);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                ReentrantLock reentrantLock = this.f24093h;
                reentrantLock.lock();
                try {
                    int length = 0;
                    int length2 = 0;
                    for (com.braze.models.o oVar : this.f24091f) {
                        int i10 = this.f24090e;
                        if (i10 != 0) {
                            String str = "Removed " + i10 + " logs due to buffer overflow";
                            arrayList.add(new com.braze.models.o(str));
                            this.f24090e = 0;
                            length2 += str.length();
                        }
                        int length3 = oVar.c().length() + length2;
                        if (length3 <= this.f24088c.e()) {
                            arrayList.add(oVar);
                            length2 = length3;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.f24091f.remove((com.braze.models.o) it.next());
                    }
                    Iterator it2 = this.f24091f.iterator();
                    while (it2.hasNext()) {
                        length += ((com.braze.models.o) it2.next()).c().length();
                    }
                    this.f24092g = length;
                    this.f24089d = DateTimeUtils.nowInSeconds();
                    G g10 = G.f62060a;
                    reentrantLock.unlock();
                    InterfaceC2085y0 interfaceC2085y0 = this.f24094i;
                    if (interfaceC2085y0 != null) {
                        InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
                    }
                    this.f24094i = null;
                    if (!arrayList.isEmpty()) {
                        this.f24095j.incrementAndGet();
                        this.f24087b.b(new com.braze.events.internal.v(arrayList), com.braze.events.internal.v.class);
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            return G.f62060a;
        }
        return G.f62060a;
    }
}
