package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.h3;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3 f15184a;

    public h3(Context context, String str, String str2) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "userId");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15184a = new d3(context, str, str2);
    }

    public static final String a() {
        return "No stored open session in storage.";
    }

    public static final String b() {
        return "Could not create new mutable session for open session.";
    }

    public static final String d() {
        return "Failed to set end time to now for session json data";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.models.p c() throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String str = "";
        d3 d3Var = this.f15184a;
        DataStoreKey dataStoreKey = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (!d3Var.contains(dataStoreKey)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.r1
                public final Object invoke() {
                    return h3.a();
                }
            }, 7, (Object) null);
            return null;
        }
        try {
            String string = this.f15184a.readString(dataStoreKey, "");
            d3 d3Var2 = this.f15184a;
            DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey2), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = d3Var2.readData(dataStoreKey2, "");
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
                                Qa.d dVarB = O.b(String.class);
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) f3.f15164a, 6, (Object) null);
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
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new l0(dataStoreKey2), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            String str3 = (String) linkedHashMap.get(string);
            if (str3 != null) {
                str = str3;
            }
            return new com.braze.models.p(new JSONObject(str));
        } catch (JSONException e7) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: b3.s1
                public final Object invoke() {
                    return h3.b();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public final void a(com.braze.models.p pVar) {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(pVar, "session");
        String string = pVar.f().toString();
        JSONObject key = pVar.getKey();
        a(key);
        d3 d3Var = this.f15184a;
        DataStoreKey dataStoreKey = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = d3Var.readData(dataStoreKey, "");
                kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (Ua.s.i0(str)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str) || kotlin.jvm.internal.t.a(Ua.s.d1(str).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(String.class);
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) g3.f15176a, 6, (Object) null);
                                mapH = M.h();
                            }
                            Object objA = mb.b.d.a(bVarK, str);
                            kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH = (Map) objA;
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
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
        Map mapU2 = M.u(linkedHashMap);
        mapU2.put(string, key.toString());
        d3 d3Var2 = this.f15184a;
        DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    W0 w4 = W0.a;
                    strB = aVar.b(new lb.b0(w4, w4), mapU2);
                } catch (Exception e7) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = "{}";
                }
                d3Var2.writeData(dataStoreKey2, strB);
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
            }
        }
        if (!pVar.h()) {
            this.f15184a.writeData(DataStoreKey.CURRENT_OPEN_SESSION_ID, string);
            return;
        }
        d3 d3Var3 = this.f15184a;
        DataStoreKey dataStoreKey3 = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (kotlin.jvm.internal.t.a(d3Var3.readString(dataStoreKey3, ""), string)) {
            this.f15184a.clearData(dataStoreKey3);
        }
    }

    public final void a(String str) {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(str, "sessionId");
        d3 d3Var = this.f15184a;
        DataStoreKey dataStoreKey = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = d3Var.readData(dataStoreKey, "");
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
                            Qa.d dVarB = O.b(String.class);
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) e3.f15156a, 6, (Object) null);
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
        Map mapU2 = M.u(linkedHashMap);
        mapU2.remove(str);
        d3 d3Var2 = this.f15184a;
        DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    W0 w4 = W0.a;
                    strB = aVar.b(new lb.b0(w4, w4), mapU2);
                } catch (Exception e7) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = "{}";
                }
                d3Var2.writeData(dataStoreKey2, strB);
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
            }
        }
        d3 d3Var3 = this.f15184a;
        DataStoreKey dataStoreKey3 = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (kotlin.jvm.internal.t.a(str, d3Var3.readString(dataStoreKey3, null))) {
            this.f15184a.clearData(dataStoreKey3);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(jSONObject, "jsonObject");
        if (jSONObject.has("end_time")) {
            return;
        }
        try {
            jSONObject.put("end_time", DateTimeUtils.nowInSecondsPrecise());
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.t1
                public final Object invoke() {
                    return h3.d();
                }
            }, 4, (Object) null);
        }
    }
}
