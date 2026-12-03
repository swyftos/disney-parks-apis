package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.m2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f15220b = TimeUnit.DAYS.toSeconds(45);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k2 f15221a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public m2(Context context, String str, String str2) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        this.f15221a = new k2(context, str2, str);
        b();
    }

    public static final String b(String str) {
        return "Push dedupe id " + str + " has already been seen. Returning false.";
    }

    public static final String c() {
        return "Push dedupe id is blank. Returning true.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final String str) throws NoWhenBranchMatchedException {
        String strB;
        kotlin.jvm.internal.t.f(str, "pushId");
        if (Ua.s.i0(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.P1
                public final Object invoke() {
                    return m2.c();
                }
            }, 7, (Object) null);
            return true;
        }
        kotlin.jvm.internal.t.f(str, "pushId");
        if (a().containsKey(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.Q1
                public final Object invoke() {
                    return m2.b(str);
                }
            }, 7, (Object) null);
            return false;
        }
        b();
        kotlin.jvm.internal.t.f(str, "pushId");
        Map mapU = M.u(a());
        mapU.put(str, Long.valueOf(DateTimeUtils.nowInSeconds()));
        k2 k2Var = this.f15221a;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_ID_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
        } else {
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
                k2Var.writeData(dataStoreKey, strB);
            } catch (Exception e6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        String strB;
        final long jNowInSeconds = DateTimeUtils.nowInSeconds() - f15220b;
        Map mapU = M.u(a());
        Iterator it = mapU.entrySet().iterator();
        while (it.hasNext()) {
            final Map.Entry entry = (Map.Entry) it.next();
            if (((Number) entry.getValue()).longValue() < jNowInSeconds) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.O1
                    public final Object invoke() {
                        return m2.a(entry, jNowInSeconds);
                    }
                }, 6, (Object) null);
                it.remove();
            }
        }
        k2 k2Var = this.f15221a;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_ID_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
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
            k2Var.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(Map.Entry entry, long j5) {
        return "Evicting push id key " + entry.getKey() + " based on cutoff: " + j5;
    }

    public final Map a() {
        Map mapH;
        hb.b bVarK;
        k2 k2Var = this.f15221a;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_ID_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            return new LinkedHashMap();
        }
        try {
            Object data = k2Var.readData(dataStoreKey, "");
            kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
            String str = (String) data;
            if (Ua.s.i0(str)) {
                return new LinkedHashMap();
            }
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
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) l2.f15211a, 6, (Object) null);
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
            return V.d(mapU);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
            return new LinkedHashMap();
        }
    }
}
