package com.braze.storage;

import Xa.C2055j;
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
import org.json.JSONException;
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
import p157lb.C4470h0;
import p157lb.W0;
import p170mb.AbstractC4557b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f24769c = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f24770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p091gb.a f24771b;

    public s1(Context context, String str, String apiKey) throws InterruptedException {
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24770a = new u1(context, str, apiKey);
        this.f24771b = p091gb.g.b(false, 1, null);
        b();
    }

    public static final String b(com.braze.models.k kVar) {
        return "Event already seen in cache. Ignoring duplicate: " + kVar;
    }

    public final boolean a(final com.braze.models.k event) throws JSONException, InterruptedException {
        C4448t.f(event, "event");
        if (((com.braze.models.outgoing.event.b) event).f24278a != com.braze.enums.d.PUSH_CLICKED) {
            return true;
        }
        b();
        String eventKey = o1.a(event);
        if (a().containsKey(eventKey)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.S2
                @Override // Ka.a
                public final Object invoke() {
                    return s1.b(event);
                }
            }, 7, (Object) null);
            return false;
        }
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds() + f24769c;
        C4448t.f(eventKey, "eventKey");
        C2055j.b(null, new p1(this, eventKey, jNowInMilliseconds, null), 1, null);
        return true;
    }

    public final void b() throws InterruptedException {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        for (final Map.Entry entry : a().entrySet()) {
            try {
                if (jNowInMilliseconds >= ((Number) entry.getValue()).longValue()) {
                    C2055j.b(null, new q1(this, (String) entry.getKey(), null), 1, null);
                }
            } catch (Exception e10) {
                s1 s1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) s1Var, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.T2
                    @Override // Ka.a
                    public final Object invoke() {
                        return s1.a(entry);
                    }
                }, 4, (Object) null);
                C2055j.b(null, new q1(s1Var, (String) entry.getKey(), null), 1, null);
                this = s1Var;
            }
        }
    }

    public static final void a(s1 s1Var, Map map) {
        String strB;
        u1 u1Var = s1Var.f24770a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_DUPLICATION_VALIDATION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                AbstractC4557b.Companion companion = AbstractC4557b.INSTANCE;
                companion.getSerializersModule();
                strB = companion.b(new C4458b0(W0.f47548a, C4470h0.f47585a), map);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                strB = "{}";
            }
            u1Var.writeData(dataStoreKey, strB);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new r0(dataStoreKey), 8, (Object) null);
        }
    }

    public final Map a() {
        Map mapH;
        p104hb.b bVarK;
        u1 u1Var = this.f24770a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_DUPLICATION_VALIDATION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
            return new LinkedHashMap();
        }
        try {
            Object data = u1Var.readData(dataStoreKey, "");
            C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
            String str = (String) data;
            if (Ua.s.i0(str)) {
                return new LinkedHashMap();
            }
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
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) r1.f24761a, 6, (Object) null);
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
            return V.d(mapU);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new l0(dataStoreKey), 8, (Object) null);
            return new LinkedHashMap();
        }
    }

    public static final String a(Map.Entry entry) {
        return "Failed to get expiration time. Deleting entry: " + entry;
    }
}
