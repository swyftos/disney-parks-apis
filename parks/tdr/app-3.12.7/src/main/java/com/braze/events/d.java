package com.braze.events;

import Xa.C2057k;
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
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f23912j = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v2 f23913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f23914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f23915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f23916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f23917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantLock f23918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantLock f23919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantLock f23920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23921i;

    public d(v2 sdkEnablementProvider, t0 delayedInitializationProvider, boolean z10) {
        C4448t.f(sdkEnablementProvider, "sdkEnablementProvider");
        C4448t.f(delayedInitializationProvider, "delayedInitializationProvider");
        this.f23913a = sdkEnablementProvider;
        this.f23914b = delayedInitializationProvider;
        this.f23915c = new ConcurrentHashMap();
        this.f23916d = new ConcurrentHashMap();
        this.f23917e = new ConcurrentHashMap();
        this.f23918f = new ReentrantLock();
        this.f23919g = new ReentrantLock();
        this.f23920h = new ReentrantLock();
        this.f23921i = !z10;
    }

    public static final String b() {
        return "Now allowing events to send";
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: H2.i0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.events.d.b();
            }
        }, 7, (Object) null);
        this.f23921i = true;
        ReentrantLock reentrantLock = this.f23920h;
        reentrantLock.lock();
        try {
            for (Class cls : this.f23917e.keySet()) {
                C4448t.c(cls);
                a(cls);
            }
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c(Class eventClass, IEventSubscriber subscriber) {
        C4448t.f(eventClass, "eventClass");
        C4448t.f(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f23919g;
        reentrantLock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = this.f23916d;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(eventClass);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(eventClass, copyOnWriteArraySet);
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet = copyOnWriteArraySet2;
                }
            }
            boolean zAdd = copyOnWriteArraySet.add(subscriber);
            a(eventClass);
            return zAdd;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(Class eventClass, IEventSubscriber subscriber) {
        C4448t.f(eventClass, "eventClass");
        C4448t.f(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f23918f;
        reentrantLock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = this.f23915c;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(eventClass);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(eventClass, copyOnWriteArraySet);
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet = copyOnWriteArraySet2;
                }
            }
            copyOnWriteArraySet.add(subscriber);
            a(eventClass);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean b(Class eventClass, IEventSubscriber subscriber) {
        C4448t.f(eventClass, "eventClass");
        C4448t.f(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f23919g;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f23916d.get(eventClass);
            if (copyOnWriteArraySet != null) {
                return copyOnWriteArraySet.remove(subscriber);
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(final Object obj, final Class eventClass) {
        o oVar;
        C4448t.f(eventClass, "eventClass");
        boolean z10 = true;
        if (!(obj instanceof u) && !(obj instanceof v) && ((!(obj instanceof com.braze.events.internal.dispatchmanager.c) || (oVar = ((com.braze.events.internal.dispatchmanager.c) obj).f23939d) == null || !((com.braze.requests.b) oVar).e().f24557d) && ((!(obj instanceof r) || !((r) obj).f23963a.e().f24557d) && ((!(obj instanceof q) || !((q) obj).f23962a.e().f24557d) && (!(obj instanceof g) || !((com.braze.requests.b) ((g) obj).f23944a).e().f24557d))))) {
            z10 = false;
        }
        boolean z11 = z10;
        if (this.f23913a.a() || this.f23914b.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z11, new Ka.a() { // from class: H2.f0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.events.d.a(this.f2480a, eventClass, obj);
                }
            }, 3, (Object) null);
            return;
        }
        if (obj == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z11, new Ka.a() { // from class: H2.a0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.events.d.d(eventClass);
                }
            }, 3, (Object) null);
            return;
        }
        if (!this.f23921i) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z11, new Ka.a() { // from class: H2.b0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.events.d.a(eventClass, obj);
                }
            }, 3, (Object) null);
            a(obj, eventClass);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z11, new Ka.a() { // from class: H2.c0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.events.d.b(eventClass, obj);
            }
        }, 3, (Object) null);
        b bVar = f23912j;
        HashSet hashSetA = b.a(this.f23915c, eventClass, this.f23918f);
        Iterator it = bVar.a(eventClass, hashSetA).iterator();
        while (it.hasNext()) {
            C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new c((IEventSubscriber) it.next(), obj, null), 3, null);
        }
        b bVar2 = f23912j;
        HashSet hashSetA2 = b.a(this.f23916d, eventClass, this.f23919g);
        Iterator it2 = bVar2.a(eventClass, hashSetA2).iterator();
        while (it2.hasNext()) {
            ((IEventSubscriber) it2.next()).trigger(obj);
        }
        if (hashSetA2.isEmpty() && hashSetA.isEmpty()) {
            if (C4448t.a(eventClass, NoMatchingTriggerEvent.class)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, z11, new Ka.a() { // from class: H2.d0
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.events.d.a(eventClass, this);
                    }
                }, 2, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, z11, new Ka.a() { // from class: H2.e0
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.events.d.b(eventClass, this);
                    }
                }, 2, (Object) null);
                a(obj, eventClass);
            }
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f23918f;
        reentrantLock.lock();
        try {
            this.f23915c.clear();
            G g10 = G.f62060a;
            reentrantLock.unlock();
            ReentrantLock reentrantLock2 = this.f23919g;
            reentrantLock2.lock();
            try {
                this.f23916d.clear();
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

    public final boolean a(Class eventClass, IEventSubscriber subscriber) {
        C4448t.f(eventClass, "eventClass");
        C4448t.f(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f23918f;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f23915c.get(eventClass);
            if (copyOnWriteArraySet != null) {
                return copyOnWriteArraySet.remove(subscriber);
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
        return "SDK delayed initialization mode: " + dVar.f23914b.c() + " and GDPR disabled mode: " + dVar.f23913a.a() + ". Not publishing event class: " + cls.getName() + " and message: " + obj;
    }

    public static final String a(Class cls, Object obj) {
        return "Not publishing event class: " + cls.getName() + " and message: " + obj + " because events are not allowed to send yet. Adding to replay cache.";
    }

    public static final String a(Class cls, d dVar) {
        return "Event was published, but no subscribers were found. But not saving event for publishing later. Event class: " + cls + " " + dVar;
    }

    public final void a(Object obj, Class cls) {
        List list;
        ReentrantLock reentrantLock = this.f23920h;
        reentrantLock.lock();
        if (obj == null) {
            reentrantLock.unlock();
            return;
        }
        try {
            if (this.f23917e.containsKey(cls) && (list = (List) this.f23917e.get(cls)) != null) {
                list.add(obj);
            } else {
                this.f23917e.put(cls, C4423q.q(obj));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(final Class cls) {
        if (!this.f23921i) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: H2.g0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.events.d.b(cls);
                }
            }, 7, (Object) null);
            return;
        }
        ReentrantLock reentrantLock = this.f23920h;
        reentrantLock.lock();
        try {
            if (this.f23917e.containsKey(cls)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: H2.h0
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.events.d.c(cls);
                    }
                }, 6, (Object) null);
                Object objRemove = this.f23917e.remove(cls);
                C4448t.d(objRemove, "null cannot be cast to non-null type kotlin.collections.List<T of com.braze.events.EventMessenger.attemptPublishFromCache>");
                Iterator it = ((List) objRemove).iterator();
                while (it.hasNext()) {
                    b(it.next(), cls);
                }
            }
            G g10 = G.f62060a;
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
