package com.braze.storage;

import Xa.J;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.M;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.V;
import lb.W0;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g1 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gb.a f15168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j1 f15169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f15173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f15174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f15175h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(j1 j1Var, String str, long j5, Ca.e eVar) {
        super(2, eVar);
        this.f15173f = j1Var;
        this.f15174g = str;
        this.f15175h = j5;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g1(this.f15173f, this.f15174g, this.f15175h, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        gb.a aVar;
        j1 j1Var;
        long j5;
        String str;
        Map linkedHashMap;
        Map mapH;
        hb.b bVarK;
        String strB;
        Object objF = Da.b.f();
        int i5 = this.f15172e;
        if (i5 == 0) {
            za.s.b(obj);
            aVar = this.f15173f.f15199a;
            j1Var = this.f15173f;
            String str2 = this.f15174g;
            j5 = this.f15175h;
            this.f15168a = aVar;
            this.f15169b = j1Var;
            this.f15170c = str2;
            this.f15171d = j5;
            this.f15172e = 1;
            if (aVar.d((Object) null, this) == objF) {
                return objF;
            }
            str = str2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j6 = this.f15171d;
            str = this.f15170c;
            j1Var = this.f15169b;
            gb.a aVar2 = this.f15168a;
            za.s.b(obj);
            j5 = j6;
            aVar = aVar2;
        }
        try {
            DataStoreKey dataStoreKey = DataStoreKey.ENDPOINT_ATTEMPT_COUNT_MAP;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new k0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object data = j1Var.readData(dataStoreKey, "");
                    kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str3 = (String) data;
                    if (Ua.s.i0(str3)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str3) || kotlin.jvm.internal.t.a(Ua.s.d1(str3).toString(), "null")) {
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) f1.f15162a, 6, (Object) null);
                                    mapH = M.h();
                                }
                                Object objA = mb.b.d.a(bVarK, str3);
                                kotlin.jvm.internal.t.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.jsonStringToStringMap>");
                                mapH = (Map) objA;
                            } catch (Exception e5) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.f(str3), 4, (Object) null);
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
            linkedHashMap.put(str, kotlin.coroutines.jvm.internal.b.c(j5));
            DataStoreKey dataStoreKey2 = DataStoreKey.ENDPOINT_ATTEMPT_COUNT_MAP;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new q0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    try {
                        mb.b.a aVar3 = mb.b.d;
                        aVar3.d();
                        strB = aVar3.b(new lb.b0(W0.a, lb.h0.a), linkedHashMap);
                    } catch (Exception e7) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB = "{}";
                    }
                    j1Var.writeData(dataStoreKey2, strB);
                } catch (Exception e8) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e8, false, (Ka.a) new r0(dataStoreKey2), 8, (Object) null);
                }
            }
            G g5 = G.a;
            aVar.g((Object) null);
            return g5;
        } catch (Throwable th) {
            aVar.g((Object) null);
            throw th;
        }
    }
}
