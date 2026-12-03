package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.h2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;
import org.json.JSONException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f14730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f14731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2 f14732c;

    public v0(Context context, String str) {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f14730a = reentrantLock;
        ArrayList arrayList = new ArrayList();
        this.f14731b = arrayList;
        h2 h2Var = new h2(context, str);
        this.f14732c = h2Var;
        reentrantLock.lock();
        try {
            arrayList.clear();
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = h2Var.readData(dataStoreKey, "");
                    kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) data;
                    if (Ua.s.i0(str2)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str2) || kotlin.jvm.internal.t.a(Ua.s.d1(str2).toString(), "null")) {
                            mapH = M.h();
                        } else {
                            try {
                                Qa.d dVarB = O.b(Long.class);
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) s0.f14721a, 6, (Object) null);
                                    mapH = M.h();
                                }
                                Object objA = mb.b.d.a(bVarK, str2);
                                kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                                mapH = (Map) objA;
                            } catch (Exception e5) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.f(str2), 4, (Object) null);
                                mapH = M.h();
                            }
                        }
                        Map mapU = M.u(mapH);
                        kotlin.jvm.internal.t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                        linkedHashMap = V.d(mapU);
                    }
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new com.braze.storage.l0(dataStoreKey), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                this.f14731b.add(new com.braze.models.push.a((String) entry.getKey(), ((Number) entry.getValue()).longValue()));
            }
            G g5 = G.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String a(List list) {
        return "Re-adding PDEs to storage: " + list;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(final ArrayList arrayList) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(arrayList, "events");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.m3
            public final Object invoke() {
                return com.braze.managers.v0.a(arrayList);
            }
        }, 7, (Object) null);
        ReentrantLock reentrantLock = this.f14730a;
        reentrantLock.lock();
        try {
            this.f14731b.addAll(arrayList);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(final String str) {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(str, "pushCampaignId");
        ReentrantLock reentrantLock = this.f14730a;
        reentrantLock.lock();
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.o3
                public final Object invoke() {
                    return com.braze.managers.v0.b(str);
                }
            }, 7, (Object) null);
            long jNowInSeconds = DateTimeUtils.nowInSeconds();
            h2 h2Var = this.f14732c;
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = h2Var.readData(dataStoreKey, "");
                    kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) data;
                    if (Ua.s.i0(str2)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str2) || kotlin.jvm.internal.t.a(Ua.s.d1(str2).toString(), "null")) {
                            mapH = M.h();
                        } else {
                            try {
                                Qa.d dVarB = O.b(Long.class);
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
                                    try {
                                        BrazeLogger.brazelog$default(brazeLogger, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) t0.f14725a, 6, (Object) null);
                                        mapH = M.h();
                                    } catch (Exception e5) {
                                        e = e5;
                                        dataStoreUtils = dataStoreUtils;
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e, false, (Ka.a) new com.braze.support.f(str2), 4, (Object) null);
                                        mapH = M.h();
                                    }
                                }
                                Object objA = mb.b.d.a(bVarK, str2);
                                kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                                mapH = (Map) objA;
                            } catch (Exception e6) {
                                e = e6;
                            }
                        }
                        Map mapU = M.u(mapH);
                        kotlin.jvm.internal.t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                        linkedHashMap = V.d(mapU);
                    }
                } catch (Exception e7) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) new com.braze.storage.l0(dataStoreKey), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            linkedHashMap.put(str, Long.valueOf(jNowInSeconds));
            h2 h2Var2 = this.f14732c;
            DataStoreKey dataStoreKey2 = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar = mb.b.d;
                        aVar.d();
                        strB = aVar.b(new lb.b0(W0.a, lb.h0.a), linkedHashMap);
                    } catch (Exception e8) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB = "{}";
                    }
                    h2Var2.writeData(dataStoreKey2, strB);
                } catch (Exception e9) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) new com.braze.storage.r0(dataStoreKey2), 8, (Object) null);
                }
            }
            this.f14731b.add(new com.braze.models.push.a(str, jNowInSeconds));
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String b(String str) {
        return "Adding push campaign to storage with uid " + str;
    }

    public final void a(ArrayList arrayList) {
        Map linkedHashMap;
        DataStoreUtils dataStoreUtils;
        Exception exc;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(arrayList, "events");
        ReentrantLock reentrantLock = this.f14730a;
        reentrantLock.lock();
        try {
            h2 h2Var = this.f14732c;
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = h2Var.readData(dataStoreKey, "");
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
                                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) u0.f14727a, 6, (Object) null);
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
            Map map = linkedHashMap;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final com.braze.models.push.a aVar = (com.braze.models.push.a) it.next();
                v0 v0Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) v0Var, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.n3
                    public final Object invoke() {
                        return com.braze.managers.v0.a(aVar);
                    }
                }, 7, (Object) null);
                map.remove(aVar.f());
                this = v0Var;
            }
            v0 v0Var2 = this;
            h2 h2Var2 = v0Var2.f14732c;
            DataStoreKey dataStoreKey2 = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar2 = mb.b.d;
                        aVar2.d();
                        strB = aVar2.b(new lb.b0(W0.a, lb.h0.a), map);
                    } catch (Exception e9) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
                    }
                    h2Var2.writeData(dataStoreKey2, strB);
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.storage.r0(dataStoreKey2), 8, (Object) null);
                }
            }
            v0Var2.f14731b.removeAll(arrayList);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String a(com.braze.models.push.a aVar) throws JSONException {
        return "Clearing PDE from storage with uid " + aVar.f();
    }
}
