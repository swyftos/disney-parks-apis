package com.braze.managers;

import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.enums.GeofenceTransitionType;
import com.braze.events.IEventSubscriber;
import com.braze.models.BrazeGeofence;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.GeofenceDataStoreProvider;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GeofenceDataStoreProvider f14683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f14684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f14685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14689g;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public n(b3 b3Var, com.braze.events.e eVar, GeofenceDataStoreProvider geofenceDataStoreProvider) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(eVar, "internalIEventMessenger");
        kotlin.jvm.internal.t.f(geofenceDataStoreProvider, "dataStoreProvider");
        this.f14683a = geofenceDataStoreProvider;
        ((com.braze.events.d) eVar).c(com.braze.events.internal.y.class, new IEventSubscriber() { // from class: M2.U1
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                com.braze.managers.n.a(this.f2882a, (com.braze.events.internal.y) obj);
            }
        });
        this.f14684b = a();
        this.f14685c = new AtomicBoolean(false);
        Object data = geofenceDataStoreProvider.readData(DataStoreKey.GLOBAL_LAST_REQUEST, 0L);
        kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.Long");
        this.f14686d = ((Long) data).longValue();
        Object data2 = geofenceDataStoreProvider.readData(DataStoreKey.GLOBAL_LAST_REPORT, 0L);
        kotlin.jvm.internal.t.d(data2, "null cannot be cast to non-null type kotlin.Long");
        this.f14687e = ((Long) data2).longValue();
        this.f14688f = b3Var.t();
        this.f14689g = b3Var.s();
    }

    public static final String b(long j5, int i5, String str, GeofenceTransitionType geofenceTransitionType) {
        return j5 + " seconds have passed since the last time this geofence/transition combination was reported (minimum interval: " + i5 + "). id:" + str + " transition:" + geofenceTransitionType;
    }

    public static final String c(String str) {
        return "Deleting outdated id " + str + " from re-eligibility list.";
    }

    public static final String d(String str) {
        return "Retaining id " + str + " in re-eligibility list.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.response.m mVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(mVar, "serverConfig");
        final int i5 = mVar.f14890e;
        if (i5 >= 0) {
            this.f14688f = i5;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.Z1
                public final Object invoke() {
                    return com.braze.managers.n.a(i5);
                }
            }, 6, (Object) null);
        }
        final int i6 = mVar.f14891f;
        if (i6 >= 0) {
            this.f14689g = i6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.a2
                public final Object invoke() {
                    return com.braze.managers.n.b(i6);
                }
            }, 6, (Object) null);
        }
    }

    public static final String b(String str, GeofenceTransitionType geofenceTransitionType) {
        return "Geofence report eligible since this geofence/transition combination has never been reported.id:" + str + " transition:" + geofenceTransitionType;
    }

    public static final String c() {
        return "Geofences have already been requested for the current session. Geofence request not eligible.";
    }

    public static final String b(long j5, n nVar, String str) {
        return "Geofence report eligible since " + j5 + " seconds have passed since the last time geofences were reported globally (minimum interval: " + nVar.f14689g + "). id:" + str;
    }

    public static final String c(long j5) {
        return "Updating the last successful location request time to: " + j5;
    }

    public static final String b(long j5, n nVar) {
        return "Geofence request suppressed since only " + j5 + " seconds have passed since the last time geofences were requested (minimum interval: " + nVar.f14688f + ").";
    }

    public static final String b() {
        return "Geofences have not been requested for the current session yet. Request is eligible.";
    }

    public final void b(final long j5) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.b2
            public final Object invoke() {
                return com.braze.managers.n.c(j5);
            }
        }, 7, (Object) null);
        this.f14686d = j5;
        this.f14683a.writeData(DataStoreKey.GLOBAL_LAST_REQUEST, Long.valueOf(j5));
    }

    public static final void a(n nVar, com.braze.events.internal.y yVar) {
        kotlin.jvm.internal.t.f(yVar, "it");
        nVar.f14685c.set(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(List list) throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(list, "brazeGeofenceList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((BrazeGeofence) it.next()).getId());
        }
        HashSet hashSet = new HashSet(this.f14684b.keySet());
        GeofenceDataStoreProvider geofenceDataStoreProvider = this.f14683a;
        DataStoreKey dataStoreKey = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = geofenceDataStoreProvider.readData(dataStoreKey, "");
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
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) m.f14682a, 6, (Object) null);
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new com.braze.storage.l0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        Map map = linkedHashMap;
        Iterator it2 = hashSet.iterator();
        kotlin.jvm.internal.t.e(it2, "iterator(...)");
        while (it2.hasNext()) {
            final String str2 = (String) it2.next();
            kotlin.jvm.internal.t.c(str2);
            if (!linkedHashSet.contains(a(str2))) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.j2
                    public final Object invoke() {
                        return com.braze.managers.n.c(str2);
                    }
                }, 7, (Object) null);
                this.f14684b.remove(str2);
                map.remove(str2);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.k2
                    public final Object invoke() {
                        return com.braze.managers.n.d(str2);
                    }
                }, 7, (Object) null);
            }
        }
        GeofenceDataStoreProvider geofenceDataStoreProvider2 = this.f14683a;
        DataStoreKey dataStoreKey2 = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey2), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.h0.a), map);
            } catch (Exception e7) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            geofenceDataStoreProvider2.writeData(dataStoreKey2, strB);
        } catch (Exception e8) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new com.braze.storage.r0(dataStoreKey2), 8, (Object) null);
        }
    }

    public static final String b(String str) {
        return "Exception trying to parse re-eligibility id: " + str;
    }

    public static final String b(int i5) {
        return "Min time since last geofence report reset via server configuration: " + i5 + ".";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(long j5, BrazeGeofence brazeGeofence, final GeofenceTransitionType geofenceTransitionType) throws NoWhenBranchMatchedException {
        final String str;
        final n nVar;
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        kotlin.jvm.internal.t.f(brazeGeofence, "geofence");
        kotlin.jvm.internal.t.f(geofenceTransitionType, "transitionType");
        final String id = brazeGeofence.getId();
        final long j6 = j5 - this.f14687e;
        if (this.f14689g > j6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.l2
                public final Object invoke() {
                    return com.braze.managers.n.a(j6, this, id);
                }
            }, 7, (Object) null);
            return false;
        }
        String strA = a(id, geofenceTransitionType);
        final int cooldownEnterSeconds = geofenceTransitionType == GeofenceTransitionType.ENTER ? brazeGeofence.getCooldownEnterSeconds() : brazeGeofence.getCooldownExitSeconds();
        if (this.f14684b.containsKey(strA)) {
            Long l5 = (Long) this.f14684b.get(strA);
            if (l5 != null) {
                final long jLongValue = j5 - l5.longValue();
                if (cooldownEnterSeconds > jLongValue) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.V1
                        public final Object invoke() {
                            return com.braze.managers.n.a(jLongValue, cooldownEnterSeconds, id, geofenceTransitionType);
                        }
                    }, 7, (Object) null);
                    return false;
                }
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                Ka.a aVar = new Ka.a() { // from class: M2.W1
                    public final Object invoke() {
                        return com.braze.managers.n.b(jLongValue, cooldownEnterSeconds, id, geofenceTransitionType);
                    }
                };
                str = id;
                nVar = this;
                BrazeLogger.brazelog$default(brazeLogger, (Object) nVar, (BrazeLogger.Priority) null, (Throwable) null, false, aVar, 7, (Object) null);
            } else {
                str = id;
                nVar = this;
            }
        } else {
            str = id;
            nVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) nVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.X1
                public final Object invoke() {
                    return com.braze.managers.n.b(str, geofenceTransitionType);
                }
            }, 7, (Object) null);
        }
        BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger2, (Object) nVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Y1
            public final Object invoke() {
                return com.braze.managers.n.b(j6, nVar, str);
            }
        }, 7, (Object) null);
        n nVar2 = nVar;
        nVar2.f14684b.put(strA, Long.valueOf(j5));
        GeofenceDataStoreProvider geofenceDataStoreProvider = nVar2.f14683a;
        DataStoreKey dataStoreKey = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger2, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = geofenceDataStoreProvider.readData(dataStoreKey, "");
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
                                    BrazeLogger.brazelog$default(brazeLogger2, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) l.f14677a, 6, (Object) null);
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
        linkedHashMap.put(strA, Long.valueOf(j5));
        GeofenceDataStoreProvider geofenceDataStoreProvider2 = nVar2.f14683a;
        DataStoreKey dataStoreKey2 = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.q0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    mb.b.a aVar2 = mb.b.d;
                    aVar2.d();
                    strB = aVar2.b(new lb.b0(W0.a, lb.h0.a), linkedHashMap);
                } catch (Exception e8) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                    strB = "{}";
                }
                geofenceDataStoreProvider2.writeData(dataStoreKey2, strB);
            } catch (Exception e9) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e9, false, (Ka.a) new com.braze.storage.r0(dataStoreKey2), 8, (Object) null);
            }
        }
        nVar2.f14687e = j5;
        nVar2.f14683a.writeData(DataStoreKey.GLOBAL_LAST_REPORT, Long.valueOf(j5));
        return true;
    }

    public static final String a(long j5, n nVar, String str) {
        return "Geofence report suppressed since only " + j5 + " seconds have passed since the last time geofences were reported globally (minimum interval: " + nVar.f14689g + "). id:" + str;
    }

    public static final String a(long j5, int i5, String str, GeofenceTransitionType geofenceTransitionType) {
        return "Geofence report suppressed since only " + j5 + " seconds have passed since the last time this geofence/transition combination was reported (minimum interval: " + i5 + "). id:" + str + " transition:" + geofenceTransitionType;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(boolean z4, long j5) throws NoWhenBranchMatchedException {
        final long j6 = j5 - this.f14686d;
        if (!z4 && this.f14688f > j6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.e2
                public final Object invoke() {
                    return com.braze.managers.n.b(j6, this);
                }
            }, 7, (Object) null);
            return false;
        }
        if (z4) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.f2
                public final Object invoke() {
                    return com.braze.managers.n.a(j6);
                }
            }, 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.g2
                public final Object invoke() {
                    return com.braze.managers.n.a(j6, this);
                }
            }, 7, (Object) null);
        }
        if (this.f14685c.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.h2
                public final Object invoke() {
                    return com.braze.managers.n.b();
                }
            }, 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.i2
            public final Object invoke() {
                return com.braze.managers.n.c();
            }
        }, 7, (Object) null);
        return false;
    }

    public static final String a(long j5) {
        return "Ignoring rate limit for this geofence request. Elapsed time since last request:" + j5;
    }

    public static final String a(long j5, n nVar) {
        return j5 + " seconds have passed since the last time geofences were requested (minimum interval: " + nVar.f14688f + ").";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String a(final String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "reEligibilityId");
        try {
            return (String) new Ua.p("_").l(str, 2).get(1);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.c2
                public final Object invoke() {
                    return com.braze.managers.n.b(str);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static String a(String str, GeofenceTransitionType geofenceTransitionType) {
        kotlin.jvm.internal.t.f(str, "geofenceId");
        kotlin.jvm.internal.t.f(geofenceTransitionType, "transitionType");
        String string = geofenceTransitionType.toString();
        Locale locale = Locale.US;
        kotlin.jvm.internal.t.e(locale, "US");
        String lowerCase = string.toLowerCase(locale);
        kotlin.jvm.internal.t.e(lowerCase, "toLowerCase(...)");
        return lowerCase + "_" + str;
    }

    public static final String a(int i5) {
        return "Min time since last geofence request reset via server configuration: " + i5 + ".";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ConcurrentHashMap a() throws NoWhenBranchMatchedException {
        Map linkedHashMap;
        DataStoreUtils dataStoreUtils;
        Exception exc;
        Map mapH;
        hb.b bVarK;
        GeofenceDataStoreProvider geofenceDataStoreProvider = this.f14683a;
        DataStoreKey dataStoreKey = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new com.braze.storage.k0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object data = geofenceDataStoreProvider.readData(dataStoreKey, "");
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
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) k.f14668a, 6, (Object) null);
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
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            final String str2 = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            n nVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) nVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.d2
                public final Object invoke() {
                    return com.braze.managers.n.a(this.f2929a, str2);
                }
            }, 7, (Object) null);
            concurrentHashMap.put(str2, Long.valueOf(jLongValue));
            this = nVar;
        }
        return concurrentHashMap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String a(n nVar, String str) throws NoWhenBranchMatchedException {
        return "Retrieving geofence id " + nVar.a(str) + " eligibility information from local storage.";
    }
}
