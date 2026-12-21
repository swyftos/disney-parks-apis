package com.braze.storage;

import com.braze.storage.r;
import com.braze.support.BrazeLogger;
import java.util.Map;
import java.util.Set;
import p144kotlin.jvm.internal.O;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f24758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f24759c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Set set, Map map, Ca.e eVar) {
        super(2, eVar);
        this.f24758b = set;
        this.f24759c = map;
    }

    public static final String a(String str) {
        return "Removing key: " + str + " from DataStore.";
    }

    public static final String b(String str, Object obj) {
        return "Unsupported value type for key '" + str + "': " + O.b(obj.getClass()).getSimpleName();
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        r rVar = new r(this.f24758b, this.f24759c, eVar);
        rVar.f24757a = obj;
        return rVar;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((p327z0.c) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        p327z0.c cVar = (p327z0.c) this.f24757a;
        for (final String str : this.f24758b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.O2
                @Override // Ka.a
                public final Object invoke() {
                    return r.a(str);
                }
            }, 12, (Object) null);
            cVar.j(p327z0.i.g(str));
            cVar.j(p327z0.i.e(str));
            cVar.j(p327z0.i.f(str));
            cVar.j(p327z0.i.d(str));
            cVar.j(p327z0.i.c(str));
            cVar.j(p327z0.i.a(str));
        }
        for (Map.Entry entry : this.f24759c.entrySet()) {
            final String str2 = (String) entry.getKey();
            final Object value = entry.getValue();
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            DataStoreProvider.Companion companion = DataStoreProvider.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.P2
                @Override // Ka.a
                public final Object invoke() {
                    return r.a(str2, value);
                }
            }, 12, (Object) null);
            if (value instanceof String) {
                cVar.k(p327z0.i.g(str2), value);
            } else if (value instanceof Integer) {
                cVar.k(p327z0.i.e(str2), value);
            } else if (value instanceof Long) {
                cVar.k(p327z0.i.f(str2), value);
            } else if (value instanceof Float) {
                cVar.k(p327z0.i.d(str2), value);
            } else if (value instanceof Double) {
                cVar.k(p327z0.i.c(str2), value);
            } else if (value instanceof Boolean) {
                cVar.k(p327z0.i.a(str2), value);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, new Ka.a() { // from class: a3.Q2
                    @Override // Ka.a
                    public final Object invoke() {
                        return r.b(str2, value);
                    }
                }, 12, (Object) null);
            }
        }
        return G.f62060a;
    }

    public static final String a(String str, Object obj) {
        return "Adding/updating key: " + str + " with value: " + obj + " in DataStore.";
    }
}
