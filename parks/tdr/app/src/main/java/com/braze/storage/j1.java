package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j1 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b1 f15197b = new b1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f15198c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gb.a f15199a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Context context) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        this.f15199a = gb.g.b(false, 1, (Object) null);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(new p118y0.a(getContext(), "persistent.com.braze.requests.metadata.last_req_at", null, null, new c1(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15198c;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "persistent.com.braze.endpoint_metadata";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long a(String str) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        kotlin.jvm.internal.t.f(str, "key");
        DataStoreKey dataStoreKey = DataStoreKey.ENDPOINT_LAST_REQUEST_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = readData(dataStoreKey, "");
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) e1.f15154a, 6, (Object) null);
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        Long l5 = (Long) linkedHashMap.get(str);
        if (l5 != null) {
            return l5.longValue();
        }
        return 0L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long a(String str, long j5) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        kotlin.jvm.internal.t.f(str, "key");
        DataStoreKey dataStoreKey = DataStoreKey.ENDPOINT_ATTEMPT_COUNT_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = readData(dataStoreKey, "");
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) d1.f15140a, 6, (Object) null);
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        Long l5 = (Long) linkedHashMap.get(str);
        return l5 != null ? l5.longValue() : j5;
    }
}
