package com.braze.triggers.managers;

import Ua.s;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.k0;
import com.braze.storage.l0;
import com.braze.storage.m3;
import com.braze.storage.q0;
import com.braze.storage.r0;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.support.i;
import com.braze.triggers.managers.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.collections.q;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import lb.W0;
import lb.b0;
import lb.h0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m3 f15483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f15484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f15485c;

    public h(m3 m3Var) {
        t.f(m3Var, "triggerDataStoreProvider");
        this.f15483a = m3Var;
        this.f15484b = a();
        this.f15485c = new LinkedHashMap();
    }

    public static final String b(String str) {
        return "Deleting outdated triggered action id " + str + " from stored re-eligibility list.";
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return "Triggered action id " + ((com.braze.triggers.actions.g) aVar).c() + " no longer eligible due to having been triggered in the past and is only eligible once.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final com.braze.triggers.actions.g gVar) throws NoWhenBranchMatchedException {
        t.f(gVar, "triggeredAction");
        final com.braze.triggers.config.b bVar = gVar.f15399b.f15428f;
        if (bVar.f15422a == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.t0
                public final Object invoke() {
                    return h.a(gVar);
                }
            }, 7, (Object) null);
            return true;
        }
        if (!this.f15484b.containsKey(gVar.f15398a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.u0
                public final Object invoke() {
                    return h.b(gVar);
                }
            }, 7, (Object) null);
            return true;
        }
        if (bVar.e()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.j0
                public final Object invoke() {
                    return h.c(gVar);
                }
            }, 7, (Object) null);
            return false;
        }
        Long l5 = (Long) this.f15484b.get(gVar.f15398a);
        final long jLongValue = l5 != null ? l5.longValue() : 0L;
        long jNowInSeconds = DateTimeUtils.nowInSeconds() + ((long) gVar.f15399b.f15426d);
        Integer numD = bVar.d();
        if (jNowInSeconds >= ((long) (numD != null ? numD.intValue() : 0)) + jLongValue) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.k0
                public final Object invoke() {
                    return h.b(jLongValue, bVar);
                }
            }, 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.l0
            public final Object invoke() {
                return h.a(jLongValue, bVar);
            }
        }, 7, (Object) null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(com.braze.triggers.actions.a aVar) throws NoWhenBranchMatchedException {
        String strB;
        t.f(aVar, "triggeredAction");
        final com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) aVar;
        if (gVar.d().e().e()) {
            this.f15484b.remove(gVar.c());
        } else {
            Long l5 = (Long) this.f15485c.get(gVar.c());
            final long jLongValue = l5 != null ? l5.longValue() : 0L;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.o0
                public final Object invoke() {
                    return h.b(gVar, jLongValue);
                }
            }, 7, (Object) null);
            this.f15484b.put(gVar.c(), Long.valueOf(jLongValue));
        }
        m3 m3Var = this.f15483a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        Map map = this.f15484b;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar2 = mb.b.d;
                aVar2.d();
                strB = aVar2.b(new b0(W0.a, h0.a), map);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) i.f15367a, 4, (Object) null);
                strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            m3Var.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String b(com.braze.triggers.actions.a aVar) {
        return "Triggered action id " + ((com.braze.triggers.actions.g) aVar).c() + " always eligible via never having been triggered. Returning true for eligibility status";
    }

    public static final String c(String str) {
        return "Retrieving triggered action id " + str + " eligibility information from DataStore.";
    }

    public static final String b(long j5, com.braze.triggers.config.a aVar) {
        return "Trigger action is re-eligible for display since " + (DateTimeUtils.nowInSeconds() - j5) + " seconds have passed since the last time it was triggered (minimum interval: " + ((com.braze.triggers.config.b) aVar).d() + ").";
    }

    public static final String b(com.braze.triggers.actions.a aVar, long j5) {
        return "Resetting re-eligibility for action Id " + ((com.braze.triggers.actions.g) aVar).c() + " to " + j5;
    }

    public static final String b(Map map) {
        return "Retrieved " + map.size() + " trigger re-eligibility entries from DataStore";
    }

    public static final String b() {
        return "No trigger re-eligibility information found in DataStore";
    }

    public static final String a(String str) {
        return "Retaining triggered action " + str + " in re-eligibility list.";
    }

    public static final String a(Map map) {
        return "Successfully updated re-eligibility map in DataStore with " + map.size() + " entries";
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return "Triggered action id " + ((com.braze.triggers.actions.g) aVar).c() + " always eligible via configuration. Returning true for eligibility status";
    }

    public static final String a(long j5, com.braze.triggers.config.a aVar) {
        return "Trigger action is not re-eligible for display since only " + (DateTimeUtils.nowInSeconds() - j5) + " seconds have passed since the last time it was triggered (minimum interval: " + ((com.braze.triggers.config.b) aVar).d() + ").";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.triggers.actions.h hVar, final long j5) throws NoWhenBranchMatchedException {
        String strB;
        t.f(hVar, "triggeredAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.p0
            public final Object invoke() {
                return h.a(hVar, j5);
            }
        }, 7, (Object) null);
        LinkedHashMap linkedHashMap = this.f15485c;
        String strC = hVar.c();
        Long l5 = (Long) this.f15484b.get(hVar.c());
        linkedHashMap.put(strC, Long.valueOf(l5 != null ? l5.longValue() : 0L));
        this.f15484b.put(hVar.c(), Long.valueOf(j5));
        m3 m3Var = this.f15483a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        Map map = this.f15484b;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new b0(W0.a, h0.a), map);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) i.f15367a, 4, (Object) null);
                strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            m3Var.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j5) {
        return "Updating re-eligibility for action Id " + ((com.braze.triggers.actions.g) aVar).c() + " to time " + j5 + ".";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Map a() throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        DataStoreUtils dataStoreUtils;
        Exception exc;
        Map mapH;
        hb.b bVarK;
        m3 m3Var = this.f15483a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = m3Var.readData(dataStoreKey, "");
                t.d(data, "null cannot be cast to non-null type kotlin.String");
                String str = (String) data;
                if (s.i0(str)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (s.i0(str) || t.a(s.d1(str).toString(), "null")) {
                        mapH = M.h();
                    } else {
                        try {
                            Qa.d dVarB = O.b(Long.class);
                            try {
                                if (t.a(dVarB, O.b(String.class))) {
                                    U u4 = U.a;
                                    bVarK = ib.a.k(ib.a.E(u4), ib.a.E(u4));
                                } else if (t.a(dVarB, O.b(Long.TYPE))) {
                                    bVarK = ib.a.k(ib.a.E(U.a), ib.a.C(w.a));
                                } else if (t.a(dVarB, O.b(Boolean.TYPE))) {
                                    bVarK = ib.a.k(ib.a.E(U.a), ib.a.w(kotlin.jvm.internal.d.a));
                                } else if (t.a(dVarB, O.b(Integer.TYPE))) {
                                    bVarK = ib.a.k(ib.a.E(U.a), ib.a.B(kotlin.jvm.internal.s.a));
                                } else if (t.a(dVarB, O.b(Double.TYPE))) {
                                    bVarK = ib.a.k(ib.a.E(U.a), ib.a.z(l.a));
                                } else if (t.a(dVarB, O.b(Float.TYPE))) {
                                    bVarK = ib.a.k(ib.a.E(U.a), ib.a.A(m.a));
                                } else {
                                    dataStoreUtils = dataStoreUtils2;
                                    try {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) g.f15482a, 6, (Object) null);
                                        mapH = M.h();
                                    } catch (Exception e5) {
                                        e = e5;
                                        exc = e;
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) exc, false, (Ka.a) new com.braze.support.f(str), 4, (Object) null);
                                        mapH = M.h();
                                    }
                                }
                                Object objA = mb.b.d.a(bVarK, str);
                                t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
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
                    t.d(mapU, "null cannot be cast to non-null type kotlin.collections.MutableMap<K of com.braze.storage.DataStoreProvider.readMap, V of com.braze.storage.DataStoreProvider.readMap>");
                    linkedHashMap = V.d(mapU);
                }
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        final Map map = linkedHashMap;
        if (!map.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.i0
                public final Object invoke() {
                    return h.b(map);
                }
            }, 7, (Object) null);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                final String str2 = (String) ((Map.Entry) it.next()).getKey();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.m0
                    public final Object invoke() {
                        return h.c(str2);
                    }
                }, 7, (Object) null);
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.n0
                public final Object invoke() {
                    return h.b();
                }
            }, 7, (Object) null);
        }
        return map;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(List list) throws NoWhenBranchMatchedException {
        String strB;
        h hVar = this;
        t.f(list, "triggeredActions");
        ArrayList arrayList = new ArrayList(q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next())).c());
        }
        Map map = hVar.f15484b;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            final String str = (String) entry.getKey();
            boolean zContains = arrayList.contains(str);
            if (zContains) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.q0
                    public final Object invoke() {
                        return h.a(str);
                    }
                }, 7, (Object) null);
                hVar = this;
            } else {
                hVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.r0
                    public final Object invoke() {
                        return h.b(str);
                    }
                }, 7, (Object) null);
            }
            if (zContains) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        m3 m3Var = hVar.f15483a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar = mb.b.d;
                    aVar.d();
                    strB = aVar.b(new b0(W0.a, h0.a), linkedHashMap);
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) i.f15367a, 4, (Object) null);
                    strB = "{}";
                }
                m3Var.writeData(dataStoreKey, strB);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.s0
            public final Object invoke() {
                return h.a(linkedHashMap);
            }
        }, 7, (Object) null);
    }
}
