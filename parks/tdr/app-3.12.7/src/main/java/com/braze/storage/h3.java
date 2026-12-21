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
import org.json.JSONException;
import org.json.JSONObject;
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
import p157lb.C4458b0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3 f24662a;

    public h3(Context context, String userId, String apiKey) {
        C4448t.f(context, "context");
        C4448t.f(userId, "userId");
        C4448t.f(apiKey, "apiKey");
        this.f24662a = new d3(context, userId, apiKey);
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

    public final com.braze.models.p c() {
        Map linkedHashMap;
        Map mapH;
        p104hb.b bVarK;
        String str = "";
        d3 d3Var = this.f24662a;
        DataStoreKey dataStoreKey = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (!d3Var.contains(dataStoreKey)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.r1
                @Override // Ka.a
                public final Object invoke() {
                    return h3.a();
                }
            }, 7, (Object) null);
            return null;
        }
        try {
            String string = this.f24662a.readString(dataStoreKey, "");
            d3 d3Var2 = this.f24662a;
            DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey2), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = d3Var2.readData(dataStoreKey2, "");
                    C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) data;
                    if (Ua.s.i0(str2)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str2) || C4448t.a(Ua.s.d1(str2).toString(), "null")) {
                            mapH = M.h();
                        } else {
                            try {
                                Qa.d dVarB = O.b(String.class);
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) f3.f24642a, 6, (Object) null);
                                    mapH = M.h();
                                }
                                Object objA = AbstractC4557b.INSTANCE.a(bVarK, str2);
                                C4448t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                                mapH = (Map) objA;
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.f(str2), 4, (Object) null);
                                mapH = M.h();
                            }
                        }
                        Map mapU = M.u(mapH);
                        C4448t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                        linkedHashMap = V.d(mapU);
                    }
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new l0(dataStoreKey2), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            String str3 = (String) linkedHashMap.get(string);
            if (str3 != null) {
                str = str3;
            }
            return new com.braze.models.p(new JSONObject(str));
        } catch (JSONException e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e12, false, new Ka.a() { // from class: a3.s1
                @Override // Ka.a
                public final Object invoke() {
                    return h3.b();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public final void a(com.braze.models.p session) throws InterruptedException {
        Map linkedHashMap;
        Map mapH;
        p104hb.b bVarK;
        String strB;
        C4448t.f(session, "session");
        String string = session.f().toString();
        JSONObject key = session.getKey();
        a(key);
        d3 d3Var = this.f24662a;
        DataStoreKey dataStoreKey = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = d3Var.readData(dataStoreKey, "");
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
                            Qa.d dVarB = O.b(String.class);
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) g3.f24654a, 6, (Object) null);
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
        Map mapU2 = M.u(linkedHashMap);
        mapU2.put(string, key.toString());
        d3 d3Var2 = this.f24662a;
        DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                    companion.getSerializersModule();
                    W0 w10 = W0.f47548a;
                    strB = companion.b(new C4458b0(w10, w10), mapU2);
                } catch (Exception e12) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e12, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                    strB = "{}";
                }
                d3Var2.writeData(dataStoreKey2, strB);
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e13, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
            }
        }
        if (!session.h()) {
            this.f24662a.writeData(DataStoreKey.CURRENT_OPEN_SESSION_ID, string);
            return;
        }
        d3 d3Var3 = this.f24662a;
        DataStoreKey dataStoreKey3 = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (C4448t.a(d3Var3.readString(dataStoreKey3, ""), string)) {
            this.f24662a.clearData(dataStoreKey3);
        }
    }

    public final void a(String sessionId) throws InterruptedException {
        Map linkedHashMap;
        Map mapH;
        p104hb.b bVarK;
        String strB;
        C4448t.f(sessionId, "sessionId");
        d3 d3Var = this.f24662a;
        DataStoreKey dataStoreKey = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = d3Var.readData(dataStoreKey, "");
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
                            Qa.d dVarB = O.b(String.class);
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) e3.f24634a, 6, (Object) null);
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
        Map mapU2 = M.u(linkedHashMap);
        mapU2.remove(sessionId);
        d3 d3Var2 = this.f24662a;
        DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                    companion.getSerializersModule();
                    W0 w10 = W0.f47548a;
                    strB = companion.b(new C4458b0(w10, w10), mapU2);
                } catch (Exception e12) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e12, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                    strB = "{}";
                }
                d3Var2.writeData(dataStoreKey2, strB);
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e13, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
            }
        }
        d3 d3Var3 = this.f24662a;
        DataStoreKey dataStoreKey3 = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (C4448t.a(sessionId, d3Var3.readString(dataStoreKey3, null))) {
            this.f24662a.clearData(dataStoreKey3);
        }
    }

    public final void a(JSONObject jsonObject) {
        C4448t.f(jsonObject, "jsonObject");
        if (jsonObject.has("end_time")) {
            return;
        }
        try {
            jsonObject.put("end_time", DateTimeUtils.nowInSecondsPrecise());
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.t1
                @Override // Ka.a
                public final Object invoke() {
                    return h3.d();
                }
            }, 4, (Object) null);
        }
    }
}
