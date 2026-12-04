package com.braze.storage;

import com.braze.storage.r;
import com.braze.support.BrazeLogger;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.O;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f15280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f15281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Set set, Map map, Ca.e eVar) {
        super(2, eVar);
        this.f15280b = set;
        this.f15281c = map;
    }

    public static final String a(String str) {
        return "Removing key: " + str + " from DataStore.";
    }

    public static final String b(String str, Object obj) {
        return "Unsupported value type for key '" + str + "': " + O.b(obj.getClass()).getSimpleName();
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        r rVar = new r(this.f15280b, this.f15281c, eVar);
        rVar.f15279a = obj;
        return rVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((A0.c) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        A0.c cVar = (A0.c) this.f15279a;
        for (final String str : this.f15280b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.O2
                public final Object invoke() {
                    return r.a(str);
                }
            }, 12, (Object) null);
            cVar.j(A0.i.g(str));
            cVar.j(A0.i.e(str));
            cVar.j(A0.i.f(str));
            cVar.j(A0.i.d(str));
            cVar.j(A0.i.c(str));
            cVar.j(A0.i.a(str));
        }
        for (Map.Entry entry : this.f15281c.entrySet()) {
            final String str2 = (String) entry.getKey();
            final Object value = entry.getValue();
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            DataStoreProvider.Companion companion = DataStoreProvider.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.P2
                public final Object invoke() {
                    return r.a(str2, value);
                }
            }, 12, (Object) null);
            if (value instanceof String) {
                cVar.k(A0.i.g(str2), value);
            } else if (value instanceof Integer) {
                cVar.k(A0.i.e(str2), value);
            } else if (value instanceof Long) {
                cVar.k(A0.i.f(str2), value);
            } else if (value instanceof Float) {
                cVar.k(A0.i.d(str2), value);
            } else if (value instanceof Double) {
                cVar.k(A0.i.c(str2), value);
            } else if (value instanceof Boolean) {
                cVar.k(A0.i.a(str2), value);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, new Ka.a() { // from class: b3.Q2
                    public final Object invoke() {
                        return r.b(str2, value);
                    }
                }, 12, (Object) null);
            }
        }
        return G.a;
    }

    public static final String a(String str, Object obj) {
        return "Adding/updating key: " + str + " with value: " + obj + " in DataStore.";
    }
}
