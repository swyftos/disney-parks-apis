package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.s1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f15291c = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f15292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gb.a f15293b;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public s1(Context context, String str, String str2) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15292a = new u1(context, str, str2);
        this.f15293b = gb.g.b(false, 1, (Object) null);
        b();
    }

    public static final String b(com.braze.models.k kVar) {
        return "Event already seen in cache. Ignoring duplicate: " + kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final com.braze.models.k kVar) throws JSONException, NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(kVar, "event");
        if (((com.braze.models.outgoing.event.b) kVar).f14800a != com.braze.enums.d.PUSH_CLICKED) {
            return true;
        }
        b();
        String strA = o1.a(kVar);
        if (a().containsKey(strA)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.S2
                public final Object invoke() {
                    return s1.b(kVar);
                }
            }, 7, (Object) null);
            return false;
        }
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds() + f15291c;
        kotlin.jvm.internal.t.f(strA, "eventKey");
        Xa.g.f((Ca.i) null, new p1(this, strA, jNowInMilliseconds, null), 1, (Object) null);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        for (final Map.Entry entry : a().entrySet()) {
            try {
                if (jNowInMilliseconds >= ((Number) entry.getValue()).longValue()) {
                    Xa.g.f((Ca.i) null, new q1(this, (String) entry.getKey(), null), 1, (Object) null);
                }
            } catch (Exception e5) {
                s1 s1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) s1Var, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.T2
                    public final Object invoke() {
                        return s1.a(entry);
                    }
                }, 4, (Object) null);
                Xa.g.f((Ca.i) null, new q1(s1Var, (String) entry.getKey(), null), 1, (Object) null);
                this = s1Var;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(s1 s1Var, Map map) throws NoWhenBranchMatchedException {
        String strB;
        u1 u1Var = s1Var.f15292a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_DUPLICATION_VALIDATION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                mb.b.a aVar = mb.b.d;
                aVar.d();
                strB = aVar.b(new lb.b0(W0.a, lb.h0.a), map);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                strB = "{}";
            }
            u1Var.writeData(dataStoreKey, strB);
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Map a() throws NoWhenBranchMatchedException {
        Map mapH;
        hb.b bVarK;
        u1 u1Var = this.f15292a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_DUPLICATION_VALIDATION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            return new LinkedHashMap();
        }
        try {
            Object data = u1Var.readData(dataStoreKey, "");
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
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) r1.f15283a, 6, (Object) null);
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

    public static final String a(Map.Entry entry) {
        return "Failed to get expiration time. Deleting entry: " + entry;
    }
}
