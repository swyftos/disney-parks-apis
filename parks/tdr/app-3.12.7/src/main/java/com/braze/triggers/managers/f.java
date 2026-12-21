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
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p157lb.C4465f;
import p157lb.W0;
import p170mb.AbstractC4557b;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f24943p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final long f24944q = TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f24946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f24947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f24948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f24949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m3 f24950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f24951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f24952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Queue f24953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f24954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f24955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile long f24956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ReentrantLock f24957m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ReentrantLock f24958n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.braze.requests.framework.g f24959o;

    public f(Context context, r brazeManager, com.braze.events.e internalEventPublisher, com.braze.events.e externalEventPublisher, BrazeConfigurationProvider configurationProvider, String str, String apiKey, com.braze.requests.framework.g requestFramework) {
        C4448t.f(context, "context");
        C4448t.f(brazeManager, "brazeManager");
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        C4448t.f(externalEventPublisher, "externalEventPublisher");
        C4448t.f(configurationProvider, "configurationProvider");
        C4448t.f(apiKey, "apiKey");
        C4448t.f(requestFramework, "requestFramework");
        this.f24957m = new ReentrantLock();
        this.f24958n = new ReentrantLock();
        this.f24945a = context.getApplicationContext();
        this.f24946b = brazeManager;
        this.f24947c = internalEventPublisher;
        C4448t.f(externalEventPublisher, "<set-?>");
        this.f24948d = externalEventPublisher;
        this.f24949e = configurationProvider.getTriggerActionMinimumTimeIntervalInSeconds();
        m3 m3Var = new m3(context, str, apiKey);
        C4448t.f(m3Var, "<set-?>");
        this.f24950f = m3Var;
        this.f24951g = new b(context, apiKey);
        this.f24952h = new h(m3Var);
        this.f24954j = g();
        this.f24953i = new ArrayDeque();
        this.f24959o = requestFramework;
        l();
    }

    public static final String a(long j10) {
        return "TriggerManager lastDisplayTimeSeconds updated to " + j10;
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

    public final void b(final long j10) {
        this.f24955k = this.f24956l;
        this.f24956l = j10;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.N
            @Override // Ka.a
            public final Object invoke() {
                return f.a(j10);
            }
        }, 7, (Object) null);
    }

    public final void l() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: f3.J
            @Override // Ka.a
            public final Object invoke() {
                return f.m();
            }
        }, 6, (Object) null);
        com.braze.events.e eVar = this.f24947c;
        ((com.braze.events.d) eVar).c(c0.class, new IEventSubscriber() { // from class: f3.K
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                f.a(this.f33291a, (c0) obj);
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

    public final void a(final List triggeredActions) {
        String strB;
        C4448t.f(triggeredActions, "triggeredActions");
        com.braze.triggers.events.h hVar = new com.braze.triggers.events.h();
        ReentrantLock reentrantLock = this.f24957m;
        reentrantLock.lock();
        try {
            this.f24954j.clear();
            m3 m3Var = this.f24950f;
            m3 m3Var2 = null;
            if (m3Var == null) {
                C4448t.w("triggerDataStoreProvider");
                m3Var = null;
            }
            m3Var.clearData(DataStoreKey.TRIGGERED_ACTIONS);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.O
                @Override // Ka.a
                public final Object invoke() {
                    return f.b(triggeredActions);
                }
            }, 7, (Object) null);
            Iterator it = triggeredActions.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                final com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.P
                    @Override // Ka.a
                    public final Object invoke() {
                        return f.d(aVar);
                    }
                }, 7, (Object) null);
                this.f24954j.put(((com.braze.triggers.actions.g) aVar).f24876a, aVar);
                if (((com.braze.triggers.actions.g) aVar).b(hVar)) {
                    z10 = true;
                }
            }
            ArrayList arrayList = new ArrayList(C4423q.v(triggeredActions, 10));
            Iterator it2 = triggeredActions.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((com.braze.triggers.actions.a) it2.next()).getKey()));
            }
            m3 m3Var3 = this.f24950f;
            if (m3Var3 != null) {
                m3Var2 = m3Var3;
            } else {
                C4448t.w("triggerDataStoreProvider");
            }
            DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new o0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                        companion.getSerializersModule();
                        strB = companion.b(new C4465f(W0.f47548a), arrayList);
                    } catch (Exception e10) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) i.f24845a, 4, (Object) null);
                        strB = arrayList instanceof Map ? "{}" : "[]";
                    }
                    m3Var2.writeData(dataStoreKey, strB);
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new p0(dataStoreKey), 8, (Object) null);
                }
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.S
                @Override // Ka.a
                public final Object invoke() {
                    return f.c(triggeredActions);
                }
            }, 7, (Object) null);
            G g10 = G.f62060a;
            reentrantLock.unlock();
            this.f24952h.a(triggeredActions);
            this.f24951g.a(triggeredActions);
            if (!z10) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.U
                    @Override // Ka.a
                    public final Object invoke() {
                        return f.f();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: f3.T
                    @Override // Ka.a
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

    public final LinkedHashMap g() {
        List arrayList;
        List listK;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        m3 m3Var = this.f24950f;
        if (m3Var == null) {
            C4448t.w("triggerDataStoreProvider");
            m3Var = null;
        }
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = m3Var.readData(dataStoreKey, "");
                C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (s.i0(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (s.i0(str) || C4448t.a(s.d1(str).toString(), "null")) {
                        listK = C4423q.k();
                    } else {
                        try {
                            AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                            companion.getSerializersModule();
                            listK = (List) companion.a(new C4465f(W0.f47548a), str);
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                            listK = C4423q.k();
                        }
                    }
                    arrayList = C4423q.e1(listK);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        final List<String> list = arrayList;
        if (list.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.f0
                @Override // Ka.a
                public final Object invoke() {
                    return f.h();
                }
            }, 7, (Object) null);
            return linkedHashMap;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.g0
            @Override // Ka.a
            public final Object invoke() {
                return f.d(list);
            }
        }, 7, (Object) null);
        for (final String str2 : list) {
            if (s.i0(str2)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.h0
                    @Override // Ka.a
                    public final Object invoke() {
                        return f.i();
                    }
                }, 7, (Object) null);
            } else {
                try {
                    final com.braze.triggers.actions.h hVarB = com.braze.triggers.utils.c.f24968a.b(new JSONObject(str2), this.f24946b);
                    if (hVarB != null) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.G
                            @Override // Ka.a
                            public final Object invoke() {
                                return f.e(hVarB);
                            }
                        }, 7, (Object) null);
                        linkedHashMap.put(hVarB.f24876a, hVarB);
                        G g10 = G.f62060a;
                    }
                } catch (Exception e12) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e12, false, new Ka.a() { // from class: f3.H
                        @Override // Ka.a
                        public final Object invoke() {
                            return f.a(str2);
                        }
                    }, 4, (Object) null);
                    G g11 = G.f62060a;
                }
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.I
            @Override // Ka.a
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.braze.triggers.actions.a, com.braze.triggers.actions.g, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final com.braze.triggers.actions.a d(com.braze.triggers.events.b bVar) {
        com.braze.triggers.events.b bVar2;
        com.braze.triggers.events.b event = bVar;
        C4448t.f(event, "event");
        ReentrantLock reentrantLock = this.f24957m;
        reentrantLock.lock();
        try {
            final N n10 = new N();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f24954j.values().iterator();
            int i10 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                final ?? r10 = (com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next());
                if (r10.b(event) && this.f24952h.a((com.braze.triggers.actions.g) r10)) {
                    bVar2 = event;
                    if (f24943p.a(event, r10, this.f24956l, this.f24949e)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.X
                            @Override // Ka.a
                            public final Object invoke() {
                                return f.a(r10);
                            }
                        }, 7, (Object) null);
                        int i11 = r10.f24877b.f24903c;
                        if (i11 > i10) {
                            n10.f47257a = r10;
                            i10 = i11;
                        }
                        arrayList.add(r10);
                    }
                } else {
                    bVar2 = event;
                }
                event = bVar2;
            }
            final com.braze.triggers.events.b bVar3 = event;
            Object obj = n10.f47257a;
            if (obj == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.Y
                    @Override // Ka.a
                    public final Object invoke() {
                        return f.e(bVar3);
                    }
                }, 7, (Object) null);
                reentrantLock.unlock();
                return null;
            }
            arrayList.remove(obj);
            ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) n10.f47257a)).f24879d = new com.braze.triggers.utils.b(arrayList);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.Z
                @Override // Ka.a
                public final Object invoke() {
                    return f.a(bVar3, n10);
                }
            }, 7, (Object) null);
            com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) n10.f47257a;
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

    public final void b(final com.braze.triggers.actions.a action) {
        C4448t.f(action, "action");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.d0
            @Override // Ka.a
            public final Object invoke() {
                return f.c(action);
            }
        }, 7, (Object) null);
        b(this.f24955k);
        this.f24955k = 0L;
        this.f24952h.d(action);
    }

    public static final String b(com.braze.triggers.events.b bVar) {
        return "New incoming <" + bVar.a() + ">. Searching for matching triggers.";
    }

    public final void b() {
        ReentrantLock reentrantLock = this.f24958n;
        reentrantLock.lock();
        try {
            if (a()) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.M
                @Override // Ka.a
                public final Object invoke() {
                    return f.c();
                }
            }, 7, (Object) null);
            while (!((ArrayDeque) this.f24953i).isEmpty()) {
                com.braze.triggers.events.b bVar = (com.braze.triggers.events.b) ((ArrayDeque) this.f24953i).poll();
                if (bVar != null) {
                    a(bVar);
                }
            }
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String d(List list) {
        return "Retrieved " + list.size() + " triggered actions from DataStore";
    }

    public final void a(com.braze.triggers.events.i triggerEvent) {
        C4448t.f(triggerEvent, "triggerEvent");
        ReentrantLock reentrantLock = this.f24958n;
        reentrantLock.lock();
        try {
            ((ArrayDeque) this.f24953i).add(triggerEvent);
            if (!a()) {
                b();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.e0
                    @Override // Ka.a
                    public final Object invoke() {
                        return f.d();
                    }
                }, 7, (Object) null);
            }
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(com.braze.triggers.events.b triggerEvent, final com.braze.triggers.actions.a failedAction) {
        C4448t.f(triggerEvent, "triggerEvent");
        C4448t.f(failedAction, "failedAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.F
            @Override // Ka.a
            public final Object invoke() {
                return f.f(failedAction);
            }
        }, 7, (Object) null);
        com.braze.triggers.utils.b bVar = ((com.braze.triggers.actions.g) failedAction).f24879d;
        if (bVar == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.Q
                @Override // Ka.a
                public final Object invoke() {
                    return f.j();
                }
            }, 7, (Object) null);
            return;
        }
        final com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) bVar.f24967a.poll();
        if (aVar == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.a0
                @Override // Ka.a
                public final Object invoke() {
                    return f.k();
                }
            }, 7, (Object) null);
            return;
        }
        com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) aVar;
        gVar.f24879d = bVar;
        Map remoteAssetToLocalAssetPaths = this.f24951g.a(aVar);
        C4448t.f(remoteAssetToLocalAssetPaths, "remoteAssetToLocalAssetPaths");
        ((com.braze.triggers.actions.h) aVar).f24881f = new HashMap(remoteAssetToLocalAssetPaths);
        long j10 = ((com.braze.triggers.events.i) triggerEvent).f24926b;
        com.braze.triggers.config.c cVar = gVar.f24877b;
        long j11 = cVar.f24905e;
        long millis = TimeUnit.SECONDS.toMillis(cVar.f24904d);
        long j12 = j11 != -1 ? j11 + j10 : j10 + millis + f24944q;
        if (j12 < DateTimeUtils.nowInMilliseconds()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.b0
                @Override // Ka.a
                public final Object invoke() {
                    return f.g(aVar);
                }
            }, 7, (Object) null);
            a(triggerEvent, aVar);
        } else {
            final long jMax = Math.max(0L, (millis + j10) - DateTimeUtils.nowInMilliseconds());
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.c0
                @Override // Ka.a
                public final Object invoke() {
                    return f.a(aVar, jMax);
                }
            }, 7, (Object) null);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(jMax), null, new e(aVar, this, triggerEvent, j12, null), 2, null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j10) {
        return "Performing fallback triggered action with id: <" + ((com.braze.triggers.actions.g) aVar).c() + "> with a delay: " + j10 + " ms";
    }

    public static final void a(f fVar, c0 it) {
        C4448t.f(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) fVar, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: f3.L
            @Override // Ka.a
            public final Object invoke() {
                return f.n();
            }
        }, 6, (Object) null);
        fVar.b();
    }

    public final void a(final com.braze.triggers.events.b event) {
        C4448t.f(event, "triggerEvent");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.V
            @Override // Ka.a
            public final Object invoke() {
                return f.b(event);
            }
        }, 7, (Object) null);
        com.braze.triggers.actions.a action = d(event);
        if (action != null) {
            C4448t.f(event, "event");
            C4448t.f(action, "action");
            Map remoteAssetToLocalAssetPaths = this.f24951g.a(action);
            C4448t.f(remoteAssetToLocalAssetPaths, "remoteAssetToLocalAssetPaths");
            ((com.braze.triggers.actions.h) action).f24881f = new HashMap(remoteAssetToLocalAssetPaths);
            com.braze.triggers.config.c cVar = ((com.braze.triggers.actions.g) action).f24877b;
            int i10 = cVar.f24905e;
            long j10 = i10 != -1 ? ((com.braze.triggers.events.i) event).f24926b + ((long) i10) : -1L;
            long millis = TimeUnit.SECONDS.toMillis(cVar.f24904d);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(millis), null, new d(this, action, event, j10, millis, null), 2, null);
            return;
        }
        String strA = event.a();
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
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.W
            @Override // Ka.a
            public final Object invoke() {
                return f.c(event);
            }
        }, 7, (Object) null);
        com.braze.events.e eVar = this.f24948d;
        if (eVar == null) {
            C4448t.w("externalEventMessenger");
            eVar = null;
        }
        String strA2 = event.a();
        C4448t.e(strA2, "getTriggerEventType(...)");
        ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(strA2), NoMatchingTriggerEvent.class);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Found potential triggered action for incoming trigger event. Action id " + ((com.braze.triggers.actions.g) aVar).c() + ".";
    }

    public static final String a(com.braze.triggers.events.b bVar, N n10) {
        String prettyPrintedString;
        com.braze.triggers.events.i iVar = (com.braze.triggers.events.i) bVar;
        if (iVar.b() != null) {
            prettyPrintedString = JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) iVar.b()).getKey());
        } else {
            prettyPrintedString = "";
        }
        return s.j("\n     Found best triggered action for incoming trigger event " + prettyPrintedString + ".\n     Matched Action id: " + ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) n10.f47257a)).c() + ".\n                ");
    }

    public static final String a(String str) {
        return "Failed to parse triggered action JSON:'" + str + "' from DataStore.";
    }

    public static final String a(Map map) {
        return "Successfully loaded " + map.size() + " triggered actions from DataStore";
    }

    public final boolean a() {
        com.braze.requests.framework.b bVar = (com.braze.requests.framework.b) this.f24959o.f24476e.get(n.V3_DATA);
        if (bVar == null || !(bVar instanceof com.braze.requests.framework.queue.c)) {
            return false;
        }
        ArrayList<com.braze.requests.framework.h> arrayList = ((com.braze.requests.framework.queue.c) bVar).f24458e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (com.braze.requests.framework.h hVar : arrayList) {
            o oVar = hVar.f24485a;
            if ((oVar instanceof com.braze.requests.g) && ((com.braze.requests.g) oVar).f24503k.c() && hVar.f24488d == com.braze.requests.framework.i.IN_FLIGHT) {
                return true;
            }
        }
        return false;
    }
}
