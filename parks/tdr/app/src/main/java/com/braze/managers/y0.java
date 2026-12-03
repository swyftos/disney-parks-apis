package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.IEventSubscriber;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.b3;
import com.braze.storage.o2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3 f14758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o2 f14759b;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public y0(Context context, String str, String str2, com.braze.events.d dVar, b3 b3Var) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        kotlin.jvm.internal.t.f(dVar, "internalEventPublisher");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        this.f14758a = b3Var;
        this.f14759b = new o2(context, str2, str);
        dVar.c(com.braze.events.internal.p.class, new IEventSubscriber() { // from class: M2.T3
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.y0.a(this.f2881a, (com.braze.events.internal.p) obj);
            }
        });
        c();
    }

    public static final void a(y0 y0Var, com.braze.events.internal.p pVar) {
        kotlin.jvm.internal.t.f(pVar, "it");
        y0Var.f14759b.writeData(DataStoreKey.PUSH_MAX_LAST_UPDATE, Long.valueOf(pVar.f14483a));
    }

    public static final String b(String str) {
        return "Adding push campaign to storage with uid " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c() throws NoWhenBranchMatchedException {
        String strB;
        long jNowInSeconds = DateTimeUtils.nowInSeconds() - TimeUnit.DAYS.toSeconds(45L);
        final List listA = a();
        final ArrayList<w0> arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((w0) obj).b() >= jNowInSeconds) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != listA.size()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.U3
                public final Object invoke() {
                    return com.braze.managers.y0.a(listA, arrayList);
                }
            }, 7, (Object) null);
            LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(kotlin.collections.q.v(arrayList, 10)), 16));
            for (w0 w0Var : arrayList) {
                za.q qVarA = za.w.a(w0Var.a(), Long.valueOf(w0Var.b()));
                linkedHashMap.put(qVarA.c(), qVarA.d());
            }
            if (linkedHashMap.isEmpty()) {
                this.f14759b.clearData(DataStoreKey.PUSH_MAX_CAMPAIGNS);
                return;
            }
            o2 o2Var = this.f14759b;
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_MAX_CAMPAIGNS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey), 12, (Object) null);
                return;
            }
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    strB = aVar.b(new lb.b0(W0.a, lb.h0.a), linkedHashMap);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = "{}";
                }
                o2Var.writeData(dataStoreKey, strB);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new com.braze.storage.r0(dataStoreKey), 8, (Object) null);
            }
        }
    }

    public static final String b(String str, long j5) {
        return "Adding push campaign to storage with uid " + str + " and time " + j5;
    }

    public static final String b() {
        return "Error reading push max campaign data from DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "pushCampaign");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.W3
            public final Object invoke() {
                return com.braze.managers.y0.b(str);
            }
        }, 7, (Object) null);
        if (Ua.s.i0(str)) {
            return;
        }
        a(str, DateTimeUtils.nowInSeconds());
    }

    public static final String a(List list, List list2) {
        return "Pruning " + (list.size() - list2.size()) + " expired campaigns";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, final long j5) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(str, "pushCampaign");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.X3
            public final Object invoke() {
                return com.braze.managers.y0.b(str, j5);
            }
        }, 7, (Object) null);
        List<w0> listA = a();
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(kotlin.collections.q.v(listA, 10)), 16));
        for (w0 w0Var : listA) {
            za.q qVarA = za.w.a(w0Var.a(), Long.valueOf(w0Var.b()));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        Map mapU = M.u(linkedHashMap);
        mapU.put(str, Long.valueOf(j5));
        o2 o2Var = this.f14759b;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_MAX_CAMPAIGNS;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.h0.a), mapU);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            o2Var.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new com.braze.storage.r0(dataStoreKey), 8, (Object) null);
        }
    }

    public final List a() {
        Map linkedHashMap;
        DataStoreUtils dataStoreUtils;
        Exception exc;
        Map mapH;
        hb.b bVarK;
        try {
            o2 o2Var = this.f14759b;
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_MAX_CAMPAIGNS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = o2Var.readData(dataStoreKey, "");
                    kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) data;
                    if (Ua.s.i0(str)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str) || kotlin.jvm.internal.t.a(Ua.s.d1(str).toString(), "null")) {
                            mapH = M.h();
                        } else {
                            try {
                                Qa.d dVarB = O.b(Long.class);
                                try {
                                    if (kotlin.jvm.internal.t.a(dVarB, O.b(String.class))) {
                                        U u4 = U.a;
                                        bVarK = ib.a.k(ib.a.E(u4), ib.a.E(u4));
                                    } else if (kotlin.jvm.internal.t.a(dVarB, O.b(Long.TYPE))) {
                                        bVarK = ib.a.k(ib.a.E(U.a), ib.a.C(kotlin.jvm.internal.w.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB, O.b(Boolean.TYPE))) {
                                        bVarK = ib.a.k(ib.a.E(U.a), ib.a.w(kotlin.jvm.internal.d.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB, O.b(Integer.TYPE))) {
                                        bVarK = ib.a.k(ib.a.E(U.a), ib.a.B(kotlin.jvm.internal.s.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB, O.b(Double.TYPE))) {
                                        bVarK = ib.a.k(ib.a.E(U.a), ib.a.z(kotlin.jvm.internal.l.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB, O.b(Float.TYPE))) {
                                        bVarK = ib.a.k(ib.a.E(U.a), ib.a.A(kotlin.jvm.internal.m.a));
                                    } else {
                                        dataStoreUtils = dataStoreUtils2;
                                        try {
                                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) x0.f14756a, 6, (Object) null);
                                            mapH = M.h();
                                        } catch (Exception e5) {
                                            e = e5;
                                            exc = e;
                                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) exc, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                                            mapH = M.h();
                                        }
                                    }
                                    Object objA = mb.b.d.a(bVarK, str);
                                    kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                                    mapH = (Map) objA;
                                } catch (Exception e6) {
                                    exc = e6;
                                    dataStoreUtils = dataStoreUtils2;
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) exc, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                                    mapH = M.h();
                                }
                            } catch (Exception e7) {
                                e = e7;
                                dataStoreUtils = dataStoreUtils2;
                            }
                        }
                        Map mapU = M.u(mapH);
                        kotlin.jvm.internal.t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                        linkedHashMap = V.d(mapU);
                    }
                } catch (Exception e8) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new com.braze.storage.l0(dataStoreKey), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new w0((String) entry.getKey(), ((Number) entry.getValue()).longValue()));
            }
            return arrayList;
        } catch (Exception e9) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e9, false, new Ka.a() { // from class: M2.V3
                public final Object invoke() {
                    return com.braze.managers.y0.b();
                }
            }, 4, (Object) null);
            return kotlin.collections.q.k();
        }
    }
}
