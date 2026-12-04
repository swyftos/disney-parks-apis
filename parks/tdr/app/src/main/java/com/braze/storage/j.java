package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.j;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f15196a;

    public j(Context context, String str, String str2) {
        kotlin.jvm.internal.t.f(context, "context");
        this.f15196a = new n1(context, str, str2);
    }

    public static final String a(String str, String str2) {
        return "Could not create BrazeEvent from [serialized event string=" + str + ", unique identifier=" + str2 + "] ... Deleting!";
    }

    public static final String c(com.braze.models.k kVar) {
        return "Adding event to storage with uid " + ((com.braze.models.outgoing.event.b) kVar).e();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Collection b() throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        Object linkedHashMap2;
        Map mapH2;
        hb.b bVarK2;
        String strB;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        n1 n1Var = this.f15196a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_STORAGE_MAP;
        DataStoreValueType type = dataStoreKey.getType();
        DataStoreValueType dataStoreValueType = DataStoreValueType.MAP;
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        Class cls4 = Boolean.TYPE;
        Class cls5 = Long.TYPE;
        String str = "null";
        String str2 = "null cannot be cast to non-null type kotlin.String";
        String str3 = "";
        if (type != dataStoreValueType) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = n1Var.readData(dataStoreKey, "");
                kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) data;
                if (Ua.s.i0(str4)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (Ua.s.i0(str4) || kotlin.jvm.internal.t.a(Ua.s.d1(str4).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(String.class);
                            if (kotlin.jvm.internal.t.a(dVarB, O.b(String.class))) {
                                U u4 = U.a;
                                bVarK = ib.a.k(ib.a.E(u4), ib.a.E(u4));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls5))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.C(kotlin.jvm.internal.w.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls4))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.w(kotlin.jvm.internal.d.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls3))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.B(kotlin.jvm.internal.s.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls2))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.z(kotlin.jvm.internal.l.a));
                            } else if (kotlin.jvm.internal.t.a(dVarB, O.b(cls))) {
                                bVarK = ib.a.k(ib.a.E(U.a), ib.a.A(kotlin.jvm.internal.m.a));
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) i.f15185a, 6, (Object) null);
                                mapH = M.h();
                            }
                            Object objA = mb.b.d.a(bVarK, str4);
                            kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                            mapH = (Map) objA;
                        } catch (Exception e5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.f(str4), 4, (Object) null);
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
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            final String str5 = (String) entry.getKey();
            final String str6 = (String) entry.getValue();
            try {
                com.braze.models.k kVarE = com.braze.models.outgoing.event.b.f14798g.e(str6, str5);
                if (kVarE != null) {
                    linkedHashSet.add(kVarE);
                }
            } catch (Exception e7) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.Priority priority = BrazeLogger.Priority.E;
                String str7 = str;
                Ka.a aVar = new Ka.a() { // from class: b3.A1
                    public final Object invoke() {
                        return j.a(str6, str5);
                    }
                };
                String str8 = str2;
                String str9 = str3;
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                Class cls6 = cls;
                Class cls7 = cls2;
                Class cls8 = cls3;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) e7, false, aVar, 4, (Object) null);
                n1 n1Var2 = this.f15196a;
                DataStoreKey dataStoreKey2 = DataStoreKey.EVENT_STORAGE_MAP;
                if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                    BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), priority, (Throwable) null, false, (Ka.a) new k0(dataStoreKey2), 12, (Object) null);
                    linkedHashMap2 = new LinkedHashMap();
                } else {
                    try {
                        Object data2 = n1Var2.readData(dataStoreKey2, str9);
                        kotlin.jvm.internal.t.d(data2, str8);
                        String str10 = (String) data2;
                        if (Ua.s.i0(str10)) {
                            linkedHashMap2 = new LinkedHashMap();
                        } else {
                            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                            if (Ua.s.i0(str10) || kotlin.jvm.internal.t.a(Ua.s.d1(str10).toString(), str7)) {
                                mapH2 = M.h();
                            } else {
                                try {
                                    Qa.d dVarB2 = O.b(String.class);
                                    if (kotlin.jvm.internal.t.a(dVarB2, O.b(String.class))) {
                                        U u5 = U.a;
                                        bVarK2 = ib.a.k(ib.a.E(u5), ib.a.E(u5));
                                    } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls5))) {
                                        bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.C(kotlin.jvm.internal.w.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls4))) {
                                        bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.w(kotlin.jvm.internal.d.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls8))) {
                                        bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.B(kotlin.jvm.internal.s.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls7))) {
                                        bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.z(kotlin.jvm.internal.l.a));
                                    } else if (kotlin.jvm.internal.t.a(dVarB2, O.b(cls6))) {
                                        bVarK2 = ib.a.k(ib.a.E(U.a), ib.a.A(kotlin.jvm.internal.m.a));
                                    } else {
                                        BrazeLogger.brazelog$default(brazeLogger, (Object) dataStoreUtils2, priority, (Throwable) null, false, (Ka.a) g.f15165a, 6, (Object) null);
                                        mapH2 = M.h();
                                    }
                                    Object objA2 = mb.b.d.a(bVarK2, str10);
                                    kotlin.jvm.internal.t.d(objA2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                                    mapH2 = (Map) objA2;
                                } catch (Exception e8) {
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new com.braze.support.f(str10), 4, (Object) null);
                                    mapH2 = M.h();
                                }
                            }
                            Map mapU2 = M.u(mapH2);
                            kotlin.jvm.internal.t.d(mapU2, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                            linkedHashMap2 = V.d(mapU2);
                        }
                    } catch (Exception e9) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) new l0(dataStoreKey2), 8, (Object) null);
                        linkedHashMap2 = new LinkedHashMap();
                    }
                }
                Object obj = linkedHashMap2;
                V.d(obj).remove(str5);
                n1 n1Var3 = this.f15196a;
                DataStoreKey dataStoreKey3 = DataStoreKey.EVENT_STORAGE_MAP;
                if (dataStoreKey3.getType() != DataStoreValueType.MAP) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey3), 12, (Object) null);
                } else {
                    try {
                        DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                        try {
                            mb.b.a aVar2 = mb.b.d;
                            aVar2.d();
                            W0 w4 = W0.a;
                            strB = aVar2.b(new lb.b0(w4, w4), obj);
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                            strB = (!(obj instanceof Map) && (obj instanceof List)) ? "[]" : "{}";
                        }
                        n1Var3.writeData(dataStoreKey3, strB);
                    } catch (Exception e11) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new r0(dataStoreKey3), 8, (Object) null);
                    }
                }
                str = str7;
                str2 = str8;
                str3 = str9;
                linkedHashSet = linkedHashSet2;
                cls = cls6;
                cls2 = cls7;
                cls3 = cls8;
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Exception exc;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(kVar, "event");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.B1
            public final Object invoke() {
                return j.c(kVar);
            }
        }, 7, (Object) null);
        n1 n1Var = this.f15196a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = n1Var.readData(dataStoreKey, "");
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
                                    BrazeLogger.brazelog$default(brazeLogger, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) f.f15157a, 6, (Object) null);
                                    try {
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
                                dataStoreUtils = dataStoreUtils;
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) exc, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                                mapH = M.h();
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                    }
                    Map mapU = M.u(mapH);
                    kotlin.jvm.internal.t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = V.d(mapU);
                }
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
        linkedHashMap.put(bVar.e(), bVar.a());
        n1 n1Var2 = this.f15196a;
        DataStoreKey dataStoreKey2 = DataStoreKey.EVENT_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                W0 w4 = W0.a;
                strB = aVar.b(new lb.b0(w4, w4), linkedHashMap);
            } catch (Exception e9) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            n1Var2.writeData(dataStoreKey2, strB);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(Set set) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(set, "events");
        n1 n1Var = this.f15196a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = n1Var.readData(dataStoreKey, "");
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) h.f15177a, 6, (Object) null);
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
        Map map = linkedHashMap;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            final String strE = ((com.braze.models.outgoing.event.b) ((com.braze.models.k) it.next())).e();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.C1
                public final Object invoke() {
                    return j.a(strE);
                }
            }, 7, (Object) null);
            map.remove(strE);
        }
        n1 n1Var2 = this.f15196a;
        DataStoreKey dataStoreKey2 = DataStoreKey.EVENT_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                W0 w4 = W0.a;
                strB = aVar.b(new lb.b0(w4, w4), map);
            } catch (Exception e7) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            n1Var2.writeData(dataStoreKey2, strB);
        } catch (Exception e8) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
        }
    }

    public static final String a(String str) {
        return "Deleting event from storage with uid " + str;
    }
}
