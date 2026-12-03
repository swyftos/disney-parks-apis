package com.braze.events;

import Ca.i;
import Xa.L;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.internal.g;
import com.braze.events.internal.q;
import com.braze.events.internal.r;
import com.braze.events.internal.u;
import com.braze.events.internal.v;
import com.braze.requests.o;
import com.braze.storage.t0;
import com.braze.storage.v2;
import com.braze.support.BrazeLogger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f14434j = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v2 f14435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f14436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f14437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f14438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f14439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantLock f14440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantLock f14441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantLock f14442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14443i;

    public d(v2 v2Var, t0 t0Var, boolean z4) {
        t.f(v2Var, "sdkEnablementProvider");
        t.f(t0Var, "delayedInitializationProvider");
        this.f14435a = v2Var;
        this.f14436b = t0Var;
        this.f14437c = new ConcurrentHashMap();
        this.f14438d = new ConcurrentHashMap();
        this.f14439e = new ConcurrentHashMap();
        this.f14440f = new ReentrantLock();
        this.f14441g = new ReentrantLock();
        this.f14442h = new ReentrantLock();
        this.f14443i = !z4;
    }

    public static final String b() {
        return "Now allowing events to send";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.i0
            public final Object invoke() {
                return com.braze.events.d.b();
            }
        }, 7, (Object) null);
        this.f14443i = true;
        ReentrantLock reentrantLock = this.f14442h;
        reentrantLock.lock();
        try {
            for (Class cls : this.f14439e.keySet()) {
                t.c(cls);
                a(cls);
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c(Class cls, IEventSubscriber iEventSubscriber) {
        t.f(cls, "eventClass");
        t.f(iEventSubscriber, "subscriber");
        ReentrantLock reentrantLock = this.f14441g;
        reentrantLock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = this.f14438d;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(cls);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(cls, copyOnWriteArraySet);
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet = copyOnWriteArraySet2;
                }
            }
            boolean zAdd = copyOnWriteArraySet.add(iEventSubscriber);
            a(cls);
            return zAdd;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(Class cls, IEventSubscriber iEventSubscriber) {
        t.f(cls, "eventClass");
        t.f(iEventSubscriber, "subscriber");
        ReentrantLock reentrantLock = this.f14440f;
        reentrantLock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = this.f14437c;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(cls);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(cls, copyOnWriteArraySet);
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet = copyOnWriteArraySet2;
                }
            }
            copyOnWriteArraySet.add(iEventSubscriber);
            a(cls);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean b(Class cls, IEventSubscriber iEventSubscriber) {
        t.f(cls, "eventClass");
        t.f(iEventSubscriber, "subscriber");
        ReentrantLock reentrantLock = this.f14441g;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f14438d.get(cls);
            if (copyOnWriteArraySet != null) {
                return copyOnWriteArraySet.remove(iEventSubscriber);
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final Object obj, final Class cls) throws NoWhenBranchMatchedException {
        o oVar;
        t.f(cls, "eventClass");
        boolean z4 = true;
        if (!(obj instanceof u) && !(obj instanceof v) && ((!(obj instanceof com.braze.events.internal.dispatchmanager.c) || (oVar = ((com.braze.events.internal.dispatchmanager.c) obj).f14461d) == null || !((com.braze.requests.b) oVar).e().f15079d) && ((!(obj instanceof r) || !((r) obj).f14485a.e().f15079d) && ((!(obj instanceof q) || !((q) obj).f14484a.e().f15079d) && (!(obj instanceof g) || !((com.braze.requests.b) ((g) obj).f14466a).e().f15079d))))) {
            z4 = false;
        }
        boolean z5 = z4;
        if (this.f14435a.a() || this.f14436b.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z5, new Ka.a() { // from class: I2.f0
                public final Object invoke() {
                    return com.braze.events.d.a(this.f1333a, cls, obj);
                }
            }, 3, (Object) null);
            return;
        }
        if (obj == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z5, new Ka.a() { // from class: I2.a0
                public final Object invoke() {
                    return com.braze.events.d.d(cls);
                }
            }, 3, (Object) null);
            return;
        }
        if (!this.f14443i) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z5, new Ka.a() { // from class: I2.b0
                public final Object invoke() {
                    return com.braze.events.d.a(cls, obj);
                }
            }, 3, (Object) null);
            a(obj, cls);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z5, new Ka.a() { // from class: I2.c0
            public final Object invoke() {
                return com.braze.events.d.b(cls, obj);
            }
        }, 3, (Object) null);
        b bVar = f14434j;
        HashSet hashSetA = b.a(this.f14437c, cls, this.f14440f);
        Iterator it = bVar.a(cls, hashSetA).iterator();
        while (it.hasNext()) {
            Xa.g.d(BrazeCoroutineScope.INSTANCE, (i) null, (L) null, new c((IEventSubscriber) it.next(), obj, null), 3, (Object) null);
        }
        b bVar2 = f14434j;
        HashSet hashSetA2 = b.a(this.f14438d, cls, this.f14441g);
        Iterator it2 = bVar2.a(cls, hashSetA2).iterator();
        while (it2.hasNext()) {
            ((IEventSubscriber) it2.next()).trigger(obj);
        }
        if (hashSetA2.isEmpty() && hashSetA.isEmpty()) {
            if (t.a(cls, NoMatchingTriggerEvent.class)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, z5, new Ka.a() { // from class: I2.d0
                    public final Object invoke() {
                        return com.braze.events.d.a(cls, this);
                    }
                }, 2, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, z5, new Ka.a() { // from class: I2.e0
                    public final Object invoke() {
                        return com.braze.events.d.b(cls, this);
                    }
                }, 2, (Object) null);
                a(obj, cls);
            }
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f14440f;
        reentrantLock.lock();
        try {
            this.f14437c.clear();
            G g5 = G.a;
            reentrantLock.unlock();
            ReentrantLock reentrantLock2 = this.f14441g;
            reentrantLock2.lock();
            try {
                this.f14438d.clear();
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String d(Class cls) {
        return "Not publishing null message to event class " + cls.getName();
    }

    public final boolean a(Class cls, IEventSubscriber iEventSubscriber) {
        t.f(cls, "eventClass");
        t.f(iEventSubscriber, "subscriber");
        ReentrantLock reentrantLock = this.f14440f;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f14437c.get(cls);
            if (copyOnWriteArraySet != null) {
                return copyOnWriteArraySet.remove(iEventSubscriber);
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String c(Class cls) {
        return "Publishing cached event for class: " + cls;
    }

    public static final String a(d dVar, Class cls, Object obj) {
        return "SDK delayed initialization mode: " + dVar.f14436b.c() + " and GDPR disabled mode: " + dVar.f14435a.a() + ". Not publishing event class: " + cls.getName() + " and message: " + obj;
    }

    public static final String a(Class cls, Object obj) {
        return "Not publishing event class: " + cls.getName() + " and message: " + obj + " because events are not allowed to send yet. Adding to replay cache.";
    }

    public static final String a(Class cls, d dVar) {
        return "Event was published, but no subscribers were found. But not saving event for publishing later. Event class: " + cls + " " + dVar;
    }

    public final void a(Object obj, Class cls) {
        List list;
        ReentrantLock reentrantLock = this.f14442h;
        reentrantLock.lock();
        if (obj == null) {
            reentrantLock.unlock();
            return;
        }
        try {
            if (this.f14439e.containsKey(cls) && (list = (List) this.f14439e.get(cls)) != null) {
                list.add(obj);
            } else {
                this.f14439e.put(cls, kotlin.collections.q.q(new Object[]{obj}));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final Class cls) throws NoWhenBranchMatchedException {
        if (!this.f14443i) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: I2.g0
                public final Object invoke() {
                    return com.braze.events.d.b(cls);
                }
            }, 7, (Object) null);
            return;
        }
        ReentrantLock reentrantLock = this.f14442h;
        reentrantLock.lock();
        try {
            if (this.f14439e.containsKey(cls)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: I2.h0
                    public final Object invoke() {
                        return com.braze.events.d.c(cls);
                    }
                }, 6, (Object) null);
                Object objRemove = this.f14439e.remove(cls);
                t.d(objRemove, "null cannot be cast to non-null type kotlin.collections.List<T of com.braze.events.EventMessenger.attemptPublishFromCache>");
                Iterator it = ((List) objRemove).iterator();
                while (it.hasNext()) {
                    b(it.next(), cls);
                }
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String b(Class cls, Object obj) {
        return cls.getName() + " fired:\n" + obj;
    }

    public static final String b(Class cls, d dVar) {
        return "Event was published, but no subscribers were found. Saving event for later publishing to a matching subscriber. Event class: " + cls + " this " + dVar;
    }

    public static final String b(Class cls) {
        return "Not publishing cached event for class: " + cls + " because events are not allowed to send yet.";
    }
}
