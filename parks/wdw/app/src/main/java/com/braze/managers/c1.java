package com.braze.managers;

import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: classes13.dex */
public final class c1 {
    public static final x0 k = new x0();
    public final p1 a;
    public final com.braze.events.d b;
    public y0 c;
    public long d;
    public int e;
    public final ArrayList f;
    public int g;
    public final ReentrantLock h;
    public f2 i;
    public final AtomicInteger j;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public c1(p1 p1Var, com.braze.events.d dVar, Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(dVar, "internalPublisher");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = p1Var;
        this.b = dVar;
        this.c = new y0();
        this.d = DateTimeUtils.nowInSeconds();
        this.f = new ArrayList();
        this.h = new ReentrantLock();
        this.j = new AtomicInteger(0);
        if (g()) {
            c();
        }
        dVar.c(com.braze.events.internal.q.class, new IEventSubscriber() { // from class: lf.g1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.c1.a(this.a, (com.braze.events.internal.q) obj);
            }
        });
        dVar.c(com.braze.events.internal.t.class, new IEventSubscriber() { // from class: lf.i1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.managers.c1.a(this.a, (com.braze.events.internal.t) obj);
            }
        });
    }

    public static final void a(c1 c1Var, com.braze.events.internal.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "it");
        if (qVar.a instanceof com.braze.requests.w) {
            c1Var.j.decrementAndGet();
            kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new w0(c1Var, null), 3, (Object) null);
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
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.p1
            public final Object invoke() {
                return com.braze.managers.c1.d();
            }
        }, 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(new a1(this));
        this.b.b(new com.braze.events.internal.u(), com.braze.events.internal.u.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:10:0x006e  */
    public final boolean g() throws NoWhenBranchMatchedException {
        c1 c1Var;
        this.c.a = this.a.L();
        y0 y0Var = this.c;
        if (y0Var.a) {
            y0Var.c = this.a.y();
            this.c.d = this.a.A();
            this.c.e = this.a.B();
            this.c.f = this.a.C();
            this.c.b = Long.valueOf(this.a.z());
        }
        Long l = this.c.b;
        if (l != null) {
            if (DateTimeUtils.nowInSeconds() > l.longValue()) {
                c1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.o1
                    public final Object invoke() {
                        return com.braze.managers.c1.h();
                    }
                }, 7, (Object) null);
                c1Var.c = new y0();
            } else {
                c1Var = this;
            }
        } else {
            c1Var = this;
        }
        return c1Var.c.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.h1
            public final Object invoke() {
                return com.braze.managers.c1.j();
            }
        }, 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(null);
        this.c = new y0();
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            this.f.clear();
            this.g = 0;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(c1 c1Var, final com.braze.events.internal.t tVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(tVar, "newConfig");
        final y0 y0Var = c1Var.c;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) c1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.j1
            public final Object invoke() {
                return com.braze.managers.c1.a(tVar, y0Var);
            }
        }, 7, (Object) null);
        if (tVar.a.b == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) c1Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.k1
                public final Object invoke() {
                    return com.braze.managers.c1.a(y0Var);
                }
            }, 7, (Object) null);
            tVar.a.b = y0Var.b;
        }
        y0 y0Var2 = tVar.a;
        if (y0Var2.c == null) {
            y0Var2.c = y0Var.c;
        }
        c1Var.c = y0Var2;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) c1Var, priority, (Throwable) null, false, new Function0() { // from class: lf.l1
            public final Object invoke() {
                return com.braze.managers.c1.a(tVar);
            }
        }, 6, (Object) null);
        c1Var.a.a(tVar.a);
        boolean z = y0Var.a;
        if (!z && c1Var.c.a) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) c1Var, priority, (Throwable) null, false, new Function0() { // from class: lf.m1
                public final Object invoke() {
                    return com.braze.managers.c1.e();
                }
            }, 6, (Object) null);
            c1Var.c();
        } else {
            if (!z || c1Var.c.a) {
                return;
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) c1Var, priority, (Throwable) null, false, new Function0() { // from class: lf.n1
                public final Object invoke() {
                    return com.braze.managers.c1.f();
                }
            }, 6, (Object) null);
            c1Var.i();
        }
    }

    public static final String a(com.braze.events.internal.t tVar, y0 y0Var) {
        return "Received SdkDebuggerConfigUpdateEvent. Updating SDK Debugger config with " + tVar.a() + ".\nOld config " + y0Var;
    }

    public static final String a(y0 y0Var) {
        return "updating expiration time to " + y0Var.b();
    }

    public static final String a(com.braze.events.internal.t tVar) {
        return "Updating SDK Debugger config with " + tVar.a();
    }

    public final void a(String str, BrazeLogger.Priority priority, String str2, Throwable th2) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(str2, "message");
        if (!this.c.f() || StringsKt.contains$default(str2, "Braze v40.0.2 .", false, 2, (Object) null)) {
            return;
        }
        String str3 = ResidentOffersDataFactory.EMPTY_STRING;
        if (th2 == null) {
            obj = th2;
            obj = ResidentOffersDataFactory.EMPTY_STRING;
        }
        obj = th2;
        for (String str4 : StringsKt.split$default(priority + " " + str + ": " + str2 + " " + obj, new String[]{"\n"}, false, 0, 6, (Object) null)) {
            if (str4.length() + str3.length() > this.c.e()) {
                a(priority + ": " + ((Object) str3));
                str3 = str4;
            } else {
                str3 = ((Object) str3) + "\n" + str4;
            }
        }
        if (str3.length() > 0) {
            a(str3);
        }
        kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b1(this, null), 3, (Object) null);
    }

    public final void a(String str) {
        com.braze.models.o oVar = new com.braze.models.o(str);
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            this.f.add(oVar);
            int length = this.g + oVar.a.length();
            this.g = length;
            if (length > 1048576) {
                while (this.g > 838860) {
                    this.g -= ((com.braze.models.o) this.f.remove(0)).a.length();
                    this.e++;
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Unit a() throws NoWhenBranchMatchedException {
        Long lB;
        if (this.c.f() && this.c.a() != null && this.c.b() != null && (((lB = this.c.b()) == null || lB.longValue() != 0) && this.j.get() <= 0)) {
            Long lB2 = this.c.b();
            if (lB2 != null) {
                if (DateTimeUtils.nowInSeconds() > lB2.longValue()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: lf.q1
                        public final Object invoke() {
                            return com.braze.managers.c1.b();
                        }
                    }, 7, (Object) null);
                    i();
                    return Unit.INSTANCE;
                }
            }
            if (DateTimeUtils.nowInSeconds() <= this.c.d() + this.d && this.g <= this.c.c()) {
                if (this.i == null) {
                    this.i = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Boxing.boxLong(TimeUnit.SECONDS.toMillis((this.c.d() + this.d) - DateTimeUtils.nowInSeconds())), null, new z0(this, null), 2, null);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                ReentrantLock reentrantLock = this.h;
                reentrantLock.lock();
                try {
                    int length = 0;
                    int length2 = 0;
                    for (com.braze.models.o oVar : this.f) {
                        int i = this.e;
                        if (i != 0) {
                            String str = "Removed " + i + " logs due to buffer overflow";
                            arrayList.add(new com.braze.models.o(str));
                            this.e = 0;
                            length2 += str.length();
                        }
                        int length3 = oVar.b().length() + length2;
                        if (length3 <= this.c.e()) {
                            arrayList.add(oVar);
                            length2 = length3;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.f.remove((com.braze.models.o) it.next());
                    }
                    Iterator it2 = this.f.iterator();
                    while (it2.hasNext()) {
                        length += ((com.braze.models.o) it2.next()).b().length();
                    }
                    this.g = length;
                    this.d = DateTimeUtils.nowInSeconds();
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    f2 f2Var = this.i;
                    if (f2Var != null) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                    }
                    this.i = null;
                    if (!arrayList.isEmpty()) {
                        this.j.incrementAndGet();
                        this.b.b(new com.braze.events.internal.v(arrayList), com.braze.events.internal.v.class);
                    }
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
