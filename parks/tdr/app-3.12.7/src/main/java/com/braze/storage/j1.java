package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4433d;
import p144kotlin.jvm.internal.C4441l;
import p144kotlin.jvm.internal.C4442m;
import p144kotlin.jvm.internal.C4447s;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.C4451w;
import p144kotlin.jvm.internal.O;
import p144kotlin.jvm.internal.U;
import p144kotlin.jvm.internal.V;
import p170mb.AbstractC4557b;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j1 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b1 f24675b = new b1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f24676c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p091gb.a f24677a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Context context) {
        super(context);
        C4448t.f(context, "context");
        this.f24677a = p091gb.g.b(false, 1, null);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(new p301x0.a(getContext(), "persistent.com.braze.requests.metadata.last_req_at", null, null, new c1(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24676c;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "persistent.com.braze.endpoint_metadata";
    }

    public final long a(String key) {
        Map linkedHashMap;
        Map mapH;
        p104hb.b bVarK;
        C4448t.f(key, "key");
        DataStoreKey dataStoreKey = DataStoreKey.ENDPOINT_LAST_REQUEST_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = readData(dataStoreKey, "");
                C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || C4448t.a(Ua.s.d1(str).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(Long.class);
                            if (C4448t.a(dVarB, O.b(String.class))) {
                                U u10 = U.f47262a;
                                bVarK = p117ib.a.k(p117ib.a.E(u10), p117ib.a.E(u10));
                            } else if (C4448t.a(dVarB, O.b(Long.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.C(C4451w.f47294a));
                            } else if (C4448t.a(dVarB, O.b(Boolean.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.w(C4433d.f47279a));
                            } else if (C4448t.a(dVarB, O.b(Integer.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.B(C4447s.f47293a));
                            } else if (C4448t.a(dVarB, O.b(Double.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.z(C4441l.f47291a));
                            } else if (C4448t.a(dVarB, O.b(Float.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.A(C4442m.f47292a));
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) e1.f24632a, 6, (Object) null);
                                mapH = M.h();
                            }
                            Object objA = AbstractC4557b.INSTANCE.a(bVarK, str);
                            C4448t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH = (Map) objA;
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                            mapH = M.h();
                        }
                    }
                    Map mapU = M.u(mapH);
                    C4448t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = V.d(mapU);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        Long l10 = (Long) linkedHashMap.get(key);
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }

    public final long a(String key, long j10) {
        Map linkedHashMap;
        Map mapH;
        p104hb.b bVarK;
        C4448t.f(key, "key");
        DataStoreKey dataStoreKey = DataStoreKey.ENDPOINT_ATTEMPT_COUNT_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = readData(dataStoreKey, "");
                C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || C4448t.a(Ua.s.d1(str).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(Long.class);
                            if (C4448t.a(dVarB, O.b(String.class))) {
                                U u10 = U.f47262a;
                                bVarK = p117ib.a.k(p117ib.a.E(u10), p117ib.a.E(u10));
                            } else if (C4448t.a(dVarB, O.b(Long.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.C(C4451w.f47294a));
                            } else if (C4448t.a(dVarB, O.b(Boolean.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.w(C4433d.f47279a));
                            } else if (C4448t.a(dVarB, O.b(Integer.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.B(C4447s.f47293a));
                            } else if (C4448t.a(dVarB, O.b(Double.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.z(C4441l.f47291a));
                            } else if (C4448t.a(dVarB, O.b(Float.TYPE))) {
                                bVarK = p117ib.a.k(p117ib.a.E(U.f47262a), p117ib.a.A(C4442m.f47292a));
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) d1.f24618a, 6, (Object) null);
                                mapH = M.h();
                            }
                            Object objA = AbstractC4557b.INSTANCE.a(bVarK, str);
                            C4448t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH = (Map) objA;
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                            mapH = M.h();
                        }
                    }
                    Map mapU = M.u(mapH);
                    C4448t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = V.d(mapU);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        Long l10 = (Long) linkedHashMap.get(key);
        return l10 != null ? l10.longValue() : j10;
    }
}
