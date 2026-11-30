package com.braze.triggers.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.IEventSubscriber;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.events.internal.c0;
import com.braze.managers.q;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.TriggerDataStoreProvider;
import com.braze.storage.f0;
import com.braze.storage.g0;
import com.braze.storage.m0;
import com.braze.storage.n0;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.triggers.events.i;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class f {
    public static final c p = new c();
    public static final long q = TimeUnit.SECONDS.toMillis(30);
    public final Context a;
    public final q b;
    public final com.braze.events.e c;
    public final com.braze.events.e d;
    public final long e;
    public final TriggerDataStoreProvider f;
    public final b g;
    public final h h;
    public final Queue i;
    public final LinkedHashMap j;
    public long k;
    public volatile long l;
    public final ReentrantLock m;
    public final ReentrantLock n;
    public final com.braze.requests.framework.g o;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public f(Context context, q qVar, com.braze.events.e eVar, com.braze.events.e eVar2, BrazeConfigurationProvider brazeConfigurationProvider, String str, String str2, com.braze.requests.framework.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(eVar2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        Intrinsics.checkNotNullParameter(gVar, "requestFramework");
        this.m = new ReentrantLock();
        this.n = new ReentrantLock();
        this.a = context.getApplicationContext();
        this.b = qVar;
        this.c = eVar;
        Intrinsics.checkNotNullParameter(eVar2, "<set-?>");
        this.d = eVar2;
        this.e = brazeConfigurationProvider.getTriggerActionMinimumTimeIntervalInSeconds();
        TriggerDataStoreProvider triggerDataStoreProvider = new TriggerDataStoreProvider(context, str, str2);
        Intrinsics.checkNotNullParameter(triggerDataStoreProvider, "<set-?>");
        this.f = triggerDataStoreProvider;
        this.g = new b(context, str2);
        this.h = new h(triggerDataStoreProvider);
        this.j = g();
        this.i = new ArrayDeque();
        this.o = gVar;
        l();
    }

    public static final String a(long j) {
        return "TriggerManager lastDisplayTimeSeconds updated to " + j;
    }

    public static final String c(List list) {
        return "Successfully saved " + list.size() + " triggered actions to DataStore";
    }

    public static final String d(com.braze.triggers.actions.a aVar) {
        return "Registering triggered action id " + ((com.braze.triggers.actions.g) aVar).b() + " ";
    }

    public static final String e() {
        return "Test triggered actions found, triggering test event.";
    }

    public static final String f() {
        return "No test triggered actions found.";
    }

    public static final String g(com.braze.triggers.actions.a aVar) {
        return "Fallback trigger has expired. Trigger id: " + ((com.braze.triggers.actions.g) aVar).b();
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
    public final void b(final long j) throws NoWhenBranchMatchedException {
        this.k = this.l;
        this.l = j;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.n0
            public final Object invoke() {
                return com.braze.triggers.managers.f.a(j);
            }
        }, 7, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: fg.j0
            public final Object invoke() {
                return com.braze.triggers.managers.f.m();
            }
        }, 6, (Object) null);
        com.braze.events.e eVar = this.c;
        ((com.braze.events.d) eVar).c(c0.class, new IEventSubscriber() { // from class: fg.k0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                com.braze.triggers.managers.f.a(this.a, (com.braze.events.internal.c0) obj);
            }
        });
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return "Trigger manager received reenqueue with action with id: <" + ((com.braze.triggers.actions.g) aVar).b() + ">.";
    }

    public static final String d() {
        return "Trigger request is in-flight. Not processing trigger event.";
    }

    public static final String e(com.braze.triggers.events.b bVar) {
        return "Failed to match triggered action for incoming <" + bVar.a() + ">.";
    }

    public static final String f(com.braze.triggers.actions.a aVar) {
        return "Trigger manager received failed triggered action with id: <" + ((com.braze.triggers.actions.g) aVar).b() + ">. Will attempt to perform fallback triggered actions, if present.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final List list) throws NoWhenBranchMatchedException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(list, "triggeredActions");
        com.braze.triggers.events.h hVar = new com.braze.triggers.events.h();
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            this.j.clear();
            TriggerDataStoreProvider triggerDataStoreProvider = this.f;
            TriggerDataStoreProvider triggerDataStoreProvider2 = null;
            if (triggerDataStoreProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("triggerDataStoreProvider");
                triggerDataStoreProvider = null;
            }
            triggerDataStoreProvider.clearData(DataStoreKey.TRIGGERED_ACTIONS);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.o0
                public final Object invoke() {
                    return com.braze.triggers.managers.f.b(list);
                }
            }, 7, (Object) null);
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                final com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.p0
                    public final Object invoke() {
                        return com.braze.triggers.managers.f.d(aVar);
                    }
                }, 7, (Object) null);
                this.j.put(((com.braze.triggers.actions.g) aVar).a, aVar);
                if (((com.braze.triggers.actions.g) aVar).b(hVar)) {
                    z = true;
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((com.braze.triggers.actions.a) it2.next()).getKey()));
            }
            TriggerDataStoreProvider triggerDataStoreProvider3 = this.f;
            if (triggerDataStoreProvider3 != null) {
                triggerDataStoreProvider2 = triggerDataStoreProvider3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("triggerDataStoreProvider");
            }
            DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new m0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        Json.Default r0 = Json.Default;
                        r0.getSerializersModule();
                        strEncodeToString = r0.encodeToString(new ArrayListSerializer(StringSerializer.INSTANCE), arrayList);
                    } catch (Exception e) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) com.braze.support.e.a, 4, (Object) null);
                        strEncodeToString = arrayList instanceof Map ? "{}" : "[]";
                    }
                    triggerDataStoreProvider2.writeData(dataStoreKey, strEncodeToString);
                } catch (Exception e2) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new n0(dataStoreKey), 8, (Object) null);
                }
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.r0
                public final Object invoke() {
                    return com.braze.triggers.managers.f.c(list);
                }
            }, 7, (Object) null);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            this.h.a(list);
            this.g.a(list);
            if (!z) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.t0
                    public final Object invoke() {
                        return com.braze.triggers.managers.f.f();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: fg.s0
                    public final Object invoke() {
                        return com.braze.triggers.managers.f.e();
                    }
                }, 6, (Object) null);
                a((i) hVar);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final LinkedHashMap g() throws NoWhenBranchMatchedException {
        List arrayList;
        List listEmptyList;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        TriggerDataStoreProvider triggerDataStoreProvider = this.f;
        if (triggerDataStoreProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("triggerDataStoreProvider");
            triggerDataStoreProvider = null;
        }
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Function0) new f0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object data = triggerDataStoreProvider.readData(dataStoreKey, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (StringsKt.isBlank(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.isBlank(str) || Intrinsics.areEqual(StringsKt.trim(str).toString(), "null")) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        try {
                            Json.Default r0 = Json.Default;
                            r0.getSerializersModule();
                            listEmptyList = (List) r0.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str);
                        } catch (Exception e) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.toMutableList(listEmptyList);
                }
            } catch (Exception e2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e2, false, (Function0) new g0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        final List<String> list = arrayList;
        if (list.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.e1
                public final Object invoke() {
                    return com.braze.triggers.managers.f.h();
                }
            }, 7, (Object) null);
            return linkedHashMap;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.f1
            public final Object invoke() {
                return com.braze.triggers.managers.f.d(list);
            }
        }, 7, (Object) null);
        for (final String str2 : list) {
            if (StringsKt.isBlank(str2)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.g1
                    public final Object invoke() {
                        return com.braze.triggers.managers.f.i();
                    }
                }, 7, (Object) null);
            } else {
                try {
                    final com.braze.triggers.actions.h hVarB = com.braze.triggers.utils.c.a.b(new JSONObject(str2), this.b);
                    if (hVarB != null) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.g0
                            public final Object invoke() {
                                return com.braze.triggers.managers.f.e(hVarB);
                            }
                        }, 7, (Object) null);
                        linkedHashMap.put(hVarB.a, hVarB);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e3) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e3, false, new Function0() { // from class: fg.h0
                        public final Object invoke() {
                            return com.braze.triggers.managers.f.a(str2);
                        }
                    }, 4, (Object) null);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.i0
            public final Object invoke() {
                return com.braze.triggers.managers.f.a(linkedHashMap);
            }
        }, 7, (Object) null);
        return linkedHashMap;
    }

    public static final String c(com.braze.triggers.events.b bVar) {
        return "No action found for " + bVar.a() + " event, publishing NoMatchingTriggerEvent";
    }

    public static final String e(com.braze.triggers.actions.a aVar) {
        return "Retrieving templated triggered action id " + ((com.braze.triggers.actions.g) aVar).b() + " from DataStore.";
    }

    public final com.braze.triggers.actions.a d(com.braze.triggers.events.b bVar) {
        com.braze.triggers.events.b bVar2;
        com.braze.triggers.events.b bVar3 = bVar;
        Intrinsics.checkNotNullParameter(bVar3, "event");
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.j.values().iterator();
            int i = Integer.MIN_VALUE;
            while (it.hasNext()) {
                final com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next());
                if (gVar.b(bVar3) && this.h.a(gVar)) {
                    bVar2 = bVar3;
                    if (p.a(bVar3, gVar, this.l, this.e)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.w0
                            public final Object invoke() {
                                return com.braze.triggers.managers.f.a(gVar);
                            }
                        }, 7, (Object) null);
                        int i2 = gVar.b.c;
                        if (i2 > i) {
                            objectRef.element = gVar;
                            i = i2;
                        }
                        arrayList.add(gVar);
                    }
                } else {
                    bVar2 = bVar3;
                }
                bVar3 = bVar2;
            }
            final com.braze.triggers.events.b bVar4 = bVar3;
            Object obj = objectRef.element;
            if (obj == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.x0
                    public final Object invoke() {
                        return com.braze.triggers.managers.f.e(bVar4);
                    }
                }, 7, (Object) null);
                reentrantLock.unlock();
                return null;
            }
            arrayList.remove(obj);
            ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) objectRef.element)).d = new com.braze.triggers.utils.b(arrayList);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.y0
                public final Object invoke() {
                    return com.braze.triggers.managers.f.a(bVar4, objectRef);
                }
            }, 7, (Object) null);
            com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) objectRef.element;
            reentrantLock.unlock();
            return aVar;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String b(List list) {
        return "Registering " + list.size() + " new triggered actions.";
    }

    public static final String c() {
        return "In flight trigger requests is empty. Executing any pending trigger events.";
    }

    public final void b(final com.braze.triggers.actions.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, com.disney.wdpro.analytics.f.KEY_TRACK_ACTION);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.c1
            public final Object invoke() {
                return com.braze.triggers.managers.f.c(aVar);
            }
        }, 7, (Object) null);
        b(this.k);
        this.k = 0L;
        this.h.d(aVar);
    }

    public static final String b(com.braze.triggers.events.b bVar) {
        return "New incoming <" + bVar.a() + ">. Searching for matching triggers.";
    }

    public final void b() {
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            if (a()) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.m0
                public final Object invoke() {
                    return com.braze.triggers.managers.f.c();
                }
            }, 7, (Object) null);
            while (!((ArrayDeque) this.i).isEmpty()) {
                com.braze.triggers.events.b bVar = (com.braze.triggers.events.b) ((ArrayDeque) this.i).poll();
                if (bVar != null) {
                    a(bVar);
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String d(List list) {
        return "Retrieved " + list.size() + " triggered actions from DataStore";
    }

    public final void a(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "triggerEvent");
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            ((ArrayDeque) this.i).add(iVar);
            if (!a()) {
                b();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.d1
                    public final Object invoke() {
                        return com.braze.triggers.managers.f.d();
                    }
                }, 7, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(com.braze.triggers.events.b bVar, final com.braze.triggers.actions.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        Intrinsics.checkNotNullParameter(aVar, "failedAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.f0
            public final Object invoke() {
                return com.braze.triggers.managers.f.f(aVar);
            }
        }, 7, (Object) null);
        com.braze.triggers.utils.b bVar2 = ((com.braze.triggers.actions.g) aVar).d;
        if (bVar2 == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.q0
                public final Object invoke() {
                    return com.braze.triggers.managers.f.j();
                }
            }, 7, (Object) null);
            return;
        }
        final com.braze.triggers.actions.a aVar2 = (com.braze.triggers.actions.a) bVar2.a.poll();
        if (aVar2 == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.z0
                public final Object invoke() {
                    return com.braze.triggers.managers.f.k();
                }
            }, 7, (Object) null);
            return;
        }
        com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) aVar2;
        gVar.d = bVar2;
        Map mapA = this.g.a(aVar2);
        Intrinsics.checkNotNullParameter(mapA, "remoteAssetToLocalAssetPaths");
        ((com.braze.triggers.actions.h) aVar2).f = new HashMap(mapA);
        long j = ((i) bVar).b;
        com.braze.triggers.config.c cVar = gVar.b;
        long j2 = cVar.e;
        long millis = TimeUnit.SECONDS.toMillis(cVar.d);
        long j3 = j2 != -1 ? j2 + j : j + millis + q;
        if (j3 < DateTimeUtils.nowInMilliseconds()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.a1
                public final Object invoke() {
                    return com.braze.triggers.managers.f.g(aVar2);
                }
            }, 7, (Object) null);
            a(bVar, aVar2);
        } else {
            final long jMax = Math.max(0L, (millis + j) - DateTimeUtils.nowInMilliseconds());
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.b1
                public final Object invoke() {
                    return com.braze.triggers.managers.f.a(aVar2, jMax);
                }
            }, 7, (Object) null);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(jMax), null, new e(aVar2, this, bVar, j3, null), 2, null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j) {
        return "Performing fallback triggered action with id: <" + ((com.braze.triggers.actions.g) aVar).b() + "> with a delay: " + j + " ms";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(f fVar, c0 c0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(c0Var, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) fVar, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: fg.l0
            public final Object invoke() {
                return com.braze.triggers.managers.f.n();
            }
        }, 6, (Object) null);
        fVar.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.triggers.events.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.u0
            public final Object invoke() {
                return com.braze.triggers.managers.f.b(bVar);
            }
        }, 7, (Object) null);
        com.braze.triggers.actions.a aVarD = d(bVar);
        if (aVarD != null) {
            Intrinsics.checkNotNullParameter(bVar, "event");
            Intrinsics.checkNotNullParameter(aVarD, com.disney.wdpro.analytics.f.KEY_TRACK_ACTION);
            Map mapA = this.g.a(aVarD);
            Intrinsics.checkNotNullParameter(mapA, "remoteAssetToLocalAssetPaths");
            ((com.braze.triggers.actions.h) aVarD).f = new HashMap(mapA);
            com.braze.triggers.config.c cVar = ((com.braze.triggers.actions.g) aVarD).b;
            int i = cVar.e;
            long j = i != -1 ? ((i) bVar).b + ((long) i) : -1L;
            long millis = TimeUnit.SECONDS.toMillis(cVar.d);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(millis), null, new d(this, aVarD, bVar, j, millis, null), 2, null);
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
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: fg.v0
            public final Object invoke() {
                return com.braze.triggers.managers.f.c(bVar);
            }
        }, 7, (Object) null);
        com.braze.events.e eVar = this.d;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("externalEventMessenger");
            eVar = null;
        }
        String strA2 = bVar.a();
        Intrinsics.checkNotNullExpressionValue(strA2, "getTriggerEventType(...)");
        ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(strA2), NoMatchingTriggerEvent.class);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Found potential triggered action for incoming trigger event. Action id " + ((com.braze.triggers.actions.g) aVar).b() + ".";
    }

    public static final String a(com.braze.triggers.events.b bVar, Ref.ObjectRef objectRef) {
        String prettyPrintedString;
        i iVar = (i) bVar;
        if (iVar.b() != null) {
            prettyPrintedString = JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) iVar.b()).getKey());
        } else {
            prettyPrintedString = ResidentOffersDataFactory.EMPTY_STRING;
        }
        return StringsKt.trimIndent("\n     Found best triggered action for incoming trigger event " + prettyPrintedString + ".\n     Matched Action id: " + ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) objectRef.element)).b() + ".\n                ");
    }

    public static final String a(String str) {
        return "Failed to parse triggered action JSON:'" + str + "' from DataStore.";
    }

    public static final String a(Map map) {
        return "Successfully loaded " + map.size() + " triggered actions from DataStore";
    }

    public final boolean a() {
        com.braze.requests.framework.b bVar = (com.braze.requests.framework.b) this.o.e.get(m.V3_DATA);
        if (bVar == null || !(bVar instanceof com.braze.requests.framework.queue.c)) {
            return false;
        }
        ArrayList<com.braze.requests.framework.h> arrayList = ((com.braze.requests.framework.queue.c) bVar).e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (com.braze.requests.framework.h hVar : arrayList) {
            n nVar = hVar.a;
            if ((nVar instanceof com.braze.requests.f) && ((com.braze.requests.f) nVar).j.b() && hVar.d == com.braze.requests.framework.i.IN_FLIGHT) {
                return true;
            }
        }
        return false;
    }
}
