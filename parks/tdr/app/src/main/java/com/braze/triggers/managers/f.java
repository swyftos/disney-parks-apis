package com.braze.triggers.managers;

import Ua.s;
import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.IEventSubscriber;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.events.internal.c0;
import com.braze.managers.r;
import com.braze.requests.n;
import com.braze.requests.o;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.h0;
import com.braze.storage.i0;
import com.braze.storage.m3;
import com.braze.storage.o0;
import com.braze.storage.p0;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.i;
import com.braze.triggers.managers.f;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.t;
import lb.W0;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f15465p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final long f15466q = TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f15468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f15469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f15470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m3 f15472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f15473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f15474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Queue f15475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f15476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f15477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile long f15478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ReentrantLock f15479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ReentrantLock f15480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.braze.requests.framework.g f15481o;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public f(Context context, r rVar, com.braze.events.e eVar, com.braze.events.e eVar2, BrazeConfigurationProvider brazeConfigurationProvider, String str, String str2, com.braze.requests.framework.g gVar) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        t.f(rVar, "brazeManager");
        t.f(eVar, "internalEventPublisher");
        t.f(eVar2, "externalEventPublisher");
        t.f(brazeConfigurationProvider, "configurationProvider");
        t.f(str2, "apiKey");
        t.f(gVar, "requestFramework");
        this.f15479m = new ReentrantLock();
        this.f15480n = new ReentrantLock();
        this.f15467a = context.getApplicationContext();
        this.f15468b = rVar;
        this.f15469c = eVar;
        t.f(eVar2, "<set-?>");
        this.f15470d = eVar2;
        this.f15471e = brazeConfigurationProvider.getTriggerActionMinimumTimeIntervalInSeconds();
        m3 m3Var = new m3(context, str, str2);
        t.f(m3Var, "<set-?>");
        this.f15472f = m3Var;
        this.f15473g = new b(context, str2);
        this.f15474h = new h(m3Var);
        this.f15476j = g();
        this.f15475i = new ArrayDeque();
        this.f15481o = gVar;
        l();
    }

    public static final String a(long j5) {
        return "TriggerManager lastDisplayTimeSeconds updated to " + j5;
    }

    public static final String c(List list) {
        return "Successfully saved " + list.size() + " triggered actions to DataStore";
    }

    public static final String d(com.braze.triggers.actions.a aVar) {
        return "Registering triggered action id " + ((com.braze.triggers.actions.g) aVar).c() + " ";
    }

    public static final String e() {
        return "Test triggered actions found, triggering test event.";
    }

    public static final String f() {
        return "No test triggered actions found.";
    }

    public static final String g(com.braze.triggers.actions.a aVar) {
        return "Fallback trigger has expired. Trigger id: " + ((com.braze.triggers.actions.g) aVar).c();
    }

    public static final String h() {
        return "No triggered actions found in DataStore";
    }

    public static final String i() {
        return "Skipping blank triggered action string from DataStore";
    }

    public static final String j() {
        return "Triggered action has no trigger metadata and cannot fallback. Doing nothing.";
    }

    public static final String k() {
        return "Triggered action has no fallback action to perform. Doing nothing.";
    }

    public static final String m() {
        return "Subscribing to trigger dispatch events.";
    }

    public static final String n() {
        return "Executing pending events after trigger dispatch completed.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final long j5) throws NoWhenBranchMatchedException {
        this.f15477k = this.f15478l;
        this.f15478l = j5;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.N
            public final Object invoke() {
                return f.a(j5);
            }
        }, 7, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: g3.J
            public final Object invoke() {
                return f.m();
            }
        }, 6, (Object) null);
        com.braze.events.e eVar = this.f15469c;
        ((com.braze.events.d) eVar).c(c0.class, new IEventSubscriber() { // from class: g3.K
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                f.a(this.f17409a, (c0) obj);
            }
        });
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return "Trigger manager received reenqueue with action with id: <" + ((com.braze.triggers.actions.g) aVar).c() + ">.";
    }

    public static final String d() {
        return "Trigger request is in-flight. Not processing trigger event.";
    }

    public static final String e(com.braze.triggers.events.b bVar) {
        return "Failed to match triggered action for incoming <" + bVar.a() + ">.";
    }

    public static final String f(com.braze.triggers.actions.a aVar) {
        return "Trigger manager received failed triggered action with id: <" + ((com.braze.triggers.actions.g) aVar).c() + ">. Will attempt to perform fallback triggered actions, if present.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final List list) throws NoWhenBranchMatchedException {
        String strB;
        t.f(list, "triggeredActions");
        com.braze.triggers.events.h hVar = new com.braze.triggers.events.h();
        ReentrantLock reentrantLock = this.f15479m;
        reentrantLock.lock();
        try {
            this.f15476j.clear();
            m3 m3Var = this.f15472f;
            m3 m3Var2 = null;
            if (m3Var == null) {
                t.w("triggerDataStoreProvider");
                m3Var = null;
            }
            m3Var.clearData(DataStoreKey.TRIGGERED_ACTIONS);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.O
                public final Object invoke() {
                    return f.b(list);
                }
            }, 7, (Object) null);
            Iterator it = list.iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                final com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.P
                    public final Object invoke() {
                        return f.d(aVar);
                    }
                }, 7, (Object) null);
                this.f15476j.put(((com.braze.triggers.actions.g) aVar).f15398a, aVar);
                if (((com.braze.triggers.actions.g) aVar).b(hVar)) {
                    z4 = true;
                }
            }
            ArrayList arrayList = new ArrayList(q.v(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((com.braze.triggers.actions.a) it2.next()).getKey()));
            }
            m3 m3Var3 = this.f15472f;
            if (m3Var3 != null) {
                m3Var2 = m3Var3;
            } else {
                t.w("triggerDataStoreProvider");
            }
            DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar2 = mb.b.d;
                        aVar2.d();
                        strB = aVar2.b(new lb.f(W0.a), arrayList);
                    } catch (Exception e5) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) i.f15367a, 4, (Object) null);
                        strB = arrayList instanceof Map ? "{}" : "[]";
                    }
                    m3Var2.writeData(dataStoreKey, strB);
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
                }
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.S
                public final Object invoke() {
                    return f.c(list);
                }
            }, 7, (Object) null);
            G g5 = G.a;
            reentrantLock.unlock();
            this.f15474h.a(list);
            this.f15473g.a(list);
            if (!z4) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.U
                    public final Object invoke() {
                        return f.f();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: g3.T
                    public final Object invoke() {
                        return f.e();
                    }
                }, 6, (Object) null);
                a((com.braze.triggers.events.i) hVar);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final LinkedHashMap g() throws NoWhenBranchMatchedException {
        List arrayList;
        List listK;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        m3 m3Var = this.f15472f;
        if (m3Var == null) {
            t.w("triggerDataStoreProvider");
            m3Var = null;
        }
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = m3Var.readData(dataStoreKey, "");
                t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (s.i0(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (s.i0(str) || t.a(s.d1(str).toString(), "null")) {
                        listK = q.k();
                    } else {
                        try {
                            mb.b.a aVar = mb.b.d;
                            aVar.d();
                            listK = (List) aVar.a(new lb.f(W0.a), str);
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                            listK = q.k();
                        }
                    }
                    arrayList = q.e1(listK);
                }
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        final List<String> list = arrayList;
        if (list.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.f0
                public final Object invoke() {
                    return f.h();
                }
            }, 7, (Object) null);
            return linkedHashMap;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.g0
            public final Object invoke() {
                return f.d(list);
            }
        }, 7, (Object) null);
        for (final String str2 : list) {
            if (s.i0(str2)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.h0
                    public final Object invoke() {
                        return f.i();
                    }
                }, 7, (Object) null);
            } else {
                try {
                    final com.braze.triggers.actions.h hVarB = com.braze.triggers.utils.c.f15490a.b(new JSONObject(str2), this.f15468b);
                    if (hVarB != null) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.G
                            public final Object invoke() {
                                return f.e(hVarB);
                            }
                        }, 7, (Object) null);
                        linkedHashMap.put(hVarB.f15398a, hVarB);
                        G g5 = G.a;
                    }
                } catch (Exception e7) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: g3.H
                        public final Object invoke() {
                            return f.a(str2);
                        }
                    }, 4, (Object) null);
                    G g6 = G.a;
                }
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.I
            public final Object invoke() {
                return f.a(linkedHashMap);
            }
        }, 7, (Object) null);
        return linkedHashMap;
    }

    public static final String c(com.braze.triggers.events.b bVar) {
        return "No action found for " + bVar.a() + " event, publishing NoMatchingTriggerEvent";
    }

    public static final String e(com.braze.triggers.actions.a aVar) {
        return "Retrieving templated triggered action id " + ((com.braze.triggers.actions.g) aVar).c() + " from DataStore.";
    }

    public final com.braze.triggers.actions.a d(com.braze.triggers.events.b bVar) {
        com.braze.triggers.events.b bVar2;
        com.braze.triggers.events.b bVar3 = bVar;
        t.f(bVar3, "event");
        ReentrantLock reentrantLock = this.f15479m;
        reentrantLock.lock();
        try {
            final N n5 = new N();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f15476j.values().iterator();
            int i5 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                final com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next());
                if (gVar.b(bVar3) && this.f15474h.a(gVar)) {
                    bVar2 = bVar3;
                    if (f15465p.a(bVar3, gVar, this.f15478l, this.f15471e)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.X
                            public final Object invoke() {
                                return f.a(gVar);
                            }
                        }, 7, (Object) null);
                        int i6 = gVar.f15399b.f15425c;
                        if (i6 > i5) {
                            n5.a = gVar;
                            i5 = i6;
                        }
                        arrayList.add(gVar);
                    }
                } else {
                    bVar2 = bVar3;
                }
                bVar3 = bVar2;
            }
            final com.braze.triggers.events.b bVar4 = bVar3;
            Object obj = n5.a;
            if (obj == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.Y
                    public final Object invoke() {
                        return f.e(bVar4);
                    }
                }, 7, (Object) null);
                reentrantLock.unlock();
                return null;
            }
            arrayList.remove(obj);
            ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) n5.a)).f15401d = new com.braze.triggers.utils.b(arrayList);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.Z
                public final Object invoke() {
                    return f.a(bVar4, n5);
                }
            }, 7, (Object) null);
            com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) n5.a;
            reentrantLock.unlock();
            return aVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String b(List list) {
        return "Registering " + list.size() + " new triggered actions.";
    }

    public static final String c() {
        return "In flight trigger requests is empty. Executing any pending trigger events.";
    }

    public final void b(final com.braze.triggers.actions.a aVar) {
        t.f(aVar, "action");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.d0
            public final Object invoke() {
                return f.c(aVar);
            }
        }, 7, (Object) null);
        b(this.f15477k);
        this.f15477k = 0L;
        this.f15474h.d(aVar);
    }

    public static final String b(com.braze.triggers.events.b bVar) {
        return "New incoming <" + bVar.a() + ">. Searching for matching triggers.";
    }

    public final void b() {
        ReentrantLock reentrantLock = this.f15480n;
        reentrantLock.lock();
        try {
            if (a()) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.M
                public final Object invoke() {
                    return f.c();
                }
            }, 7, (Object) null);
            while (!((ArrayDeque) this.f15475i).isEmpty()) {
                com.braze.triggers.events.b bVar = (com.braze.triggers.events.b) ((ArrayDeque) this.f15475i).poll();
                if (bVar != null) {
                    a(bVar);
                }
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String d(List list) {
        return "Retrieved " + list.size() + " triggered actions from DataStore";
    }

    public final void a(com.braze.triggers.events.i iVar) {
        t.f(iVar, "triggerEvent");
        ReentrantLock reentrantLock = this.f15480n;
        reentrantLock.lock();
        try {
            ((ArrayDeque) this.f15475i).add(iVar);
            if (!a()) {
                b();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.e0
                    public final Object invoke() {
                        return f.d();
                    }
                }, 7, (Object) null);
            }
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(com.braze.triggers.events.b bVar, final com.braze.triggers.actions.a aVar) {
        t.f(bVar, "triggerEvent");
        t.f(aVar, "failedAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.F
            public final Object invoke() {
                return f.f(aVar);
            }
        }, 7, (Object) null);
        com.braze.triggers.utils.b bVar2 = ((com.braze.triggers.actions.g) aVar).f15401d;
        if (bVar2 == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.Q
                public final Object invoke() {
                    return f.j();
                }
            }, 7, (Object) null);
            return;
        }
        final com.braze.triggers.actions.a aVar2 = (com.braze.triggers.actions.a) bVar2.f15489a.poll();
        if (aVar2 == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.a0
                public final Object invoke() {
                    return f.k();
                }
            }, 7, (Object) null);
            return;
        }
        com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) aVar2;
        gVar.f15401d = bVar2;
        Map mapA = this.f15473g.a(aVar2);
        t.f(mapA, "remoteAssetToLocalAssetPaths");
        ((com.braze.triggers.actions.h) aVar2).f15403f = new HashMap(mapA);
        long j5 = ((com.braze.triggers.events.i) bVar).f15448b;
        com.braze.triggers.config.c cVar = gVar.f15399b;
        long j6 = cVar.f15427e;
        long millis = TimeUnit.SECONDS.toMillis(cVar.f15426d);
        long j7 = j6 != -1 ? j6 + j5 : j5 + millis + f15466q;
        if (j7 < DateTimeUtils.nowInMilliseconds()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.b0
                public final Object invoke() {
                    return f.g(aVar2);
                }
            }, 7, (Object) null);
            a(bVar, aVar2);
        } else {
            final long jMax = Math.max(0L, (millis + j5) - DateTimeUtils.nowInMilliseconds());
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.c0
                public final Object invoke() {
                    return f.a(aVar2, jMax);
                }
            }, 7, (Object) null);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(jMax), null, new e(aVar2, this, bVar, j7, null), 2, null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j5) {
        return "Performing fallback triggered action with id: <" + ((com.braze.triggers.actions.g) aVar).c() + "> with a delay: " + j5 + " ms";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f fVar, c0 c0Var) throws NoWhenBranchMatchedException {
        t.f(c0Var, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) fVar, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: g3.L
            public final Object invoke() {
                return f.n();
            }
        }, 6, (Object) null);
        fVar.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.triggers.events.b bVar) throws NoWhenBranchMatchedException {
        t.f(bVar, "triggerEvent");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.V
            public final Object invoke() {
                return f.b(bVar);
            }
        }, 7, (Object) null);
        com.braze.triggers.actions.a aVarD = d(bVar);
        if (aVarD != null) {
            t.f(bVar, "event");
            t.f(aVarD, "action");
            Map mapA = this.f15473g.a(aVarD);
            t.f(mapA, "remoteAssetToLocalAssetPaths");
            ((com.braze.triggers.actions.h) aVarD).f15403f = new HashMap(mapA);
            com.braze.triggers.config.c cVar = ((com.braze.triggers.actions.g) aVarD).f15399b;
            int i5 = cVar.f15427e;
            long j5 = i5 != -1 ? ((com.braze.triggers.events.i) bVar).f15448b + ((long) i5) : -1L;
            long millis = TimeUnit.SECONDS.toMillis(cVar.f15426d);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(millis), null, new d(this, aVarD, bVar, j5, millis, null), 2, null);
            return;
        }
        String strA = bVar.a();
        int iHashCode = strA.hashCode();
        if (iHashCode != 3417674) {
            if (iHashCode != 717572172) {
                if (iHashCode != 1743324417 || !strA.equals("purchase")) {
                    return;
                }
            } else if (!strA.equals("custom_event")) {
                return;
            }
        } else if (!strA.equals("open")) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.W
            public final Object invoke() {
                return f.c(bVar);
            }
        }, 7, (Object) null);
        com.braze.events.e eVar = this.f15470d;
        if (eVar == null) {
            t.w("externalEventMessenger");
            eVar = null;
        }
        String strA2 = bVar.a();
        t.e(strA2, "getTriggerEventType(...)");
        ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(strA2), NoMatchingTriggerEvent.class);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Found potential triggered action for incoming trigger event. Action id " + ((com.braze.triggers.actions.g) aVar).c() + ".";
    }

    public static final String a(com.braze.triggers.events.b bVar, N n5) {
        String prettyPrintedString;
        com.braze.triggers.events.i iVar = (com.braze.triggers.events.i) bVar;
        if (iVar.b() != null) {
            prettyPrintedString = JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) iVar.b()).getKey());
        } else {
            prettyPrintedString = "";
        }
        return s.j("\n     Found best triggered action for incoming trigger event " + prettyPrintedString + ".\n     Matched Action id: " + ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) n5.a)).c() + ".\n                ");
    }

    public static final String a(String str) {
        return "Failed to parse triggered action JSON:'" + str + "' from DataStore.";
    }

    public static final String a(Map map) {
        return "Successfully loaded " + map.size() + " triggered actions from DataStore";
    }

    public final boolean a() {
        com.braze.requests.framework.b bVar = (com.braze.requests.framework.b) this.f15481o.f14998e.get(n.V3_DATA);
        if (bVar == null || !(bVar instanceof com.braze.requests.framework.queue.c)) {
            return false;
        }
        ArrayList<com.braze.requests.framework.h> arrayList = ((com.braze.requests.framework.queue.c) bVar).f14980e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (com.braze.requests.framework.h hVar : arrayList) {
            o oVar = hVar.f15007a;
            if ((oVar instanceof com.braze.requests.g) && ((com.braze.requests.g) oVar).f15025k.c() && hVar.f15010d == com.braze.requests.framework.i.IN_FLIGHT) {
                return true;
            }
        }
        return false;
    }
}
